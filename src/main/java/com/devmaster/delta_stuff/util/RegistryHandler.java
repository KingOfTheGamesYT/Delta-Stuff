package com.devmaster.delta_stuff.util;


import com.devmaster.delta_stuff.misc.DeltaStuff;
import net.minecraft.core.registries.Registries;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nonnull;
import java.util.List;

public class RegistryHandler {

    // === Deferred Registers ===
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DeltaStuff.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, DeltaStuff.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DeltaStuff.MOD_ID);

    // === Blocks ===
  //  public static final RegistryObject<Block> RUBY_BLOCK = BLOCKS.register("ruby_block", () -> new ABlock("ruby_block", Block.Properties.of().strength(3.0F, 3.0F).sound(SoundType.METAL).requiresCorrectToolForDrops(), 0).addInfo("§cTemp Tooltip For Now§c"));

    // === Items ===
   // public static final RegistryObject<Item> BIORAPTOR_SCALE = ITEMS.register("bioraptor_scale", () -> new AItem(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON)) {{addInfo("Temp Tooltip For Now");}});

    // === Special Items ===

    // === Weapons ===
    //public static final RegistryObject<Item> MANTIS_CLAW = ITEMS.register("mantis_claw", () -> new Sword(new Item.Properties().durability(1)) {{this.addInfo("§2You killed a Mantis. This is your reward! Not only does it do a respectable amount of damage,", "§2but with every hit it sucks half a heart out of its victim... and gives it to you!");}@Override protected ConfigValues getConfigValues() {return new ConfigValues(DZConfig.getMantisClawDurability(), DZConfig.getMantisClawDamage(), DZConfig.getMantisClawEfficiency(), DZConfig.getMantisClawAttackSpeed(), DZConfig.getMantisClawHarvestLevel(), DZConfig.getMantisClawEnchantability(), DZConfig.getMantisClawHitCost());}@Override public boolean hurtEnemy(@Nonnull ItemStack stack, @Nonnull LivingEntity target, @Nonnull LivingEntity attacker) {stack.hurtAndBreak(getConfigValues().hitCost, attacker, entity -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));if (!attacker.level().isClientSide()) {target.heal(-2.0F);attacker.heal(2.0F);}return true;}@Override public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {return false;}});

    // === Tools ===
  //  public static final RegistryObject<Item> KYANITE_AXE = ITEMS.register("kyanite_axe", () -> new Axe(createTempTier(), 0, 0f, new Item.Properties()) {@Override protected ConfigValues getConfigValues() {return new ConfigValues(DZConfig.getKyaniteAxeDurability(), DZConfig.getKyaniteAxeDamage(), DZConfig.getKyaniteAxeEfficiency(), DZConfig.getKyaniteAxeAttackSpeed(), DZConfig.getKyaniteAxeHarvestLevel(), DZConfig.getKyaniteAxeEnchantability(), DZConfig.getKyaniteAxeHitCost());}@Override public int getMaxDamage(ItemStack stack) {return getConfigValues().durability;}@Override public int getEnchantmentValue() {return getConfigValues().enchantability;}@Override public boolean hurtEnemy(@Nonnull ItemStack stack, @Nonnull LivingEntity target, @Nonnull LivingEntity attacker) {stack.hurtAndBreak(getConfigValues().hitCost, attacker, entity -> entity.broadcastBreakEvent(EquipmentSlot.MAINHAND));return true;}@Override public void appendHoverText(@Nonnull ItemStack stack, @Nonnull Level world, @Nonnull List<Component> tooltip, @Nonnull TooltipFlag flag) {super.appendHoverText(stack, world, tooltip, flag);}@Override public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {return false;}});


    // === Armor ===
   // public static final RegistryObject<ArmorItem> COARSE_AMETHYST_HELMET = ITEMS.register("coarse_amethyst_helmet", () -> new Armour(() -> createCoarseAmethystArmorTier(ArmorItem.Type.HELMET), ArmorItem.Type.HELMET, new Item.Properties().rarity(Rarity.COMMON), () -> DZConfig.getCoarseAmethystHelmetHitCost(), "\u00A75Glittering\u00A75"));
     // private static ArmourTier createCoarseAmethystArmorTier(ArmorItem.Type type) {return new ArmourTier("coarse_amethyst", () -> getCoarseAmethystDurabilityForType(type), () -> getCoarseAmethystArmorForType(type), () -> getCoarseAmethystEnchantabilityForType(type), () -> getCoarseAmethystToughnessForType(type), () -> getCoarseAmethystKnockbackResistanceForType(type), true, () -> Ingredient.of(RegistryHandler.COARSE_AMETHYST.get()));}private static int getCoarseAmethystDurabilityForType(ArmorItem.Type type) {return switch (type) {case HELMET -> DZConfig.getCoarseAmethystHelmetDurability();case CHESTPLATE -> DZConfig.getCoarseAmethystChestplateDurability();case LEGGINGS -> DZConfig.getCoarseAmethystLeggingsDurability();case BOOTS -> DZConfig.getCoarseAmethystBootsDurability();};}private static int getCoarseAmethystArmorForType(ArmorItem.Type type) {return switch (type) {case HELMET -> DZConfig.getCoarseAmethystHelmetArmor();case CHESTPLATE -> DZConfig.getCoarseAmethystChestplateArmor();case LEGGINGS -> DZConfig.getCoarseAmethystLeggingsArmor();case BOOTS -> DZConfig.getCoarseAmethystBootsArmor();};}private static int getCoarseAmethystEnchantabilityForType(ArmorItem.Type type) {return switch (type) {case HELMET -> DZConfig.getCoarseAmethystHelmetEnchantability();case CHESTPLATE -> DZConfig.getCoarseAmethystChestplateEnchantability();case LEGGINGS -> DZConfig.getCoarseAmethystLeggingsEnchantability();case BOOTS -> DZConfig.getCoarseAmethystBootsEnchantability();};}private static float getCoarseAmethystToughnessForType(ArmorItem.Type type) {return (float) switch (type) {case HELMET -> DZConfig.getCoarseAmethystHelmetToughness();case CHESTPLATE -> DZConfig.getCoarseAmethystChestplateToughness();case LEGGINGS -> DZConfig.getCoarseAmethystLeggingsToughness();case BOOTS -> DZConfig.getCoarseAmethystBootsToughness();};}private static float getCoarseAmethystKnockbackResistanceForType(ArmorItem.Type type) {return (float) switch (type) {case HELMET -> DZConfig.getCoarseAmethystHelmetKnockBackResistance();case CHESTPLATE -> DZConfig.getCoarseAmethystChestplateKnockBackResistance();case LEGGINGS -> DZConfig.getCoarseAmethystLeggingsKnockBackResistance();case BOOTS -> DZConfig.getCoarseAmethystBootsKnockBackResistance();};}

    // === Creative Tabs ===
    public static final RegistryObject<CreativeModeTab> A_ADVENTUREKRAFT_A_ITEMS_TAB = CREATIVE_MODE_TABS.register(
            "aadventurekraftaitems",
            RegistryHandler::createItemsTab);

    public static void init(IEventBus modEventBus) {
        // Register all deferred registers with the mod event bus
        ITEMS.register(modEventBus);
        BLOCKS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }

    // === Creative Tab ===
    private static CreativeModeTab createItemsTab() {
        return CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.delta"))
               // .icon(() -> new ItemStack(COARSE_AMETHYST.get()))
                .displayItems((params, output) -> {
                  //  output.accept(BASILISK_SCALE.get());

                })
                .withBackgroundLocation(new ResourceLocation("dangerzone", "textures/gui/inventory_tab.png"))
                .withTabsImage(new ResourceLocation("dangerzone", "textures/gui/tab_icons.png"))
                .build();
    }
}