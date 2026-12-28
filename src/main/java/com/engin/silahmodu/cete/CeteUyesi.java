package com.engin.silahmodu.cete;

import com.engin.silahmodu.item.ModEsyalar;
import com.engin.silahmodu.item.Silah;
import com.engin.silahmodu.item.SilahItem;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

/** Silahlı çete üyesi. Görünüm 3 = reis. */
public class CeteUyesi extends HostileEntity {
	private static final TrackedData<Integer> CETE = DataTracker.registerData(CeteUyesi.class, TrackedDataHandlerRegistry.INTEGER);
	private static final TrackedData<Integer> GORUNUM = DataTracker.registerData(CeteUyesi.class, TrackedDataHandlerRegistry.INTEGER);
	public static final int REIS = 3;

	private static final Silah[] UYE_SILAHLARI = {
			Silah.CEP_TABANCASI, Silah.POLIS_TABANCASI, Silah.SERI_TABANCA, Silah.ALTIPATLAR, Silah.SUSTURUCULU_TABANCA,
			Silah.MINI_MAKINELI, Silah.KOMPAKT_SMG, Silah.SEHIR_SMG, Silah.TAMBURLU_SMG, Silah.SESSIZ_SMG, Silah.YILDIRIM_SMG,
			Silah.PIYADE_TUFEGI, Silah.AHSAP_TUFEK, Silah.KOMANDO_TUFEGI, Silah.KISA_GOVDELI_TUFEK, Silah.COL_TUFEGI, Silah.KAR_TUFEGI,
			Silah.CIFTE, Silah.KESIK_CIFTE, Silah.POMPALI_TUFEK, Silah.TAKTIK_POMPALI, Silah.AVCI_TUFEGI, Silah.YARI_OTO_NISANCI};
	private static final Silah[] REIS_SILAHLARI = {
			Silah.ALTIN_TABANCA, Silah.AGIR_TABANCA, Silah.KOVBOY_ALTIPATLARI, Silah.AGIR_TUFEK, Silah.KESKIN_PIYADE_TUFEGI,
			Silah.OTOMATIK_POMPALI, Silah.SURGULU_NISANCI, Silah.SESSIZ_NISANCI, Silah.AGIR_NISANCI, Silah.HAFIF_MAKINELI,
			Silah.AGIR_MAKINELI, Silah.DONER_NAMLULU, Silah.ROKETATAR, Silah.DORTLU_ROKETATAR, Silah.BOMBAATAR,
			Silah.ALEV_MAKINESI, Silah.LAZER_TUFEGI};

	public CeteUyesi(EntityType<? extends CeteUyesi> type, World world) {
		super(type, world);
		this.experiencePoints = 8;
	}

	public static DefaultAttributeContainer.Builder ozellikler() {
		return HostileEntity.createHostileAttributes()
				.add(EntityAttributes.MAX_HEALTH, 20.0)
				.add(EntityAttributes.ATTACK_DAMAGE, 3.0)
				.add(EntityAttributes.ARMOR, 2.0)
				.add(EntityAttributes.MOVEMENT_SPEED, 0.27)
				.add(EntityAttributes.FOLLOW_RANGE, 48.0);
	}

	@Override
	protected void initDataTracker(DataTracker.Builder builder) {
		super.initDataTracker(builder);
		builder.add(CETE, 0);
		builder.add(GORUNUM, 0);
	}

	@Override
	protected void initGoals() {
		this.goalSelector.add(0, new SwimGoal(this));
		this.goalSelector.add(2, new SilahliSaldiriGoal(this));
		this.goalSelector.add(6, new WanderAroundFarGoal(this, 0.8));
		this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 16f));
		this.goalSelector.add(8, new LookAroundGoal(this));
		this.targetSelector.add(1, new RevengeGoal(this, CeteUyesi.class).setGroupRevenge());
		this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, false));
	}

	/** Çeteyi, görünümü, silahı ve canı ayarlar. */
	public void hazirla(Cete cete, boolean reis) {
		this.dataTracker.set(CETE, cete.ordinal());
		this.dataTracker.set(GORUNUM, reis ? REIS : this.random.nextInt(3));
		Silah[] liste = reis ? REIS_SILAHLARI : UYE_SILAHLARI;
		Silah s = liste[this.random.nextInt(liste.length)];
		ItemStack st = new ItemStack(ModEsyalar.SILAHLAR.get(s));
		SilahItem.mermiAyarla(st, Math.max(1, s.sarjor / 2));
		this.equipStack(EquipmentSlot.MAINHAND, st);
		this.setEquipmentDropChance(EquipmentSlot.MAINHAND, reis ? 2f : 0.3f);
		this.setCustomName(Text.literal(reis ? cete.ad + " Reisi" : cete.uye).formatted(cete.renk));
		if (reis) {
			this.getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(80);
			this.getAttributeInstance(EntityAttributes.SCALE).setBaseValue(1.2);
			this.getAttributeInstance(EntityAttributes.KNOCKBACK_RESISTANCE).setBaseValue(0.6);
			this.setHealth(80f);
			this.experiencePoints = 40;
			this.setCustomNameVisible(true);
		}
	}

	@Nullable
	@Override
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason reason, @Nullable EntityData data) {
		EntityData d = super.initialize(world, difficulty, reason, data);
		hazirla(Cete.al(this.random.nextInt(4)), false);
		return d;
	}

	public Cete cete() {
		return Cete.al(this.dataTracker.get(CETE));
	}

	public int gorunum() {
		return this.dataTracker.get(GORUNUM);
	}

	public boolean reisMi() {
		return gorunum() == REIS;
	}

	@Override
	public boolean canTarget(LivingEntity hedef) {
		return !(hedef instanceof CeteUyesi) && super.canTarget(hedef);
	}

	@Override
	protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
		if (this.getMainHandStack().getItem() instanceof SilahItem it) {
			int n = it.silah.mod == Silah.Mod.ROKET ? 2 : Math.max(4, Math.min(24, it.silah.sarjor / 2));
			this.dropStack(world, new ItemStack(ModEsyalar.muhimmat(it.silah), n + this.random.nextInt(n + 1)));
		}
		super.dropEquipment(world, source, causedByPlayer);
	}

	@Override
	protected void writeCustomData(WriteView view) {
		super.writeCustomData(view);
		view.putInt("Cete", this.dataTracker.get(CETE));
		view.putInt("Gorunum", gorunum());
	}

	@Override
	protected void readCustomData(ReadView view) {
		super.readCustomData(view);
		this.dataTracker.set(CETE, view.getInt("Cete", 0));
		this.dataTracker.set(GORUNUM, view.getInt("Gorunum", 0));
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.ENTITY_PLAYER_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.ENTITY_PLAYER_DEATH;
	}
}
