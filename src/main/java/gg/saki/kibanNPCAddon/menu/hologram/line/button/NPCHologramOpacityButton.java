package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kiban.util.player.prompt.NumberPrompt;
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
public class NPCHologramOpacityButton extends Button {

    private HologramTextLine line;

    @Override
    public ItemStack getItem(Player player) {
        int opacity = this.line.getTextOpacity();

        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + (opacity < 0 ? "Default" : String.valueOf(opacity)));
        lore.add("");
        lore.add("<yellow>Click <gray>to set the opacity.");
        lore.add("<gray>Type <white>-1 <gray>for default, or <white>0<gray>-<white>255<gray>.");

        return ItemBuilder.of(Material.GLASS_BOTTLE)
                .name("<white><bold>Text Opacity")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            int value = it.intValue();

            if (value < -1 || value > 255) {
                ChatUtil.send(player, "<red>Opacity must be -1 (default) or between 0 and 255.");
                return;
            }

            this.line.setTextOpacity(value);
        }).withText("<green>Enter the opacity. <gray>(-1 for default, or 0-255)").start(player);
    }
}
