package dev.metallurgists.rutile.registry;

import static dev.metallurgists.rutile.registry.RutileParts.*;
import dev.metallurgists.rutile.api.material.PartSet;

public final class RutilePartSets {

    public static final PartSet METAL = PartSet.of("metal",
        BLOCK,
        INGOT,
        NUGGET,
        SHEET,
        DUST,
        MOLTEN
    );

    private RutilePartSets() {}
}
