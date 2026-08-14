package dev.codex.shaderlessoutline;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class OutlineConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("shaderless_outline.json");
	private static Data data = new Data();

	private OutlineConfig() {}

	public static Data get() { return data; }

	public static void load() {
		try {
			if (Files.exists(PATH)) {
				Data loaded = GSON.fromJson(Files.readString(PATH), Data.class);
				if (loaded != null) data = loaded;
			}
		} catch (Exception ignored) {
			data = new Data();
		}
		data.clamp();
	}

	public static void save() {
		data.clamp();
		try {
			Files.createDirectories(PATH.getParent());
			Files.writeString(PATH, GSON.toJson(data));
		} catch (IOException ignored) {
		}
	}

	public static void reset() { data = new Data(); }

	public static final class Data {
		public int red = 255;
		public int green = 255;
		public int blue = 255;
		public float thickness = 3.0F;

		public String postEffectSuffix() {
			int halfPixels = Math.round(thickness * 2.0F);
			return halfPixels % 2 == 0 ? Integer.toString(halfPixels / 2) : halfPixels / 2 + "_5";
		}

		private void clamp() {
			red = Math.clamp(red, 0, 255);
			green = Math.clamp(green, 0, 255);
			blue = Math.clamp(blue, 0, 255);
			thickness = Math.clamp(Math.round(thickness * 2.0F) / 2.0F, 1.0F, 10.0F);
		}
	}
}
