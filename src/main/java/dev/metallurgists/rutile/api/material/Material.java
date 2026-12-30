package dev.metallurgists.rutile.api.material;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import net.minecraft.resources.ResourceLocation;

public final class Material {
    private final ResourceLocation id;
    private final Map<VariableKey<?>, Object> variables;
    private final Map<ModuleKey<?>, Object> modules;
    private final Set<Part> parts;

    public Material(
        ResourceLocation id,
        Map<VariableKey<?>, Object> variables,
        Map<ModuleKey<?>, Object> modules,
        Set<Part> parts
    ) {
        this.id = id;
        this.variables = Map.copyOf(variables);
        this.modules = Map.copyOf(modules);
        this.parts = Set.copyOf(parts);
    }

    public ResourceLocation id() {
        return id;
    }

    public Map<VariableKey<?>, Object> variables() {
        return variables;
    }

    public Map<ModuleKey<?>, Object> modules() {
        return modules;
    }

    public Set<Part> parts() {
        return parts;
    }

    public <T> T getVariable(VariableKey<T> key) {
        Object value = variables.get(key);
        return value != null ? key.type().cast(value) : key.defaultValue();
    }

    public <T> Optional<T> getModule(ModuleKey<T> key) {
        return Optional.ofNullable(modules.get(key)).map(key.type()::cast);
    }

    public boolean hasPart(Part part) {
        return parts.contains(part);
    }

    public String partId(Part part) {
        return part.idFor(id.getPath());
    }

    public List<String> partIds() {
        return parts.stream().map(this::partId).toList();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Material other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    public static final class Builder {
        private final ResourceLocation id;
        private final Map<VariableKey<?>, Object> variables = new HashMap<>();
        private final Map<ModuleKey<?>, Object> modules = new HashMap<>();
        private final Set<Part> parts = new LinkedHashSet<>();

        public Builder(ResourceLocation id) {
            this.id = id;
        }

        public <T> Builder setVariable(VariableKey<T> key, T value) {
            variables.put(key, value);
            return this;
        }

        public <T> Builder setModule(ModuleKey<T> key, T module) {
            modules.put(key, module);
            return this;
        }

        public Builder addPart(Part... parts) {
            this.parts.addAll(List.of(parts));
            return this;
        }

        public Builder addParts(PartSet set) {
            parts.addAll(set.parts());
            return this;
        }

        public Material build() {
            return new Material(id, variables, modules, parts);
        }
    }
}
