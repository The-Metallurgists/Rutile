package dev.metallurgists.rutile.api.material;

import net.minecraft.resources.ResourceLocation;

public record ModuleKey<T>(ResourceLocation id, Class<T> type) {
}
