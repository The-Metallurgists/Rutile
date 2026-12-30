package dev.metallurgists.rutile.api.material;

import net.minecraft.resources.ResourceLocation;

public record VariableKey<T>(ResourceLocation id, Class<T> type, T defaultValue) {}
