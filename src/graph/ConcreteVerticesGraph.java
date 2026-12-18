package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/**
 * A Graph stored as a list of vertices, each knowing its outgoing edges.
 */
public class ConcreteVerticesGraph implements Graph<String> {

    private final List<Vertex> vertices = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices) = the graph whose vertices are the labels of the Vertex
    //   objects, with an edge of weight w from v to t for every entry (t, w)
    //   in v.getTargets()
    // Representation invariant:
    //   vertices is non-null; no two Vertex objects have the same label;
    //   every target of every vertex is the label of some vertex
    // Safety from rep exposure:
    //   vertices is private and final, and the mutable Vertex objects are never
    //   returned; vertices() returns a new unmodifiable set, sources() and
    //   targets() return new maps

    /** Assert the rep invariant. */
    private void checkRep() {
        assert vertices != null;
        Set<String> labels = new HashSet<>();
        for (Vertex vertex : vertices) {
            assert labels.add(vertex.getLabel());
        }
        for (Vertex vertex : vertices) {
            assert labels.containsAll(vertex.getTargets().keySet());
        }
    }

    /** @return the vertex with this label, or null if there is none */
    private Vertex find(String label) {
        for (Vertex vertex : vertices) {
            if (vertex.getLabel().equals(label)) {
                return vertex;
            }
        }
        return null;
    }

    /** @return the vertex with this label, adding it first if needed */
    private Vertex findOrAdd(String label) {
        Vertex vertex = find(label);
        if (vertex == null) {
            vertex = new Vertex(label);
            vertices.add(vertex);
        }
        return vertex;
    }

    @Override
    public boolean add(String label) {
        Objects.requireNonNull(label);
        if (find(label) != null) {
            return false;
        }
        vertices.add(new Vertex(label));
        checkRep();
        return true;
    }

    /** @throws IllegalArgumentException if weight is negative */
    @Override
    public int set(String source, String target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException("invalid edge");
        }
        int previous = 0;
        if (weight > 0) {
            findOrAdd(target);
            previous = findOrAdd(source).setTarget(target, weight);
        } else if (find(source) != null) {
            previous = find(source).setTarget(target, 0);
        }
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String label) {
        Vertex gone = find(label);
        if (gone == null) {
            return false;
        }
        vertices.remove(gone);
        for (Vertex vertex : vertices) {
            vertex.setTarget(label, 0);
        }
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        Set<String> labels = new LinkedHashSet<>();
        for (Vertex vertex : vertices) {
            labels.add(vertex.getLabel());
        }
        return Collections.unmodifiableSet(labels);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> sources = new HashMap<>();
        for (Vertex vertex : vertices) {
            Integer weight = vertex.getTargets().get(target);
            if (weight != null) {
                sources.put(vertex.getLabel(), weight);
            }
        }
        return sources;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Vertex vertex = find(source);
        return vertex == null ? new HashMap<>() : new HashMap<>(vertex.getTargets());
    }

    /**
     * @return one line per vertex in alphabetical order, in the form
     *         "label -> {target=weight, ...}"; an empty string for an empty graph
     */
    @Override
    public String toString() {
        Map<String, String> lines = new TreeMap<>();
        for (Vertex vertex : vertices) {
            lines.put(vertex.getLabel(), vertex.toString());
        }
        return String.join("\n", lines.values());
    }
}

/**
 * A mutable vertex with its outgoing edges, used only by ConcreteVerticesGraph.
 */
class Vertex {

    private final String label;
    private final Map<String, Integer> targets = new HashMap<>();

    // Abstraction function:
    //   AF(label, targets) = the vertex named label, with an edge of weight
    //   targets.get(t) to each t in targets
    // Representation invariant:
    //   label != null; targets has no null keys and all weights are > 0
    // Safety from rep exposure:
    //   fields are private and final, label is immutable, and getTargets()
    //   returns an unmodifiable view

    /** Make a vertex with no edges. */
    Vertex(String label) {
        this.label = Objects.requireNonNull(label);
        checkRep();
    }

    /** Assert the rep invariant. */
    private void checkRep() {
        assert label != null;
        for (Map.Entry<String, Integer> edge : targets.entrySet()) {
            assert edge.getKey() != null && edge.getValue() > 0;
        }
    }

    /** @return the label */
    String getLabel() {
        return label;
    }

    /** @return read-only view of the outgoing edges, target to weight */
    Map<String, Integer> getTargets() {
        return Collections.unmodifiableMap(targets);
    }

    /**
     * Set the edge to target, or remove it if weight is zero.
     *
     * @param target label of the target, not null
     * @param weight nonnegative weight
     * @return the previous weight, or zero if there was no edge
     * @throws IllegalArgumentException if target is null or weight is negative
     */
    int setTarget(String target, int weight) {
        if (target == null || weight < 0) {
            throw new IllegalArgumentException("invalid edge");
        }
        Integer previous = weight == 0 ? targets.remove(target) : targets.put(target, weight);
        checkRep();
        return previous == null ? 0 : previous;
    }

    /** @return "label -> {target=weight, ...}" with targets in alphabetical order */
    @Override
    public String toString() {
        return label + " -> " + new TreeMap<>(targets);
    }
}
