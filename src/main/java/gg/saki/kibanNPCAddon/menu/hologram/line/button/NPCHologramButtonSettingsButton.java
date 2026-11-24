package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.line.click.NPCHologramLineButtonMenu;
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
public class NPCHologramButtonSettingsButton extends Button {

    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Clickable: " + (this.line.isClickable() ? "<green>On" : "<red>Off"));
        lore.add("<gray>Grow on hover: " + (this.line.isGrowOnHover() ? "<green>On" : "<red>Off"));
        lore.add("<gray>Commands: <white>" + this.line.getClickCommands().size());
        lore.add("");
        lore.add("<gray>Make this line a button players can");
        lore.add("<gray>click, that grows when they look at it.");
        lore.add("<yellow>Click <gray>to open.");

        return ItemBuilder.of(Material.STONE_BUTTON)
                .name("<gold><bold>Button Settings")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        new NPCHologramLineButtonMenu(this.line).open(player);
    }
}
