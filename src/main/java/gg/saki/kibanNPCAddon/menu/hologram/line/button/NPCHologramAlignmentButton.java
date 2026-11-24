package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramTextLine;
import gg.saki.kiban.entity.type.hologram.render.TextAlignment;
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
public class NPCHologramAlignmentButton extends Button {

    private HologramTextLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getAlignment().name());
        lore.add("");
        lore.add("<gray>How wrapped text is justified.");
        lore.add("<yellow>Click <gray>to cycle (CENTER / LEFT / RIGHT).");

        return ItemBuilder.of(Material.PAPER)
                .name("<white><bold>Alignment")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        TextAlignment[] values = TextAlignment.values();

        this.line.setAlignment(values[(this.line.getAlignment().ordinal() + 1) % values.length]);

        new NPCHologramTextLineMenu(this.line).open(player);
    }
}
