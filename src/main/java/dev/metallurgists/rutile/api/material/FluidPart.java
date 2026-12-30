package dev.metallurgists.rutile.api.material;

import net.minecraft.core.registries.Registries;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import dev.metallurgists.rutile.Rutile;

public final class FluidPart extends Part {

    public FluidPart(String name) {
        super(name, Registries.FLUID);
    }

    public FluidPart(String name, String pattern) {
        super(name, Registries.FLUID, pattern);
    }

    @Override
    public FluidPart withPattern(String newPattern) {
        return new FluidPart(name(), newPattern);
    }

    @Override
    public void register(String id) {
        Rutile.getRegistrate()
            .fluid(id,
                Rutile.id("block/" + id + "_still"),
                Rutile.id("block/" + id + "_flow"))
            .source(BaseFlowingFluid.Source::new)
            .bucket()
            .build()
            .register();
    }
}
