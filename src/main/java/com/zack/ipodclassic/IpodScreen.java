package com.zack.ipodclassic;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.io.File;
import java.util.List;

public class IpodScreen extends Screen {
    private List<File> songs;
    private int selected = 0;
    private int page = 0;
    private String status = "Ready";
    private Button playButton;
    private Button previousButton;
    private Button nextButton;
    private Button upButton;
    private Button downButton;

    public IpodScreen() {
        super(Component.literal("iPod Classic"));
    }

    @Override
    protected void init() {
        refreshSongs();
        int cx = width / 2;
        int top = height / 2 - 112;

        upButton = addRenderableWidget(Button.builder(Component.literal("▲"), b -> move(-1))
                .bounds(cx - 22, top + 130, 44, 22).build());
        downButton = addRenderableWidget(Button.builder(Component.literal("▼"), b -> move(1))
                .bounds(cx - 22, top + 202, 44, 22).build());
        previousButton = addRenderableWidget(Button.builder(Component.literal("⏮"), b -> previous())
                .bounds(cx - 105, top + 166, 48, 22).build());
        playButton = addRenderableWidget(Button.builder(Component.literal("▶ / ❚❚"), b -> toggle())
                .bounds(cx - 24, top + 166, 48, 22).build());
        nextButton = addRenderableWidget(Button.builder(Component.literal("⏭"), b -> next())
                .bounds(cx + 57, top + 166, 48, 22).build());

        addRenderableWidget(Button.builder(Component.literal("Refresh library"), b -> refreshSongs())
                .bounds(cx - 80, top + 236, 160, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose())
                .bounds(cx - 40, top + 261, 80, 20).build());
    }

    private void refreshSongs() {
        songs = MusicLibrary.songs();
        if (songs.isEmpty()) selected = 0;
        else selected = Math.min(selected, songs.size() - 1);
        status = songs.size() + " local track(s)";
    }

    private void move(int delta) {
        if (songs == null || songs.isEmpty()) return;
        selected = Math.floorMod(selected + delta, songs.size());
        status = MusicLibrary.title(songs.get(selected));
    }

    private void playSelected() {
        if (songs == null || songs.isEmpty()) {
            status = "Add MP3/WAV files to .minecraft/ipod/music";
            return;
        }
        LocalMusicPlayer.play(songs.get(selected));
        status = LocalMusicPlayer.isPlaying() ? "Playing" : "Could not open audio";
    }

    private void toggle() {
        if (LocalMusicPlayer.current() == null) playSelected();
        else LocalMusicPlayer.togglePause();
        status = LocalMusicPlayer.isPlaying() ? "Playing" :
                (LocalMusicPlayer.isPaused() ? "Paused" : "Ready");
    }

    private void next() {
        if (songs == null || songs.isEmpty()) return;
        selected = (selected + 1) % songs.size();
        playSelected();
    }

    private void previous() {
        if (songs == null || songs.isEmpty()) return;
        selected = Math.floorMod(selected - 1, songs.size());
        playSelected();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderBackground(g);
        int cx = width / 2;
        int top = height / 2 - 112;

        // iPod body and screen
        g.fill(cx - 126, top, cx + 126, top + 290, 0xFFBFC2C7);
        g.fill(cx - 121, top + 5, cx + 121, top + 285, 0xFF202329);
        g.fill(cx - 108, top + 14, cx + 108, top + 113, 0xFF9DA9A8);
        g.fill(cx - 105, top + 17, cx + 105, top + 110, 0xFF101A1B);

        g.drawString(font, "iPod", cx - 98, top + 24, 0xFFE7E7E7, false);
        g.drawString(font, "MUSIC", cx + 55, top + 24, 0xFFB9C6C6, false);
        g.fill(cx - 100, top + 42, cx + 100, top + 43, 0xFF536064);

        if (songs == null || songs.isEmpty()) {
            g.drawString(font, "No music found", cx - 94, top + 55, 0xFFFFFFFF, false);
            g.drawString(font, "Place MP3/WAV files in:", cx - 94, top + 72, 0xFFB9C6C6, false);
            g.drawString(font, ".minecraft/ipod/music", cx - 94, top + 87, 0xFFB9C6C6, false);
        } else {
            int start = Math.max(0, Math.min(selected - 2, songs.size() - 5));
            for (int i = start; i < Math.min(songs.size(), start + 5); i++) {
                int y = top + 49 + (i - start) * 12;
                int color = i == selected ? 0xFF4169A1 : 0xFFDDE4E4;
                if (i == selected) g.fill(cx - 101, y - 1, cx + 101, y + 11, 0xFF315A85);
                String label = MusicLibrary.title(songs.get(i));
                if (label.length() > 28) label = label.substring(0, 27) + "…";
                g.drawString(font, label, cx - 95, y, color, false);
            }
        }

        // Classic click wheel
        g.fill(cx - 75, top + 124, cx + 75, top + 274, 0xFF9DA1A6);
        g.fill(cx - 70, top + 129, cx + 70, top + 269, 0xFFE3E5E8);
        g.fill(cx - 29, top + 170, cx + 29, top + 228, 0xFF9DA1A6);
        g.drawCenteredString(font, "MENU", cx, top + 143, 0xFF33383D);
        g.drawCenteredString(font, "⏯", cx, top + 246, 0xFF33383D);

        String current = LocalMusicPlayer.current() == null ? "Nothing playing" :
                MusicLibrary.title(LocalMusicPlayer.current());
        if (current.length() > 30) current = current.substring(0, 29) + "…";
        g.drawString(font, current, cx - 118, top + 296, 0xFFFFFFFF, false);
        g.drawString(font, status, cx - 118, top + 307, 0xFFB8C5D8, false);

        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
