package awa.Aether_254.bedtime;

import awa.Aether_254.bedtime.client.BedTimeConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(BedTime.MOD_ID)
public final class BedTime {
    public static final String MOD_ID = "bedtime";

    public BedTime(ModContainer container) {
        BedTimeConfig.load();
        if (FMLEnvironment.dist == Dist.CLIENT)
            BedTimeConfigScreen.register(container);
    }
}
