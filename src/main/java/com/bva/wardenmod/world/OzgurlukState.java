package com.bva.wardenmod.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;

/** BVA Diyarı'nda kaç ruhun özgür bırakıldığını dünyaya kaydeder. */
public class OzgurlukState extends PersistentState {
	public static final int HEDEF = 10;

	public int ozgurRuhlar = 0;
	public boolean diyarOzgur = false;

	public OzgurlukState() {
	}

	private OzgurlukState(int ozgurRuhlar, boolean diyarOzgur) {
		this.ozgurRuhlar = ozgurRuhlar;
		this.diyarOzgur = diyarOzgur;
	}

	private static final Codec<OzgurlukState> CODEC = RecordCodecBuilder.create(i -> i.group(
			Codec.INT.optionalFieldOf("ozgurRuhlar", 0).forGetter(s -> s.ozgurRuhlar),
			Codec.BOOL.optionalFieldOf("diyarOzgur", false).forGetter(s -> s.diyarOzgur)
	).apply(i, OzgurlukState::new));

	private static final PersistentStateType<OzgurlukState> TYPE =
			new PersistentStateType<>("wardenmod_ozgurluk", OzgurlukState::new, CODEC, null);

	public static OzgurlukState get(ServerWorld bvaWorld) {
		return bvaWorld.getPersistentStateManager().getOrCreate(TYPE);
	}
}
