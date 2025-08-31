package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.util.ArrayList;
import java.util.List;
import NPC; // Assuming you have an NPC class somewhere

/**
 * NPC Manager - manages all NPCs in the game.
 * Handles creation, updating, and removal of NPCs.
 * 
 * Author: Xiloerfan
 */
public class NpcManager {
    private static NpcManager instance;

    // List to hold all active NPCs
    private List<NPC> npcList;

    // Private constructor for singleton
    private NpcManager() {
        npcList = new ArrayList<>();
    }

    /**
     * Get the singleton instance of NpcManager
     */
    public static NpcManager getInstance() {
        if (instance == null) {
            instance = new NpcManager();
        }
        return instance;
    }

    /**
     * Add an NPC to the manager
     */
    public void addNpc(NPC npc) {
        npcList.add(npc);
    }

    /**
     * Remove an NPC from the manager
     */
    public void removeNpc(NPC npc) {
        npcList.remove(npc);
    }

    /**
     * Update all NPCs each frame or game tick
     */
    public void updateAll() {
        for (NPC npc : npcList) {
            npc.update(); // Assuming NPC has an update() method
        }
    }

    /**
     * Clear all NPCs (e.g., on game reset)
     */
    public void clear() {
        npcList.clear();
    }

    /**
     * Get the list of all NPCs
     */
    public List<NPC> getAllNpcs() {
        return npcList;
    }
}
