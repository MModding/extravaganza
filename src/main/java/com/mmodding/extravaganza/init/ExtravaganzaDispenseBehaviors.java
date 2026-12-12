package com.mmodding.extravaganza.init;

import com.mmodding.extravaganza.Extravaganza;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class ExtravaganzaDispenseBehaviors {

	public static final ResourceKey<List<DispenseBehavior>> HELIUM_BALLOON = Extravaganza.createKey(Registries.DISPENSE_BEHAVIOR, "helium_balloon");
}
