package dev.metallurgists.rutile.registry;

import dev.metallurgists.rutile.Rutile;
import dev.metallurgists.rutile.api.material.VariableKey;

public final class RutileVariables {

    public static final VariableKey<Integer> HARVEST_TIER =
            new VariableKey<>(Rutile.id("harvest_tier"), Integer.class, 0);

    public static final VariableKey<Integer> BURN_TIME =
            new VariableKey<>(Rutile.id("burn_time"), Integer.class, 0);

    private RutileVariables() {}
}
