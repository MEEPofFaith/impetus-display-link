package com.meepoffaith.impetusdisplay;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;

import com.simibubi.create.compat.archEx.ArchExCompat;
import com.simibubi.create.infrastructure.data.GeneratedEntriesProvider;

import io.github.fabricators_of_create.porting_lib.data.ExistingFileHelper;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;

// https://github.com/Fabricators-of-Create/Create/blob/mc1.20.1/fabric/dev/src/main/java/com/simibubi/create/infrastructure/data/CreateDatagen.java
public class ImpetusDisplayData implements DataGeneratorEntrypoint{
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator gen){
		Path existing = Paths.get(System.getProperty(ExistingFileHelper.EXISTING_RESOURCES));
		ExistingFileHelper helper = ExistingFileHelper.withResources(Set.of("create", "hexcasting") , existing);
		FabricDataGenerator.Pack pack = gen.createPack();
		ImpetusDisplay.registrate().setupDatagen(pack, helper);
		gatherData(pack, helper);
	}

	public static void gatherData(FabricDataGenerator.Pack pack, ExistingFileHelper existingFileHelper){
		addExtraRegistrateData();
	}

	private static void addExtraRegistrateData() {

	}
}
