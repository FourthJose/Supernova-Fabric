package star.fourthjose.supernova.elements.extended.item;

import java.util.List;
import java.util.function.Consumer;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import star.fourthjose.supernova.sounds.SoundEvents;

public class WardenStaff extends RangedMeleeItem {
    private final int cooldown;

    public WardenStaff(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus, float attackRangeBonus, int cooldown, Item.Properties properties) {
        super(material, attackDamageBonus, attackSpeedBonus, attackRangeBonus, properties);
        this.cooldown = cooldown;
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState blockState) {
        return 1.0F;
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack item = player.getItemInHand(hand);
        if (world.isClientSide()) return InteractionResult.FAIL;

        ServerLevel serverWorld = (ServerLevel) world;
        EquipmentSlot slot = hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
        ServerPlayer serverPlayer = player instanceof ServerPlayer sp ? sp : null;
        item.hurtAndBreak(1, serverWorld, serverPlayer, it -> player.onEquippedItemBroken(it, slot));

        serverWorld.playSound(null, player.blockPosition(), SoundEvents.PLAYER_SONIC_BOOM, SoundSource.PLAYERS, 3.0F, 1.0F);
        player.getCooldowns().addCooldown(item, this.cooldown);

        Vec3 playerEyePos = player.getEyePosition();
        Vec3 normViewVec = player.getLookAngle().normalize();

        double step = 0.8D;

        for (int i = 1; i < 11; ++i) {
            Vec3 finalVector = playerEyePos.add(normViewVec.scale((double) i));
            serverWorld.sendParticles(ParticleTypes.SONIC_BOOM, finalVector.x, finalVector.y, finalVector.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);

            List<Entity> closeEntities = serverWorld.getEntitiesOfClass(Entity.class, new AABB(finalVector.x - step, finalVector.y - step, finalVector.z - step, finalVector.x + step, finalVector.y + step, finalVector.z + step));

            for (Entity entity : closeEntities) {
                if (entity instanceof LivingEntity mob && (entity != player)) {
                    if (!(mob instanceof ArmorStand)) {
                        mob.hurtServer(serverWorld, serverWorld.damageSources().sonicBoom(player), 15.0F);
                        double d1 = 0.5 * (1.0 - mob.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
                        double d0 = 2.5 * (1.0 - mob.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
                        mob.push(normViewVec.x() * d0, normViewVec.y() * d1, normViewVec.z() * d0);
                    }
                }
            }
        }

        return InteractionResult.SUCCESS_SERVER;
    }

	/*
	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay tooltipDisplay,
			Consumer<Component> tooltipAdder, TooltipFlag flag) {
		tooltipAdder.accept(CommonComponents.EMPTY);
		tooltipAdder.accept(Component.translatable("desc.item.habilidades").append(":")
				.withStyle(ChatFormatting.GRAY));
		tooltipAdder.accept(Component.literal(" ").append(Component.translatable("desc.item.sonic_boom"))
				.append(" (").append(Component.keybind("key.use")).append(")")
				.withStyle(ChatFormatting.GOLD));
		tooltipAdder.accept(Component.literal("  15 ")
				.append(Component.translatable("atributos_extra.dano_absoluto"))
				.withStyle(ChatFormatting.RED));
		tooltipAdder.accept(Component.literal("  " + (this.cooldown / 20) + "s ")
				.append(Component.translatable("atributos_extra.cooldown"))
				.withStyle(ChatFormatting.RED));
	}
	*/
}