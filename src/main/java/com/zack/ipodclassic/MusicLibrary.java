package com.zack.ipodclassic;

import net.minecraft.client.Minecraft;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class MusicLibrary {
    private MusicLibrary() {}

    public static File directory() {
        File dir = new File(Minecraft.getInstance().gameDirectory, "ipod/music");
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }

    public static List<File> songs() {
        File[] files = directory().listFiles((dir, name) -> {
            String n = name.toLowerCase();
            return n.endsWith(".mp3") || n.endsWith(".wav");
        });
        if (files == null) return new ArrayList<>();
        Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));
        return new ArrayList<>(Arrays.asList(files));
    }

    public static String title(File file) {
        String name = file.getName();
        int dot = name.lastIndexOf('.');
        return dot > 0 ? name.substring(0, dot) : name;
    }
}
