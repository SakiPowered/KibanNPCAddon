package gg.saki.kibanNPCAddon.menu.skin;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.entity.type.npc.NPCModelPart;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import gg.saki.kibanNPCAddon.menu.skin.button.NPCSkinLayerButton;
import lombok.AllArgsConstructor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCSkinLayersMenu extends Menu {

    private NPC npc;

    @Override
    public String getTitle(Player player) {
        return "Skin Layers";
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(10, new NPCSkinLayerButton(this.npc, NPCModelPart.HAT, Material.LEATHER_HELMET, "Hat"));
        toReturn.put(11, new NPCSkinLayerButton(this.npc, NPCModelPart.JACKET, Material.LEATHER_CHESTPLATE, "Jacket"));
        toReturn.put(12, new NPCSkinLayerButton(this.npc, NPCModelPart.LEFT_SLEEVE, Material.LEATHER_CHESTPLATE, "Left Sleeve"));
        toReturn.put(13, new NPCSkinLayerButton(this.npc, NPCModelPart.RIGHT_SLEEVE, Material.LEATHER_CHESTPLATE, "Right Sleeve"));
        toReturn.put(14, new NPCSkinLayerButton(this.npc, NPCModelPart.LEFT_PANTS_LEG, Material.LEATHER_LEGGINGS, "Left Trouser Leg"));
        toReturn.put(15, new NPCSkinLayerButton(this.npc, NPCModelPart.RIGHT_PANTS_LEG, Material.LEATHER_LEGGINGS, "Right Trouser Leg"));
        toReturn.put(16, new NPCSkinLayerButton(this.npc, NPCModelPart.CAPE, Material.ELYTRA, "Cape"));

        toReturn.put(22, new BackButton(new NPCMenu(this.npc)));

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
