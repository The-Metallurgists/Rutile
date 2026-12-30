package dev.metallurgists.rutile.api.material;

import java.util.Objects;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import dev.metallurgists.rutile.Rutile;

public class Part {
    public static final String DEFAULT_PATTERN = "%s_%p";

    private final String name;
    private final ResourceKey<? extends Registry<?>> registryKey;
    private final String pattern;

    public Part(String name, ResourceKey<? extends Registry<?>> registryKey, String pattern) {
        validatePattern(pattern);
        this.name = Objects.requireNonNull(name, "name");
        this.registryKey = Objects.requireNonNull(registryKey, "registryKey");
        this.pattern = pattern;
    }

    public Part(String name, ResourceKey<? extends Registry<?>> registryKey) {
        this(name, registryKey, DEFAULT_PATTERN);
    }

    public static Part item(String name) {
        return new ItemPart(name);
    }

    public static Part block(String name) {
        return new BlockPart(name);
    }

    public static Part fluid(String name) {
        return new FluidPart(name);
    }

    public String name() {
        return name;
    }

    public ResourceKey<? extends Registry<?>> registryKey() {
        return registryKey;
    }

    public String pattern() {
        return pattern;
    }

    public Part withPattern(String newPattern) {
        return new Part(name, registryKey, newPattern);
    }

    public String idFor(String materialName) {
        return pattern.replace("%p", name).formatted(materialName);
    }

    public void register(String id) {
        throw new IllegalStateException("No registration handler for registry: " + registryKey);
    }

    private static void validatePattern(String pattern) {
        if (count(pattern, "%s") != 1 || count(pattern, "%p") > 1) {
            throw new IllegalArgumentException(
                "Part id pattern must contain exactly one %s (material) and a maximum of one %p (part), got: " + pattern);
        }
    }

    private static int count(String text, String token) {
        int n = 0;
        for (int i = text.indexOf(token); i >= 0; i = text.indexOf(token, i + token.length())) {
            n++;
        }
        return n;
    }

    public static class ItemPart extends Part {
        public ItemPart(String name) {
            super(name, Registries.ITEM);
        }

        public ItemPart(String name, String pattern) {
            super(name, Registries.ITEM, pattern);
        }

        @Override
        public ItemPart withPattern(String newPattern) {
            return new ItemPart(name(), newPattern);
        }

        @Override
        public void register(String id) {
            Rutile.getRegistrate()
                .item(id, Item::new)
                .register();
        }
    }

    public static class BlockPart extends Part {
        public BlockPart(String name) {
            super(name, Registries.BLOCK);
        }

        public BlockPart(String name, String pattern) {
            super(name, Registries.BLOCK, pattern);
        }

        @Override
        public BlockPart withPattern(String newPattern) {
            return new BlockPart(name(), newPattern);
        }

        @Override
        public void register(String id) {
            Rutile.getRegistrate()
                .block(id, Block::new)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .blockstate((ctx, prov) -> prov.simpleBlock(ctx.getEntry()))
                .simpleItem()
                .register();
        }
    }
}
