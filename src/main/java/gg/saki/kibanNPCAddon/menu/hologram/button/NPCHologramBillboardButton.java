package gg.saki.kibanNPCAddon.menu.hologram.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.entity.type.hologram.render.Billboard;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.NPCHologramMenu;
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
public class NPCHologramBillboardButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>How every line rotates to face players.");
        lore.add("");
        lore.add(this.getOption(Billboard.FIXED, "<gray>Locked (needed for floor text)"));
        lore.add(this.getOption(Billboard.CENTER, "<gray>Always faces you (like a hologram)"));
        lore.add(this.getOption(Billboard.VERTICAL, "<gray>Faces you, stays upright"));
        lore.add(this.getOption(Billboard.HORIZONTAL, "<gray>Faces you, stays flat"));
        lore.add("");
        lore.add("<yellow>Click <gray>to cycle (applies to all lines).");

        return ItemBuilder.of(Material.ITEM_FRAME)
                .name("<light_purple><bold>Billboard")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        Billboard[] values = Billboard.values();

        this.hologram.setBillboard(values[(this.hologram.getBillboard().ordinal() + 1) % values.length]);

        new NPCHologramMenu(this.hologram).open(player);
    }

    private String getOption(Billboard option, String description) {
        return (this.hologram.getBillboard() == option ? "<green>▶ " : "<dark_gray>  ") + option.name() + " " + description;
    }
}
