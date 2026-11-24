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
public class NPCHologramInteractRangeButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.hologram.getInteractRange() + " blocks");
        lore.add("");
        lore.add("<yellow>Click <gray>to set how far away players can");
        lore.add("<gray>hover and click this hologram's buttons (all lines).");
        lore.add("<gray>Default is <white>" + Hologram.DEFAULT_INTERACT_RANGE + "<gray>.");

        return ItemBuilder.of(Material.TARGET)
                .name("<red><bold>Button Range")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NumberPrompt(it -> {
            double value = it.doubleValue();

            if (value <= 0) {
                ChatUtil.send(player, "<red>Button range must be greater than 0.");
                return;
            }

            this.hologram.setInteractRange(value);
        }).withText("<green>Enter the button range in blocks. <gray>(default " + Hologram.DEFAULT_INTERACT_RANGE + ")").start(player);
    }
}
