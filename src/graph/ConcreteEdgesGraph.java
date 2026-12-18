package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeSet;

/**
 * A Graph stored as a set of vertices and a list of edges.
 */
public class ConcreteEdgesGraph implements Graph<String> {

    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices, edges) = the graph whose vertices are the labels in
    //   vertices, with an edge of weight e.getWeight() from e.getSource() to
    //   e.getTarget() for every e in edges
    // Representation invariant:
    //   vertices and edges are non-null;
    //   every edge joins two labels that are in vertices and has weight > 0;
    //   no two edges have the same source and target
    // Safety from rep exposure:
    //   both fields are private and final; Strings and Edges are immutable;
    //   vertices() returns an unmodifiable copy, sources() and targets()
    //   return new maps

    /** Assert the rep invariant. */
    private void checkRep() {
        assert vertices != null && edges != null;
        Set<List<String>> seen = new HashSet<>();
        for (Edge edge : edges) {
            assert vertices.contains(edge.getSource());
            assert vertices.contains(edge.getTarget());
            assert edge.getWeight() > 0;
            assert seen.add(List.of(edge.getSource(), edge.getTarget()));
        }
    }

    @Override
    public boolean add(String vertex) {
        boolean added = vertices.add(Objects.requireNonNull(vertex));
        checkRep();
        return added;
    }

    /** @throws IllegalArgumentException if weight is negative */
    @Override
    public int set(String source, String target, int weight) {
        // building the Edge first rejects bad input before anything changes
        Edge edge = new Edge(source, target, weight);
        int previous = 0;
        for (int i = 0; i < edges.size(); i++) {
            if (edges.get(i).joins(source, target)) {
                previous = edges.remove(i).getWeight();
                break;
            }
        }
        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);
            edges.add(edge);
        }
        checkRep();
        return previous;
    }

    @Override
    public boolean remove(String vertex) {
        boolean removed = vertices.remove(vertex);
        edges.removeIf(edge -> edge.getSource().equals(vertex) || edge.getTarget().equals(vertex));
        checkRep();
        return removed;
    }

    @Override
    public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> sources = new HashMap<>();
        for (Edge edge : edges) {
            if (edge.getTarget().equals(target)) {
                sources.put(edge.getSource(), edge.getWeight());
            }
        }
        return sources;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Map<String, Integer> targets = new HashMap<>();
        for (Edge edge : edges) {
            if (edge.getSource().equals(source)) {
                targets.put(edge.getTarget(), edge.getWeight());
            }
        }
        return targets;
    }

    /**
     * @return the vertices in alphabetical order on the first line, then one
     *         line "source -> target (weight)" for each edge, sorted as text
     */
    @Override
    public String toString() {
        StringJoiner text = new StringJoiner("\n");
        text.add("vertices: " + new TreeSet<>(vertices));
        edges.stream().map(Edge::toString).sorted().forEach(text::add);
        return text.toString();
    }
}

/**
 * An immutable weighted directed edge, used only by ConcreteEdgesGraph.
 */
class Edge {

    private final String source;
    private final String target;
    private final int weight;

    // Abstraction function:
    //   AF(source, target, weight) = the edge from source to target with that weight
    // Representation invariant:
    //   source != null, target != null, weight >= 0
    // Safety from rep exposure:
    //   all fields are private, final and of immutable types

    /**
     * Make an edge from source to target.
     *
     * @throws IllegalArgumentException if source or target is null, or weight
     *         is negative
     */
    Edge(String source, String target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException("invalid edge");
        }
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }

    /** Assert the rep invariant. */
    private void checkRep() {
        assert source != null && target != null && weight >= 0;
    }

    /** @return the source vertex */
    String getSource() {
        return source;
    }

    /** @return the target vertex */
    String getTarget() {
        return target;
    }

    /** @return the weight */
    int getWeight() {
        return weight;
    }

    /** @return true if this edge goes from "from" to "to" */
    boolean joins(String from, String to) {
        return source.equals(from) && target.equals(to);
    }

    /** @return "source -> target (weight)" */
    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}
