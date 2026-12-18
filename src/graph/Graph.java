package graph;

import java.util.Map;
import java.util.Set;

/**
 * A mutable weighted directed graph with labeled vertices.
 * Vertices have distinct labels of an immutable type {@code L} when compared
 * using equals(). Edges are directed and have a positive int weight.
 *
 * The specifications are the ones given in MIT 6.005 Problem Set 2.
 *
 * @param <L> type of vertex labels in this graph, must be immutable
 */
public interface Graph<L> {

    /**
     * Create an empty graph. Only String labels are supported for now.
     *
     * @param <L> type of vertex labels in the graph, must be immutable
     * @return a new empty weighted directed graph
     */
    @SuppressWarnings("unchecked")
    public static <L> Graph<L> empty() {
        return (Graph<L>) (Graph<?>) new ConcreteVerticesGraph();
    }

    /**
     * Add a vertex to this graph.
     *
     * @param vertex label for the new vertex
     * @return true if this graph did not already include a vertex with the
     *         given label; otherwise false (and this graph is not modified)
     */
    public boolean add(L vertex);

    /**
     * Add, change, or remove a weighted directed edge in this graph.
     * If weight is nonzero, add an edge or update the weight of that edge;
     * vertices with the given labels are added to the graph if they do not
     * already exist. If weight is zero, remove the edge if it exists (the graph
     * is not otherwise modified).
     *
     * @param source label of the source vertex
     * @param target label of the target vertex
     * @param weight nonnegative weight of the edge
     * @return the previous weight of the edge, or zero if there was no such edge
     */
    public int set(L source, L target, int weight);

    /**
     * Remove a vertex from this graph; any edges to or from the vertex are
     * also removed.
     *
     * @param vertex label of the vertex to remove
     * @return true if this graph included a vertex with the given label;
     *         otherwise false (and this graph is not modified)
     */
    public boolean remove(L vertex);

    /**
     * Get all the vertices in this graph.
     *
     * @return the set of labels of vertices in this graph
     */
    public Set<L> vertices();

    /**
     * Get the vertices with edges to a target vertex.
     *
     * @param target a label
     * @return a map from each source of an edge to target to that edge's weight
     */
    public Map<L, Integer> sources(L target);

    /**
     * Get the vertices with edges from a source vertex.
     *
     * @param source a label
     * @return a map from each target of an edge from source to that edge's weight
     */
    public Map<L, Integer> targets(L source);
}
