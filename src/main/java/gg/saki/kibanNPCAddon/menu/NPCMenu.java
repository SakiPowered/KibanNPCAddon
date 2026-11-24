package gg.saki.kibanNPCAddon.menu;

import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.Menu;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kibanNPCAddon.menu.button.NPCAnimationButton;
import gg.saki.kibanNPCAddon.menu.button.NPCCommandsButton;
import gg.saki.kibanNPCAddon.menu.button.NPCDescriptionButton;
import gg.saki.kibanNPCAddon.menu.button.NPCEquipmentButton;
import gg.saki.kibanNPCAddon.menu.button.NPCFacesButton;
import gg.saki.kibanNPCAddon.menu.button.NPCGlowButton;
import gg.saki.kibanNPCAddon.menu.button.NPCHideDescriptionButton;
import gg.saki.kibanNPCAddon.menu.button.NPCHitEffectsButton;
import gg.saki.kibanNPCAddon.menu.button.NPCHologramButton;
import gg.saki.kibanNPCAddon.menu.button.NPCImmovableButton;
import gg.saki.kibanNPCAddon.menu.button.NPCMainHandButton;
import gg.saki.kibanNPCAddon.menu.button.NPCMoveButton;
import gg.saki.kibanNPCAddon.menu.button.NPCPoseButton;
import gg.saki.kibanNPCAddon.menu.button.NPCSkinButton;
import gg.saki.kibanNPCAddon.menu.button.NPCSkinLayersButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCMenu extends Menu {

    private NPC npc;

    @Override
    public String getTitle(Player player) {
        return this.npc.getName();
    }

    @Override
    public Map<Integer, Button> getButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(10, new NPCSkinButton(this.npc));
        toReturn.put(11, new NPCFacesButton(this.npc));
        toReturn.put(12, new NPCEquipmentButton(this.npc));
        toReturn.put(13, new NPCAnimationButton(this.npc));
        toReturn.put(14, new NPCCommandsButton(this, this.npc));
        toReturn.put(15, new NPCHologramButton(this.npc));
        toReturn.put(16, new BackButton(new NPCEditorMenu()));

        toReturn.put(19, new NPCHitEffectsButton(this.npc));
        toReturn.put(20, new NPCMoveButton(this.npc));

        toReturn.put(28, new NPCPoseButton(this.npc));
        toReturn.put(29, new NPCImmovableButton(this.npc));
        toReturn.put(30, new NPCMainHandButton(this.npc));
        toReturn.put(31, new NPCSkinLayersButton(this.npc));
        toReturn.put(32, new NPCDescriptionButton(this.npc));
        toReturn.put(33, new NPCHideDescriptionButton(this.npc));
        toReturn.put(34, new NPCGlowButton(this.npc));

        toReturn.putAll(this.npc.getEditorButtons());

        return toReturn;
    }

    @Override
    public boolean isFill(Player player, Map<Integer, Button> buttons) {
        return true;
    }

    @Override
    public int getSize(Player player, Map<Integer, Button> buttons) {
        return 9 * 5;
    }
}
