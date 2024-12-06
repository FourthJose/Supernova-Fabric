package net.fourthjose.supernova.elements.extended.item;

import java.util.List;

import com.google.common.collect.ImmutableList;

import net.fourthjose.supernova.sounds.SoundEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Tool.Rule;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class WardenStaff extends SwordItem {
	private int cooldown;
	private String description;

	public WardenStaff(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus, float attackRangeBonus,
			int cooldown, Item.Properties properties) {
		super(properties.durability(material.durability() + 500).repairable(material.repairItems())
				.enchantable(material.enchantmentValue() + 3)
				.component(DataComponents.TOOL,
						new Tool(List.of(Rule.minesAndDrops(
								HolderSet.direct(new Holder[] { Blocks.COBWEB.builtInRegistryHolder() }), 15.0F),
								Rule.overrideSpeed(BuiltInRegistries
										.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK)
										.getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)),
								1.0F, 2))
				.attributes(ItemAttributeModifiers.builder()
						.add(Attributes.ATTACK_DAMAGE,
								new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
										(double) (attackDamageBonus + material.attackDamageBonus()),
										AttributeModifier.Operation.ADD_VALUE),
								EquipmentSlotGroup.MAINHAND)
						.add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
								(double) attackSpeedBonus, AttributeModifier.Operation.ADD_VALUE),
								EquipmentSlotGroup.MAINHAND)
						.add(Attributes.ENTITY_INTERACTION_RANGE,
								new AttributeModifier(ResourceLocation.withDefaultNamespace("entity_interaction_range"),
										attackRangeBonus, AttributeModifier.Operation.ADD_VALUE),
								EquipmentSlotGroup.MAINHAND)
						.build()));
		this.cooldown = cooldown;
	}

	public WardenStaff(ToolMaterial material, float attackDamageBonus, float attackSpeedBonus, float attackRangeBonus,
			int cooldown, Boolean description, Item.Properties properties) {
		this(material, attackDamageBonus, attackSpeedBonus, attackRangeBonus, cooldown, properties);
		if (description)
			this.description = "warden_staff";
	}

	@Override
	public float getDestroySpeed(ItemStack stack, BlockState blockState) {
		return 1.0F;
	}

	@Override
	public InteractionResult use(Level world, Player player, InteractionHand hand) {
		ItemStack item = player.getItemInHand(hand);
		if (hand != InteractionHand.MAIN_HAND || world.isClientSide())
			return InteractionResult.FAIL;

		ServerLevel serverWorld = (ServerLevel) world;

		item.hurtAndBreak(1, serverWorld, player, it -> {
			player.onEquippedItemBroken(it, EquipmentSlot.MAINHAND);
		});

		serverWorld.playSound(null, player.blockPosition(), SoundEvents.PLAYER_SONIC_BOOM.get(),
				SoundSource.PLAYERS, 3.0F, 1.0F);
		player.getCooldowns().addCooldown(item, this.cooldown);

		Vec3 playerEyePos = player.getEyePosition();
		Vec3 normViewVec = player.getLookAngle().normalize();

		double step = 0.8D;

		for (int i = 1; i < 11; ++i) {
			Vec3 finalVector = playerEyePos.add(normViewVec.scale((double) i));
			serverWorld.sendParticles(ParticleTypes.SONIC_BOOM, finalVector.x, finalVector.y,
					finalVector.z, 1, 0.0D, 0.0D, 0.0D,
					0.0D);

			List<Entity> closeEntities = serverWorld.getEntitiesOfClass(Entity.class,
					new AABB(finalVector.x - step, finalVector.y - step, finalVector.z - step,
							finalVector.x + step, finalVector.y + step, finalVector.z + step));

			for (Entity entity : closeEntities) {
				if (entity instanceof LivingEntity && !(entity.is(player))) {
					LivingEntity mob = (LivingEntity) entity;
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
	 * @Override
	 * public void TextoVarAtributos(ItemStack item, List<Component> lista, Boolean
	 * condición) {
	 * if (this.description != "") {
	 * if (!condición) {
	 * lista.add(CommonComponents.EMPTY);
	 * }
	 * lista.addAll(ImmutableList.of(
	 * Component.translatable("desc.item.habilidades").append(":")
	 * .withStyle(ChatFormatting.GRAY),
	 * Component.literal(" ").append(Component.translatable("desc.item.sonic_boom"))
	 * .append(" (").append(Component.keybind("key.use")).append(")")
	 * .withStyle(ChatFormatting.GOLD),
	 * Component.literal("  15 ")
	 * .append(Component.translatable("atributos_extra.dano_absoluto"))
	 * .withStyle(ChatFormatting.RED),
	 * Component.literal("  3s ")
	 * .append(Component.translatable("atributos_extra.cooldown"))
	 * .withStyle(ChatFormatting.RED)));
	 * }
	 * }
	 */
}