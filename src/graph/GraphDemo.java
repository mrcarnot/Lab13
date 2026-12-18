package graph;

/** Builds the same small graph with both implementations and prints it. */
public class GraphDemo {

    public static void main(String[] args) {
        show("ConcreteEdgesGraph", new ConcreteEdgesGraph());
        show("ConcreteVerticesGraph", new ConcreteVerticesGraph());
    }

    private static void show(String name, Graph<String> graph) {
        graph.set("A", "B", 3);
        graph.set("A", "C", 5);
        graph.set("B", "C", 2);
        graph.add("D");
        System.out.println("--- " + name + " ---");
        System.out.println(graph);
        System.out.println("sources(C)    : " + graph.sources("C"));
        System.out.println("set(A, B, 7)  : was " + graph.set("A", "B", 7));
        System.out.println("remove(C)     : " + graph.remove("C"));
        System.out.println("targets(A)    : " + graph.targets("A"));
        System.out.println();
    }
}
