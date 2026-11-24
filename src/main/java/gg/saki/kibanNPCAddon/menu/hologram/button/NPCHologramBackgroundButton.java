package gg.saki.kibanNPCAddon.menu.hologram.button;

import gg.saki.kiban.entity.type.hologram.Hologram;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.NPCHologramMenu;
import lombok.AllArgsConstructor;
import org.bukkit.DyeColor;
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
public class NPCHologramBackgroundButton extends Button {

    private Hologram hologram;

    @Override
    public ItemStack getItem(Player player) {
        boolean transparent = this.hologram.getBackgroundColor() == null;

        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (transparent ? "<green>Transparent" : "<dark_gray>Default box"));
        lore.add("");
        lore.add("<yellow>Click <gray>to toggle the background box (all lines).");

        return ItemBuilder.of(Material.GLASS)
                .stainedGlass(transparent ? DyeColor.WHITE : DyeColor.GRAY)
                .name("<blue><bold>Background")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.hologram.setBackgroundColor(this.hologram.getBackgroundColor() == null ? Hologram.DEFAULT_BACKGROUND : null);

        new NPCHologramMenu(this.hologram).open(player);
    }
}
