package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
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
public class NPCHologramShadowButton extends Button {

    private HologramTextLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: " + (this.line.isShadowed() ? "<green>On" : "<red>Off"));
        lore.add("");
        lore.add("<yellow>Click <gray>to toggle the drop shadow behind the text.");

        return ItemBuilder.of(Material.GRAY_DYE)
                .name("<dark_gray><bold>Text Shadow")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.line.setShadowed(!this.line.isShadowed());

        new NPCHologramTextLineMenu(this.line).open(player);
    }
}
