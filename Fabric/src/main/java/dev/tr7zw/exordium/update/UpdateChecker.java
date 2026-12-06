package dev.tr7zw.exordium.update;

// Added in 2026 for Exordium Forked (GPL-3.0-only): one-time, non-blocking check
// against Modrinth. Sends a clickable chat message when a newer release exists.

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

import dev.tr7zw.exordium.ExordiumModBase;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;

@SuppressWarnings("resource") // HttpClient and Minecraft are intentionally long-lived / managed by the game
public final class UpdateChecker {

    private static final String MOD_ID = "exordium_forked";
    private static final String MODRINTH_API = "https://api.modrinth.com/v2/project/exordium-forked/version";
    private static final String MODRINTH_PAGE = "https://modrinth.com/mod/exordium-forked";
    private static final AtomicBoolean CHECKED = new AtomicBoolean(false);

    private UpdateChecker() {
    }

    public static void check() {
        if (!CHECKED.compareAndSet(false, true)) {
            return; // once per game session is enough
        }
        String currentVersion = FabricLoader.getInstance().getModContainer(MOD_ID)
                .map(container -> container.getMetadata().getVersion().getFriendlyString()).orElse("0.0.0");

        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
        HttpRequest request = HttpRequest.newBuilder(URI.create(MODRINTH_API)).timeout(Duration.ofSeconds(10)).GET()
                .build();
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(HttpResponse::body)
                .thenAccept(body -> {
                    String latest = findLatestVersion(body);
                    if (latest != null && isOlder(currentVersion, latest)) {
                        showMessage(latest);
                    }
                }).exceptionally(error -> {
                    // Offline, blocked, or the project is not published yet: stay silent.
                    ExordiumModBase.LOGGER.debug("Exordium Forked update check failed: {}", error.toString());
                    return null;
                });
    }

    private static String findLatestVersion(String body) {
        try {
            JsonArray versions = JsonParser.parseString(body).getAsJsonArray();
            for (int i = 0; i < versions.size(); i++) {
                String version = versions.get(i).getAsJsonObject().get("version_number").getAsString();
                if (version != null && !version.isBlank()) {
                    return version; // Modrinth returns newest first
                }
            }
        } catch (Exception ignored) {
            // Unexpected response, ignore it
        }
        return null;
    }

    private static boolean isOlder(String current, String latest) {
        int[] a = parseVersion(current);
        int[] b = parseVersion(latest);
        for (int i = 0; i < 3; i++) {
            if (a[i] != b[i]) {
                return a[i] < b[i];
            }
        }
        return false;
    }

    private static int[] parseVersion(String version) {
        int[] parts = new int[3];
        String numeric = version.split("\\+", 2)[0];
        String[] split = numeric.split("\\.");
        for (int i = 0; i < Math.min(3, split.length); i++) {
            String digits = split[i].replaceAll("\\D", "");
            if (!digits.isEmpty()) {
                try {
                    parts[i] = Integer.parseInt(digits);
                } catch (NumberFormatException ignored) {
                    // Treat malformed parts as 0
                }
            }
        }
        return parts;
    }

    private static void showMessage(String latestVersion) {
        Minecraft client = Minecraft.getInstance();
        client.execute(() -> {
            if (client.player == null) {
                return; // player already left
            }
            Style linkStyle = Style.EMPTY.withUnderlined(true).withColor(ChatFormatting.AQUA)
                    .withClickEvent(new ClickEvent.OpenUrl(URI.create(MODRINTH_PAGE)))
                    .withHoverEvent(new HoverEvent.ShowText(Component.literal(MODRINTH_PAGE)));
            Component message = Component.literal("Mod update available: ").withStyle(ChatFormatting.GOLD)
                    .append(Component.literal(latestVersion + " on Modrinth").withStyle(linkStyle));
            client.player.sendSystemMessage(message);
        });
    }

}
