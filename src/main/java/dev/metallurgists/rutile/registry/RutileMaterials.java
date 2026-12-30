package dev.metallurgists.rutile.registry;

import java.util.List;

import dev.metallurgists.rutile.Rutile;
import dev.metallurgists.rutile.api.material.Material;
import dev.metallurgists.rutile.api.material.Part;

public class RutileMaterials {

    public static final Material COPPER = new Material.Builder(Rutile.id("copper"))
        .setVariable(RutileVariables.HARVEST_TIER, 1)
        .addParts(RutilePartSets.METAL)
        .build();

    public static final Material IRON = new Material.Builder(Rutile.id("iron"))
        .setVariable(RutileVariables.HARVEST_TIER, 1)
        .addParts(RutilePartSets.METAL)
        .build();

    public static final Material GOLD = new Material.Builder(Rutile.id("gold"))
        .setVariable(RutileVariables.HARVEST_TIER, 1)
        .addParts(RutilePartSets.METAL)
        .build();

    public static final List<Material> MATERIALS = List.of(
        COPPER,
        IRON,
        GOLD
    );

    public static void init() {
        registerParts();
    }

    private static void registerParts() {
        for (Material material : MATERIALS) {
            for (Part part : material.parts()) {
                part.register(material.partId(part));
            }
        }
    }
}
