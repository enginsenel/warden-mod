package com.bva.wardenmod.world;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;

/** BVA Diyarı'nda kaç ruhun özgür bırakıldığını dünyaya kaydeder. */
public class OzgurlukState extends PersistentState {
	public static final int HEDEF = 10;

	public int ozgurRuhlar = 0;
	public boolean diyarOzgur = false;

	public static OzgurlukState fromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
		OzgurlukState state = new OzgurlukState();
		state.ozgurRuhlar = nbt.getInt("ozgurRuhlar");
		state.diyarOzgur = nbt.getBoolean("diyarOzgur");
		return state;
	}

	@Override
	public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
		nbt.putInt("ozgurRuhlar", ozgurRuhlar);
		nbt.putBoolean("diyarOzgur", diyarOzgur);
		return nbt;
	}

	public static OzgurlukState get(ServerWorld bvaWorld) {
		return bvaWorld.getPersistentStateManager().getOrCreate(
				new PersistentState.Type<>(OzgurlukState::new, OzgurlukState::fromNbt, null),
				"wardenmod_ozgurluk");
	}
}
