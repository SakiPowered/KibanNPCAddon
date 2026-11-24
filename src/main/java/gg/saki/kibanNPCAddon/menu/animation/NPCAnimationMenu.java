package gg.saki.kibanNPCAddon.menu.animation;

import gg.saki.kiban.Kiban;
import gg.saki.kiban.entity.EntityModule;
import gg.saki.kiban.entity.animation.EntityAnimation;
import gg.saki.kiban.entity.type.npc.NPC;
import gg.saki.kiban.menu.button.Button;
import gg.saki.kiban.menu.button.type.BackButton;
import gg.saki.kiban.menu.type.paginated.PaginatedMenu;
import gg.saki.kibanNPCAddon.menu.NPCMenu;
import gg.saki.kibanNPCAddon.menu.animation.button.NPCAnimationTypeButton;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;

import java.util.*;

/**
 * @author ROH0N
 */
@AllArgsConstructor
public class NPCAnimationMenu extends PaginatedMenu {

    private NPC npc;

    @Override
    public String getTitle(Player player) {
        return "Animations";
    }

    @Override
    public Map<Integer, Button> getStaticButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        toReturn.put(4, new BackButton(new NPCMenu(this.npc)));

        return toReturn;
    }

    @Override
    public Map<Integer, Button> getPagedButtons(Player player) {
        Map<Integer, Button> toReturn = new HashMap<>();

        for (Class<? extends EntityAnimation> type : this.getTypes()) {
            toReturn.put(toReturn.size(), new NPCAnimationTypeButton(this.npc, type));
        }

        return toReturn;
    }

    @Override
    public int getButtonsPerPage(Player player) {
        return 9 * 2;
    }

    private List<Class<? extends EntityAnimation>> getTypes() {
        Set<Class<? extends EntityAnimation>> types = new HashSet<>();

        for (EntityAnimation animation : Kiban.getInstance().getModule(EntityModule.class).getAllAnimations()) {
            if (!animation.isSupported(this.npc)) {
                continue;
            }

            types.add(animation.getClass());
        }

        List<Class<? extends EntityAnimation>> toReturn = new ArrayList<>(types);

        toReturn.sort(Comparator.comparing(Class::getSimpleName));

        return toReturn;
    }
}
