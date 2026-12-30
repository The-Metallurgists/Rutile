package dev.metallurgists.rutile.api.material;

import java.util.Iterator;
import java.util.Set;

public record PartSet(String name, Set<Part> parts) implements Iterable<Part> {

    public PartSet {
        parts = Set.copyOf(parts);
    }

    public static PartSet of(String name, Part... parts) {
        return new PartSet(name, Set.of(parts));
    }

    @Override
    public Iterator<Part> iterator() {
        return parts.iterator();
    }
}
