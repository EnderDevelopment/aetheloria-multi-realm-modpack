package com.example.realmspack;

import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    /** Sylvandar, the Verdant Realm: nature, growth and the wild hunt. */
    public static final Item SYLVANDAR_CHARM = register("sylvandar_charm",
            new RealmCharmItem(new Item.Properties().stacksTo(16),
                    RealmCharmItem.lore("The forests of Sylvandar embrace you."),
                    200,
                    entity -> {
                        entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1));
                        entity.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 1200, 1));
                        entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 1, 0));
                    }));

    /** Lunareth, the Moonlit Realm: arcane light and dreams. */
    public static final Item LUNARETH_CHARM = register("lunareth_charm",
            new RealmCharmItem(new Item.Properties().stacksTo(16),
                    RealmCharmItem.lore("Moonlight of Lunareth floods your veins."),
                    300,
                    entity -> {
                        entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0));
                        entity.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 1200, 0));
                        entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 1200, 0));
                    }));

    /** Thalassar, the Drowned Realm: oceans, storms and depths. */
    public static final Item THALASSAR_CHARM = register("thalassar_charm",
            new RealmCharmItem(new Item.Properties().stacksTo(16),
                    RealmCharmItem.lore("The tides of Thalassar carry you."),
                    300,
                    entity -> {
                        entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 2400, 0));
                        entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 2400, 0));
                        entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 1200, 0));
                    }));

    /** Umbrath, the Shadow Realm: dark pacts and shadow power. */
    public static final Item UMBRATH_CHARM = register("umbrath_charm",
            new RealmCharmItem(new Item.Properties().stacksTo(16),
                    RealmCharmItem.lore("Umbrath's shadows pledge their strength."),
                    400,
                    entity -> {
                        entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 1200, 1));
                        entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 1200, 0));
                        entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
                    }));

    private ModItems() {
    }

    private static Item register(String name, Item item) {
        ResourceKey<Item> key =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FourRealmsMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(SYLVANDAR_CHARM);
            output.accept(LUNARETH_CHARM);
            output.accept(THALASSAR_CHARM);
            output.accept(UMBRATH_CHARM);
        });
    }
}
