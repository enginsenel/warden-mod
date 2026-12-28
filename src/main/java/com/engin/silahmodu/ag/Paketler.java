package com.engin.silahmodu.ag;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.savas.Ates;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public final class Paketler {
	private Paketler() {
	}

	/** İstemci -> sunucu: tetik çekildi. */
	public record AtesPaketi(boolean nisan) implements CustomPayload {
		public static final Id<AtesPaketi> ID = new Id<>(SilahModu.id("ates"));
		public static final PacketCodec<RegistryByteBuf, AtesPaketi> CODEC =
				PacketCodec.tuple(PacketCodecs.BOOLEAN, AtesPaketi::nisan, AtesPaketi::new);

		@Override
		public Id<? extends CustomPayload> getId() {
			return ID;
		}
	}

	/** İstemci -> sunucu: şarjör değiştir. */
	public record DoldurPaketi() implements CustomPayload {
		public static final Id<DoldurPaketi> ID = new Id<>(SilahModu.id("doldur"));
		public static final PacketCodec<RegistryByteBuf, DoldurPaketi> CODEC = PacketCodec.unit(new DoldurPaketi());

		@Override
		public Id<? extends CustomPayload> getId() {
			return ID;
		}
	}

	/** Sunucu -> istemci: isabet işareti (0 isabet, 1 kafadan, 2 öldü). */
	public record IsabetPaketi(int tur) implements CustomPayload {
		public static final Id<IsabetPaketi> ID = new Id<>(SilahModu.id("isabet"));
		public static final PacketCodec<RegistryByteBuf, IsabetPaketi> CODEC =
				PacketCodec.tuple(PacketCodecs.VAR_INT, IsabetPaketi::tur, IsabetPaketi::new);

		@Override
		public Id<? extends CustomPayload> getId() {
			return ID;
		}
	}

	public static void kaydet() {
		PayloadTypeRegistry.playC2S().register(AtesPaketi.ID, AtesPaketi.CODEC);
		PayloadTypeRegistry.playC2S().register(DoldurPaketi.ID, DoldurPaketi.CODEC);
		PayloadTypeRegistry.playS2C().register(IsabetPaketi.ID, IsabetPaketi.CODEC);
		ServerPlayNetworking.registerGlobalReceiver(AtesPaketi.ID, (p, ctx) -> Ates.oyuncuAtesi(ctx.player(), p.nisan()));
		ServerPlayNetworking.registerGlobalReceiver(DoldurPaketi.ID, (p, ctx) -> Ates.doldur(ctx.player()));
	}
}
