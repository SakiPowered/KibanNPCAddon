package gg.saki.kibanNPCAddon.menu.equipment;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kiban.util.item.ItemPart;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import gg.saki.kibanNPCAddon.menu.equipment.button.NPCEquipmentSlotButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCEquipmentMenu extends Menu {

    private NPC npc;

    @Override
    public String getTitle(Player player) {
        return "Equipment";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(10, new NPCEquipmentSlotButton(this.npc, ItemPart.HAND));
        toReturn.put(11, new NPCEquipmentSlotButton(this.npc, ItemPart.HELMET));
        toReturn.put(12, new NPCEquipmentSlotButton(this.npc, ItemPart.CHESTPLATE));
        toReturn.put(13, new NPCEquipmentSlotButton(this.npc, ItemPart.LEGGINGS));
        toReturn.put(14, new NPCEquipmentSlotButton(this.npc, ItemPart.BOOTS));

        toReturn.put(16, new BackButton(new NPCMenu(this.npc)));

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 3;
    }
}
