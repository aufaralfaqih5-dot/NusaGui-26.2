package com.example.invtheme;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/** Menyimpan warna inventory dan hotbar secara terpisah (format ARGB). */
public final class ColorConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("invtheme.json");

    private static Data data = new Data();

    public static class Data {
        public int inventoryColor = 0xCC1E1E2E;
        public int hotbarColor = 0xCC2A2A3E;
        public String footerText = "";
    }

    private ColorConfig() {}

    public static Data get() { return data; }

    public static void load() {
        if (!Files.exists(FILE)) { save(); return; }
        try (Reader r = Files.newBufferedReader(FILE)) {
            Data loaded = GSON.fromJson(r, Data.class);
            if (loaded != null) data = loaded;
        } catch (Exception e) {
            System.err.println("[invtheme] Gagal membaca config, pakai default: " + e);
        }
    }

    public static void save() {
        try (Writer w = Files.newBufferedWriter(FILE)) {
            GSON.toJson(data, w);
        } catch (Exception e) {
            System.err.println("[invtheme] Gagal menyimpan config: " + e);
        }
    }

    /** Parse "#RRGGBB" atau "#AARRGGBB" ke int ARGB. Mengembalikan -1 jika tidak valid. */
    public static int parseHex(String hex) {
        String s = hex.trim().replace("#", "");
        try {
            if (s.length() == 6) return 0xFF000000 | Integer.parseInt(s, 16);
            if (s.length() == 8) return (int) Long.parseLong(s, 16);
        } catch (NumberFormatException ignored) { }
        return -1;
    }
}
