package graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Set;

import org.junit.jupiter.api.Test;

/** Runs the Graph tests on ConcreteEdgesGraph, plus its own tests. */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    // Testing strategy for toString(): empty graph, isolated vertex, many edges
    // Testing strategy for Edge: getters, toString, weight zero, positive,
    //   negative, null source or target

    @Test
    public void testSetNegativeWeightRejected() {
        Graph<String> graph = emptyInstance();
        assertThrows(IllegalArgumentException.class, () -> graph.set("A", "B", -1));
        assertEquals(Set.of(), graph.vertices());
    }

    @Test
    public void testToString() {
        Graph<String> graph = emptyInstance();
        assertEquals("vertices: []", graph.toString());
        graph.set("B", "C", 2);
        graph.set("A", "B", 3);
        graph.add("D");
        assertEquals("vertices: [A, B, C, D]\nA -> B (3)\nB -> C (2)", graph.toString());
    }

    @Test
    public void testEdgeObservers() {
        Edge edge = new Edge("A", "B", 5);
        assertEquals("A", edge.getSource());
        assertEquals("B", edge.getTarget());
        assertEquals(5, edge.getWeight());
        assertEquals("A -> B (5)", edge.toString());
        assertEquals(0, new Edge("A", "B", 0).getWeight());
    }

    @Test
    public void testEdgeRejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> new Edge(null, "B", 1));
        assertThrows(IllegalArgumentException.class, () -> new Edge("A", null, 1));
        assertThrows(IllegalArgumentException.class, () -> new Edge("A", "B", -1));
    }
}
