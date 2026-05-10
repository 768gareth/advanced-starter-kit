package StarterEquipmentExpanded;

import necesse.engine.modLoader.annotations.ModEntry;
import necesse.inventory.lootTable.LootItemInterface;
import necesse.inventory.lootTable.LootTable;
import necesse.inventory.lootTable.LootTablePresets;
import necesse.inventory.lootTable.lootItem.LootItem;

@ModEntry
public class StarterEquipmentExpanded 
{
    public void init() 
    {
        System.out.println("[Advanced Starter Kit] Initialising mod via patches...");
        System.out.println("[Advanced Starter Kit] Updating starter house chest loot...");
        LootTablePresets.startChest = new LootTable
        (
            new LootItemInterface[] 
            {
                (LootItemInterface) new LootItem("settlementflag"), 
                (LootItemInterface) new LootItem("coin", 500),
                (LootItemInterface) new LootItem("oaklog", 250), 
                (LootItemInterface) new LootItem("stone", 150),
                (LootItemInterface) new LootItem("torch", 25), 
                (LootItemInterface) new LootItem("farmland", 20),
                (LootItemInterface) new LootItem("wheatseed", 20), 
                (LootItemInterface) new LootItem("bread", 10),
                (LootItemInterface) new LootItem("ironbomb", 10),
                (LootItemInterface) new LootItem("oaksapling", 10), 
                (LootItemInterface) new LootItem("storagebox", 3),
                (LootItemInterface) new LootItem("oakbed", 3), 
                (LootItemInterface) new LootItem("grainmill"),
                (LootItemInterface) new LootItem("ironanvil"), 
                (LootItemInterface) new LootItem("forge")
            }
        );
    }
}
