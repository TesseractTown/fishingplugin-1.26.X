package net.tesseracttown.fishingplugin.loot;

import net.fabricmc.fabric.api.loot.v3.FabricLootPoolBuilder;
import net.fabricmc.fabric.api.loot.v3.FabricLootTableBuilder;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import net.minecraft.advancements.triggers.SummonedEntityTrigger;
import net.minecraft.commands.Commands;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.packs.VanillaFishingLoot;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.commands.SummonCommand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

public class ModLootTableModifiers {
    public static void modifyLootTables(ResourceKey<LootTable> key, FabricLootTableBuilder builder
                                        , LootTableSource source, HolderLookup.Provider provider){

        // For Testing Purposes, delete later
        if (key.identifier().equals(Identifier.withDefaultNamespace("blocks/short_grass"))) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1f))
                    .when(LootItemRandomChanceCondition.randomChance(1f))
                    .add(LootItem.lootTableItem(Items.WATER_BUCKET))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 2f)).build());

            builder.pool(poolBuilder.build());
        }

            //Common Items
        if(BuiltInLootTables.FISHING_FISH.equals(key)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(1f)) // Drops 50% of the time
                    .add(LootItem.lootTableItem(Items.OAK_WOOD))
                    .add(LootItem.lootTableItem(Items.PACKED_ICE))
                    .add(LootItem.lootTableItem(Items.WATER_BUCKET))
                    .add(LootItem.lootTableItem(Items.COPPER_INGOT))
                    .add(LootItem.lootTableItem(Items.COBBLESTONE))
                    .add(LootItem.lootTableItem(Items.MOSSY_COBBLESTONE))
                    .add(LootItem.lootTableItem(Items.EMERALD))
                    .add(LootItem.lootTableItem(Items.COBBLESTONE))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 2f)).build());

            builder.pool(poolBuilder.build());
        }

            //Rare Junk
        if(BuiltInLootTables.FISHING_JUNK.equals(key)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.60f)) // Drops 15% of the time
                    .add(LootItem.lootTableItem(Items.CHERRY_BOAT))
                    .add(LootItem.lootTableItem(Items.GHAST_SPAWN_EGG))
                    .add(LootItem.lootTableItem(Items.SADDLE))
                    .add(LootItem.lootTableItem(Items.BEDROCK))
                    .add(LootItem.lootTableItem(Items.DIAMOND))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 2f)).build());

            builder.pool(poolBuilder.build());
        }

        if(BuiltInLootTables.FISHING_JUNK.equals(key)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.40f)) // Drops 100% of the time
                    .add(LootItem.lootTableItem(Items.COW_SPAWN_EGG))
                    .add(LootItem.lootTableItem(Items.WHEAT))
                    .add(LootItem.lootTableItem(Items.STICK))
                    .add(LootItem.lootTableItem(Items.SAND))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 2f)).build());

            builder.pool(poolBuilder.build());
        }

            // Rare Stuff
        if(BuiltInLootTables.FISHING_TREASURE.equals(key)) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(1f)) // Drops 100% of the time
                    .add(LootItem.lootTableItem(Items.OBSIDIAN))
                    .add(LootItem.lootTableItem(Items.ENDER_PEARL))
                    .add(LootItem.lootTableItem(Items.BLAZE_SPAWN_EGG))
                    .add(LootItem.lootTableItem(Items.BLAZE_ROD))
                    .add(LootItem.lootTableItem(Items.GOLD_INGOT))
                    .add(LootItem.lootTableItem(Items.STRING))
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(1f, 3f)).build());

            builder.pool(poolBuilder.build());
        }

    }
}
