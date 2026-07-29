package awa.Aether_254.bedtime;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;
import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;

@EventBusSubscriber(modid = BedTime.MOD_ID)
public final class BedTimeTracker {
    private static final Map<UUID, SleepStart> STARTS = new HashMap<>();

    private BedTimeTracker() {
    }

    @SubscribeEvent
    public static void onSleep(CanPlayerSleepEvent event) {
        if (!BedTimeConfig.get().enabled || event.getProblem() != null)
            return;
        ServerPlayer player = event.getEntity();
        STARTS.put(player.getUUID(), new SleepStart(player.serverLevel().getGameTime(),
            player.serverLevel().getDayTime()));
    }

    @SubscribeEvent
    public static void onWake(PlayerWakeUpEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player))
            return;
        SleepStart start = STARTS.remove(player.getUUID());
        if (start == null || !BedTimeConfig.get().enabled)
            return;

        long elapsedTicks = Math.max(0L, player.serverLevel().getGameTime() - start.gameTime);
        long dayDelta = Math.max(0L, player.serverLevel().getDayTime() - start.dayTime);
        long displayedTicks = BedTimeConfig.get().includeSkippedNight ? Math.max(elapsedTicks, dayDelta) : elapsedTicks;
        int totalMinutes = (int) Math.round(displayedTicks * 1440.0 / 24000.0);
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        long wakeTick = Math.floorMod(player.serverLevel().getDayTime(), 24000L);
        int wakeMinutes = (int) (((wakeTick + 6000L) % 24000L) * 1440L / 24000L);
        String wakeTime = String.format(Locale.ROOT, "%02d:%02d", wakeMinutes / 60, wakeMinutes % 60);
        Component message = Component.literal("你睡了 " + hours + "小时 " + minutes + "分钟，醒来时间 " + wakeTime);
        player.displayClientMessage(message, BedTimeConfig.get().actionBar);
    }

    private record SleepStart(long gameTime, long dayTime) {
    }
}
