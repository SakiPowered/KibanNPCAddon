package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramItemLineMenu;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramTextLineMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramRotationButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Flat on ground: " + (this.line.isFlat() ? "<green>Yes" : "<red>No"));
        lore.add("<gray>Pitch: <white>" + this.line.getRotX() + "  <gray>Yaw: <white>" + this.line.getRotY() + "  <gray>Roll: <white>" + this.line.getRotZ());
        lore.add("");
        lore.add("<yellow>Left-click <gray>to toggle flat / upright.");
        lore.add("<yellow>Right-click <gray>to type exact 'pitch yaw roll'.");

        return ItemBuilder.of(Material.COMPASS)
                .name("<gold><bold>Rotation")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        if (event.getClick().isRightClick()) {
            new InputPrompt(it -> {
                String[] args = it.trim().split("\\s+");

                try {
                    float pitch = args.length > 0 && !args[0].isEmpty() ? Float.parseFloat(args[0]) : this.line.getRotX();
                    float yaw = args.length > 1 ? Float.parseFloat(args[1]) : this.line.getRotY();
                    float roll = args.length > 2 ? Float.parseFloat(args[2]) : this.line.getRotZ();

                    this.line.setRotation(pitch, yaw, roll);
                } catch (NumberFormatException e) {
                    ChatUtil.send(player, "<red>Invalid rotation. Type 'pitch yaw roll' in degrees.");
                }
            }).withText("<green>Enter rotation degrees. <gray>('pitch yaw roll')").start(player);
            return;
        }

        this.line.setFlat(!this.line.isFlat());

        (this.line instanceof HologramItemLine ? new NPCHologramItemLineMenu((HologramItemLine) this.line) : new NPCHologramTextLineMenu((HologramTextLine) this.line)).open(player);
    }
}
