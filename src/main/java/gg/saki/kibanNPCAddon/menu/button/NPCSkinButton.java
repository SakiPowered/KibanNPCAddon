package gg.saki.kibanNPCAddon.menu.button;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
import gg.saki.kibanNPCAddon.KibanNPCAddon;
import lombok.AllArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCSkinButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        return ItemBuilder.of(Material.PLAYER_HEAD).name("<green><bold>Skin").build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        player.closeInventory();

        new InputPrompt(it -> {
            Bukkit.getServer().getScheduler().runTaskAsynchronously(KibanNPCAddon.getInstance(), () -> {
                String[] skin = this.getSkinFromName(it);

                if (skin == null) {
                    ChatUtil.send(player, "<red>Could not find a skin for \"" + it + "\".");
                    return;
                }

                this.npc.setSkin(it, skin[0], skin[1]);

                this.npc.flagForSave();
            });
        }).withRestoreMenu(true).withText("<green>Type a players name for the npc skin.").start(player);
    }

    private String[] getSkinFromName(String name) {
        try {
            URL profileUrl = new URL("https://api.mojang.com/users/profiles/minecraft/" + name);
            String uuid = JsonParser.parseReader(new InputStreamReader(profileUrl.openStream())).getAsJsonObject().get("id").getAsString();

            URL sessionUrl = new URL("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid + "?unsigned=false");
            JsonObject textures = JsonParser.parseReader(new InputStreamReader(sessionUrl.openStream())).getAsJsonObject()
                    .get("properties").getAsJsonArray()
                    .get(0).getAsJsonObject();

            return new String[] {textures.get("value").getAsString(), textures.get("signature").getAsString()};
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
