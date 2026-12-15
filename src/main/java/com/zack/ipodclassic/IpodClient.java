package com.zack.ipodclassic;

import net.minecraft.client.Minecraft;

public final class IpodClient {
    private IpodClient() {}
    public static void openScreen() {
        Minecraft.getInstance().setScreen(new IpodScreen());
    }
}
