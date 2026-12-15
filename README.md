# iPod Classic — Minecraft Forge 1.20.1

A functional iPod Classic-inspired item for Minecraft Java 1.20.1 / Forge 47.x.

## Features
- iPod item with a custom texture and a cuboid 3D model with visible thickness.
- Right-click opens a custom 2D iPod-style screen.
- Local music library scans MP3 and WAV files.
- Track selection, play/pause, previous/next, refresh library.
- Music is played locally on the player's computer; other players do not hear it.

## Install the mod
1. Install Minecraft Java 1.20.1 with Forge 47.x.
2. Install Gradle and use Java 17.
3. Open a terminal in this project folder and run:
   - Windows: `gradle build`
   - Linux/macOS: `gradle build`
4. Copy `build/libs/ipodclassic-1.0.0.jar` into `.minecraft/mods`.
5. Launch Forge 1.20.1.

## Add music
Create this folder if it does not exist:

`.minecraft/ipod/music/`

Put `.mp3` or `.wav` files in it. Open the iPod and press **Refresh library**.

## Controls
- Up / Down: select a track
- Play/Pause: start or pause the selected/current track
- Previous / Next: change track and start it
- Refresh library: rescan the music folder

## Build requirements
- Java 17
- Internet access on the first Gradle build (ForgeGradle and dependencies are downloaded)
- Minecraft Forge 1.20.1 MDK-compatible environment

## Notes
- This is a source project ZIP, not a precompiled mod JAR. Build it with Gradle to produce the installable JAR.
- MP3 decoding is provided by MP3SPI / Tritonus through Forge Jar-in-Jar.
- Audio playback uses the computer's default audio output. The Minecraft game volume does not control it.
- The item is a simple cuboid 3D model, not a high-poly or animated Blockbench model.
