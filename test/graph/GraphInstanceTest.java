package graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

/**
 * Tests for the instance methods of Graph. Each implementation's test class
 * extends this one, so these tests run against every implementation.
 */
public abstract class GraphInstanceTest {

    // Testing strategy
    //   add:      vertex new, already present
    //   set:      weight positive, zero; edge absent, present; vertices new,
    //             existing; source equal to target; the reverse direction
    //   remove:   vertex absent, isolated, with incoming and outgoing edges
    //   vertices: empty, non-empty; cannot be used to change the graph
    //   sources, targets: vertex unknown, 0, 1, many edges

    /** @return a new empty graph of the implementation being tested */
    public abstract Graph<String> emptyInstance();

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals(Set.of(), emptyInstance().vertices());
    }

    @Test
    public void testAddNewAndDuplicate() {
        Graph<String> graph = emptyInstance();
        assertTrue(graph.add("A"));
        assertFalse(graph.add("A"));
        assertEquals(Set.of("A"), graph.vertices());
    }

    @Test
    public void testSetAddsVerticesAndEdge() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("A", "B", 4));
        assertEquals(Set.of("A", "B"), graph.vertices());
        assertEquals(Map.of("B", 4), graph.targets("A"));
        assertEquals(Map.of("A", 4), graph.sources("B"));
        assertEquals(Map.of(), graph.targets("B"));
    }

    @Test
    public void testSetUpdatesWeight() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 4);
        assertEquals(4, graph.set("A", "B", 9));
        assertEquals(Map.of("B", 9), graph.targets("A"));
    }

    @Test
    public void testSetZeroRemovesEdgeOnly() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 4);
        assertEquals(4, graph.set("A", "B", 0));
        assertEquals(Map.of(), graph.targets("A"));
        assertEquals(Set.of("A", "B"), graph.vertices());
    }

    @Test
    public void testSetZeroMissingEdgeChangesNothing() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("A", "B", 0));
        assertEquals(Set.of(), graph.vertices());
    }

    @Test
    public void testDirectionsAreSeparateAndSelfLoop() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 1);
        graph.set("B", "A", 2);
        graph.set("A", "A", 3);
        assertEquals(Map.of("A", 3, "B", 1), graph.targets("A"));
        assertEquals(Map.of("A", 3, "B", 2), graph.sources("A"));
    }

    @Test
    public void testRemoveVertexAndItsEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 1);
        graph.set("B", "C", 2);
        graph.set("A", "C", 3);
        assertTrue(graph.remove("B"));
        assertEquals(Set.of("A", "C"), graph.vertices());
        assertEquals(Map.of("C", 3), graph.targets("A"));
        assertEquals(Map.of("A", 3), graph.sources("C"));
    }

    @Test
    public void testRemoveMissingVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        assertFalse(graph.remove("Z"));
        assertEquals(Set.of("A"), graph.vertices());
    }

    @Test
    public void testUnknownVertexHasNoEdges() {
        Graph<String> graph = emptyInstance();
        assertEquals(Map.of(), graph.sources("Z"));
        assertEquals(Map.of(), graph.targets("Z"));
    }

    @Test
    public void testResultsCannotChangeGraph() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 1);
        assertThrows(UnsupportedOperationException.class, () -> graph.vertices().add("C"));
        graph.targets("A").clear();
        graph.sources("B").clear();
        assertEquals(Map.of("B", 1), graph.targets("A"));
    }
}
