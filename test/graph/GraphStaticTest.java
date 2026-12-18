package graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collections;

import org.junit.jupiter.api.Test;

/** Tests for the static methods of Graph. */
public class GraphStaticTest {

    // Testing strategy
    //   empty(): no inputs, the only output is an empty graph, observed with vertices()

    @Test
    public void testAssertionsEnabled() {
        // run with the VM argument -ea
        assertThrows(AssertionError.class, () -> { assert false; });
    }

    @Test
    public void testEmptyVerticesEmpty() {
        assertEquals(Collections.emptySet(), Graph.empty().vertices());
    }
}
