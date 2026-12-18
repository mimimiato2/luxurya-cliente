package com.proximageracao.luxury.config;

import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Config com sistema de profiles (ex.: "PvP"). Salvo em config/luxury/profiles.json */
public class Config {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static final Path DIR = FabricLoader.getInstance().getConfigDir().resolve("luxury");
    public static final Path FILE = DIR.resolve("profiles.json");

    public static class Profile {
        public Map<String, Boolean> enabled = new LinkedHashMap<>();
        public Map<String, Float> hudX = new HashMap<>(), hudY = new HashMap<>();
        public int backgroundIndex = 1, backgroundShade = 56;
        public String totem = "SANTA"; public boolean totem3D = false;
        public String swordModel = "ORIGINAL";
    }

    public static Map<String, Profile> profiles = new LinkedHashMap<>();
    public static String current = "PvP";

    public static Profile get() { return profiles.computeIfAbsent(current, k -> new Profile()); }

    public static void load() {
        try {
            Files.createDirectories(DIR);
            if (Files.exists(FILE)) {
                JsonObject o = JsonParser.parseString(Files.readString(FILE)).getAsJsonObject();
                current = o.get("current").getAsString();
                profiles = GSON.fromJson(o.get("profiles"), new com.google.gson.reflect.TypeToken<LinkedHashMap<String, Profile>>(){}.getType());
            }
        } catch (Exception e) { e.printStackTrace(); }
        get();
    }

    public static void save() {
        try {
            JsonObject o = new JsonObject();
            o.addProperty("current", current);
            o.add("profiles", GSON.toJsonTree(profiles));
            Files.writeString(FILE, GSON.toJson(o));
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void nextProfile() {
        List<String> k = new ArrayList<>(profiles.keySet());
        current = k.get((k.indexOf(current) + 1) % k.size());
        save();
    }
}
