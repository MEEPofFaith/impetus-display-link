package com.meepoffaith.impetusdisplay;

import java.nio.file.Paths;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.BiConsumer;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.meepoffaith.impetusdisplay.foundation.data.recipe.ImpDispStandardRecipeGen;
import com.simibubi.create.foundation.utility.FilesHelper;
import com.tterrag.registrate.providers.ProviderType;

import io.github.fabricators_of_create.porting_lib.data.ExistingFileHelper;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

// https://github.com/Fabricators-of-Create/Create/blob/mc1.20.1/fabric/dev/src/main/java/com/simibubi/create/infrastructure/data/CreateDatagen.java
public class ImpetusDisplayData implements DataGeneratorEntrypoint{
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator gen){
		ExistingFileHelper helper = ExistingFileHelper.withResources(
			Set.of("create", "hexcasting"),
			Paths.get(System.getProperty(ExistingFileHelper.EXISTING_RESOURCES))
		);
		FabricDataGenerator.Pack pack = gen.createPack();
		ImpetusDisplay.registrate().setupDatagen(pack, helper);
		gatherData(pack, helper);
	}

	public static void gatherData(FabricDataGenerator.Pack pack, ExistingFileHelper existingFileHelper){
		addExtraRegistrateData();

		pack.addProvider(ImpDispStandardRecipeGen::new);
	}

	private static void addExtraRegistrateData() {
		ImpetusDisplay.registrate().addDataGenerator(ProviderType.LANG, provider -> {
			BiConsumer<String, String> langConsumer = provider::add;

			provideDefaultLang("en_us", langConsumer);
		});
	}

	private static void provideDefaultLang(String fileName, BiConsumer<String, String> consumer) {
		String path = "assets/impetus-display/lang/default/" + fileName + ".json";
		JsonElement jsonElement = FilesHelper.loadJsonResource(path);
		if (jsonElement == null) {
			throw new IllegalStateException(String.format("Could not find default lang file: %s", path));
		}
		JsonObject jsonObject = jsonElement.getAsJsonObject();
		for (Entry<String, JsonElement> entry : jsonObject.entrySet()) {
			String key = entry.getKey();
			String value = entry.getValue().getAsString();
			consumer.accept(key, value);
		}
	}
}
