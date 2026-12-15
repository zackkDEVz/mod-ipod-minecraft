package com.zack.ipodclassic;

import javax.sound.sampled.*;
import java.io.File;

public final class LocalMusicPlayer {
    private static Clip clip;
    private static File current;
    private static boolean paused;

    private LocalMusicPlayer() {}

    public static synchronized void play(File file) {
        stop();
        try (AudioInputStream input = AudioSystem.getAudioInputStream(file)) {
            AudioFormat base = input.getFormat();
            AudioFormat decoded = new AudioFormat(
                    AudioFormat.Encoding.PCM_SIGNED,
                    base.getSampleRate(), 16, base.getChannels(),
                    base.getChannels() * 2, base.getSampleRate(), false);
            try (AudioInputStream pcm = AudioSystem.getAudioInputStream(decoded, input)) {
                Clip next = AudioSystem.getClip();
                next.open(pcm);
                clip = next;
                current = file;
                paused = false;
                clip.start();
            }
        } catch (Exception e) {
            System.err.println("[iPod Classic] Could not play " + file + ": " + e.getMessage());
            stop();
        }
    }

    public static synchronized void togglePause() {
        if (clip == null) return;
        if (clip.isRunning()) {
            clip.stop();
            paused = true;
        } else {
            clip.start();
            paused = false;
        }
    }

    public static synchronized void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
        clip = null;
        current = null;
        paused = false;
    }

    public static synchronized boolean isPlaying() {
        return clip != null && clip.isRunning();
    }

    public static synchronized boolean isPaused() {
        return paused;
    }

    public static synchronized File current() {
        return current;
    }

    public static synchronized long positionMicros() {
        return clip == null ? 0 : clip.getMicrosecondPosition();
    }

    public static synchronized long lengthMicros() {
        return clip == null ? 0 : clip.getMicrosecondLength();
    }

    public static synchronized void setVolume(float volume) {
        if (clip == null || !clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) return;
        FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        float v = Math.max(0.001f, Math.min(1f, volume));
        float gain = (float)(20.0 * Math.log10(v));
        control.setValue(Math.max(control.getMinimum(), Math.min(control.getMaximum(), gain)));
    }
}
