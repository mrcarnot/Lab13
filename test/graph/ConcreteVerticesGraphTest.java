package graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

/** Runs the Graph tests on ConcreteVerticesGraph, plus its own tests. */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }

    // Testing strategy for toString(): empty graph, isolated vertex, many edges
    // Testing strategy for Vertex: new vertex; setTarget add, update, remove,
    //   remove missing, bad input; getTargets is read-only

    @Test
    public void testSetNegativeWeightRejected() {
        Graph<String> graph = emptyInstance();
        assertThrows(IllegalArgumentException.class, () -> graph.set("A", "B", -1));
        assertEquals(Set.of(), graph.vertices());
    }

    @Test
    public void testToString() {
        Graph<String> graph = emptyInstance();
        assertEquals("", graph.toString());
        graph.set("B", "C", 2);
        graph.set("A", "C", 5);
        graph.set("A", "B", 3);
        assertEquals("A -> {B=3, C=5}\nB -> {C=2}\nC -> {}", graph.toString());
    }

    @Test
    public void testVertexSetTarget() {
        Vertex vertex = new Vertex("A");
        assertEquals("A", vertex.getLabel());
        assertEquals(Map.of(), vertex.getTargets());
        assertEquals(0, vertex.setTarget("B", 2));
        assertEquals(2, vertex.setTarget("B", 6));
        assertEquals("A -> {B=6}", vertex.toString());
        assertEquals(6, vertex.setTarget("B", 0));
        assertEquals(0, vertex.setTarget("B", 0));
        assertEquals(Map.of(), vertex.getTargets());
    }

    @Test
    public void testVertexProtectsRep() {
        Vertex vertex = new Vertex("A");
        assertThrows(IllegalArgumentException.class, () -> vertex.setTarget("B", -1));
        assertThrows(IllegalArgumentException.class, () -> vertex.setTarget(null, 1));
        assertThrows(UnsupportedOperationException.class, () -> vertex.getTargets().put("B", 1));
    }
}
