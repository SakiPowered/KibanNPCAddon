package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.entity.type.hologram.render.ItemTransform;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramItemLineMenu;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCHologramItemTransformButton extends Button {

    private static final List<ItemTransform> TRANSFORMS = Arrays.asList(
            ItemTransform.FIXED,
            ItemTransform.GROUND,
            ItemTransform.GUI,
            ItemTransform.HEAD,
            ItemTransform.NONE
    );

    private HologramItemLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>Current: <white>" + this.line.getItemTransform().name());
        lore.add("");
        lore.add("<gray>FIXED <dark_gray>- flat, like an icon on a wall");
        lore.add("<gray>GROUND <dark_gray>- small dropped-item look");
        lore.add("<gray>GUI / HEAD <dark_gray>- inventory / head renders");
        lore.add("");
        lore.add("<yellow>Click <gray>to cycle.");

        return ItemBuilder.of(Material.ARMOR_STAND)
                .name("<light_purple><bold>Display Mode")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        int index = Math.max(TRANSFORMS.indexOf(this.line.getItemTransform()), 0);

        this.line.setItemTransform(TRANSFORMS.get((index + 1) % TRANSFORMS.size()));

        new NPCHologramItemLineMenu(this.line).open(player);
    }
}
