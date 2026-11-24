package gg.saki.kibanNPCAddon.menu.hologram.button;

import gg.saki.kiban.entity.type.hologram.line.HologramLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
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
public class NPCHologramLineEntryButton extends Button {

    private int index;
    private HologramLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Scale: <white>" + this.line.getScaleX() + "  <gray>Flat: <white>" + (this.line.isFlat() ? "Yes" : "No"));

        if (this.line instanceof HologramItemLine) {
            HologramItemLine itemLine = (HologramItemLine) this.line;

            lore.add("<gray>Transform: <white>" + itemLine.getItemTransform().name());
            lore.add("");
            lore.add("<yellow>Click <gray>to edit this item line.");

            ItemStack icon = itemLine.getItem() == null ? new ItemStack(Material.BARRIER) : itemLine.getItem().clone();

            return ItemBuilder.copyOf(icon)
                    .name("<yellow>#" + (this.index + 1) + " <white>Item")
                    .lore(lore)
                    .build();
        }

        String text = ((HologramTextLine) this.line).getText();

        lore.add("");
        lore.add("<yellow>Click <gray>to edit this line.");

        return ItemBuilder.of(Material.OAK_SIGN)
                .name("<yellow>#" + (this.index + 1) + " <white>" + (text == null || text.isEmpty() ? "<gray>(empty)" : text))
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        (this.line instanceof HologramItemLine ? new NPCHologramItemLineMenu((HologramItemLine) this.line) : new NPCHologramTextLineMenu((HologramTextLine) this.line)).open(player);
    }
}
