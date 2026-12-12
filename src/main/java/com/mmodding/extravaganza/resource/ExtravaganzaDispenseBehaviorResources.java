package com.mmodding.extravaganza.resource;

import com.mmodding.extravaganza.dispenser.HeliumBalloonDispenseBehavior;
import com.mmodding.extravaganza.init.ExtravaganzaDispenseBehaviors;
import com.mmodding.library.core.api.AdvancedContainer;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.data.worldgen.BootstrapContext;

import java.util.List;

public class ExtravaganzaDispenseBehaviorResources {

	public static void configure(AdvancedContainer mod, BootstrapContext<List<DispenseBehavior>> dispenseBehaviors) {
		dispenseBehaviors.register(ExtravaganzaDispenseBehaviors.HELIUM_BALLOON, List.of(HeliumBalloonDispenseBehavior.INSTANCE));
	}
}
