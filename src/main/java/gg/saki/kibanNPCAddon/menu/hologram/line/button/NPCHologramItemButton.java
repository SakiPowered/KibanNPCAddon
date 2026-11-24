package gg.saki.kibanNPCAddon.menu.hologram.line.button;

import gg.saki.kiban.entity.type.hologram.line.type.HologramItemLine;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.bukkit.ChatUtil;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.hologram.line.NPCHologramItemLineMenu;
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
public class NPCHologramItemButton extends Button {

    private HologramItemLine line;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>The item this line renders.");
        lore.add("");
        lore.add("<yellow>Hold an item <gray>and click to change it.");

        ItemStack icon = this.line.getItem() == null ? new ItemStack(Material.BARRIER) : this.line.getItem().clone();

        return ItemBuilder.copyOf(icon)
                .name("<aqua><bold>Item")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        ItemStack hand = player.getInventory().getItemInMainHand();

        if (hand.getType() == Material.AIR) {
            ChatUtil.send(player, "<red>Hold an item in your main hand to set it.");
            return;
        }

        this.line.setItem(hand.clone());

        new NPCHologramItemLineMenu(this.line).open(player);
    }
}
