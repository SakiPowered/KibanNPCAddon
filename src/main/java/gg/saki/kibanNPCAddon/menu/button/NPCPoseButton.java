package gg.saki.kibanNPCAddon.menu.button;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.entity.type.npc.NPCPose;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.util.item.ItemBuilder;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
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
public class NPCPoseButton extends Button {

    private NPC npc;

    @Override
    public ItemStack getItem(Player player) {
        List<String> lore = new ArrayList<>();

        lore.add("<gray>How the NPC holds itself.");
        lore.add("");
        lore.add(this.getOption(NPCPose.STANDING, "<gray>Upright, the usual"));
        lore.add(this.getOption(NPCPose.SNEAKING, "<gray>Crouched"));
        lore.add(this.getOption(NPCPose.SWIMMING, "<gray>Lying flat, as if swimming"));
        lore.add(this.getOption(NPCPose.FALL_FLYING, "<gray>Gliding on elytra"));
        lore.add(this.getOption(NPCPose.SLEEPING, "<gray>Lying down"));
        lore.add("");
        lore.add("<yellow>Click <gray>to cycle.");

        return ItemBuilder.of(Material.ARMOR_STAND)
                .name("<light_purple><bold>Pose")
                .lore(lore)
                .build();
    }

    @Override
    public void onClick(Player player, InventoryClickEvent event) {
        this.npc.setPose(this.npc.getPose().next());

        new NPCMenu(this.npc).open(player);
    }

    private String getOption(NPCPose option, String description) {
        return (this.npc.getPose() == option ? "<green>▶ " : "<dark_gray>  ") + option.name() + " " + description;
    }
}
