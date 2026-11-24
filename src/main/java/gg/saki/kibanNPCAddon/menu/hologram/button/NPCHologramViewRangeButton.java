package gg.saki.kibanNPCAddon.menu.hologram.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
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
public class NPCHologramViewRangeButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.hologram.getViewRange());
        lore.add("");
        lore.add("<yellow>Click <gray>to set the view range multiplier (all lines).");
        lore.add("<gray>Higher = visible from further away. Default is <white>1.0<gray>.");

        return ItemBuilder.of(Material.SPYGLASS)
                .name("<dark_aqua><bold>View Range")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            float value = it.floatValue();

            if (value <= 0) {
                ChatUtil.send(player, "<red>View range must be greater than 0.");
                return;
            }

            this.hologram.setViewRange(value);
        }).withText("<green>Enter the view range multiplier. <gray>(default 1.0)").start(player);
    }
}
