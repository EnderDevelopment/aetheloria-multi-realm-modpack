package com.example.realmspack;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.InteractionResult;

/**
 * A realm charm. Right-clicking it grants a unique buff set themed after
 * one of the four fantasy realms and consumes one use (with a short cooldown).
 */
public class RealmCharmItem extends Item {
    public interface CharmEffect {
        void apply(LivingEntity entity);
    }

    private final Component realmLore;
    private final int cooldownTicks;
    private final CharmEffect effect;

    public RealmCharmItem(Properties properties, Component realmLore, int cooldownTicks, CharmEffect effect) {
        super(properties);
        this.realmLore = realmLore;
        this.cooldownTicks = cooldownTicks;
        this.effect = effect;
    }

    @Override
    public InteractionResult use(Level level, Player player, net.minecraft.world.InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        effect.apply(player);
        player.getCooldowns().addCooldown(stack, cooldownTicks);
        player.sendSystemMessage(realmLore.copy().withStyle(ChatFormatting.ITALIC));
        return InteractionResult.CONSUME;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, net.minecraft.world.item.component.TooltipDisplay display, java.util.function.Consumer<Component> adder, TooltipFlag flag) {
        adder.accept(realmLore.copy().withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.ITALIC));
    }

    public static Component lore(String text) {
        return Component.literal(text);
    }

    public static MobEffectInstance effect(net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effectHolder, int duration, int amplifier) {
        return new MobEffectInstance(effectHolder, duration, amplifier);
    }
}
