package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.InputPrompt;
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
public class NPCHologramScaleButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getScaleX() + " <gray>/ <white>" + this.line.getScaleY() + " <gray>/ <white>" + this.line.getScaleZ());
        lore.add("");
        lore.add("<yellow>Click <gray>to set the scale.");
        lore.add("<gray>Type one number for uniform (e.g. <white>4<gray> for a title),");
        lore.add("<gray>or 'x y z' for per-axis.");

        return ItemBuilder.of(Material.SLIME_BALL)
                .name("<green><bold>Scale")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new InputPrompt(it -> {
            String[] args = it.trim().split("\\s+");

            try {
                if (args.length >= 3) {
                    this.line.setScale(Float.parseFloat(args[0]), Float.parseFloat(args[1]), Float.parseFloat(args[2]));
                    return;
                }

                this.line.setScale(Float.parseFloat(args[0]));
            } catch (NumberFormatException e) {
                ChatUtil.send(player, "<red>Invalid number. Type a decimal like '4' or 'x y z'.");
            }
        }).withText("<green>Enter the scale. <gray>(one number, or 'x y z')").start(player);
    }
}
