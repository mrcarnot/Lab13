# SE-314 Lab 13: Abstract Data Type

MIT 6.005 Problem Set 2, Problems 1 and 2: a mutable weighted directed graph, tested and implemented twice.

- `src/graph`: `Graph` (interface), `ConcreteEdgesGraph` (with `Edge`), `ConcreteVerticesGraph` (with `Vertex`), `GraphDemo`
- `test/graph`: `GraphStaticTest`, `GraphInstanceTest`, `ConcreteEdgesGraphTest`, `ConcreteVerticesGraphTest` (JUnit 5)

Generic labels (Problem 3) are not part of this lab; `Graph.empty()` supports String labels only.

Eclipse: File -> Open Projects from File System -> select this folder.
Run configurations are in `launch` (assertions enabled with `-ea`).
