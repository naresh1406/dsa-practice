package com.dsa.companies.binance.graph;

/** Builds the same graph with every representation and cross-checks isConnected results. */
public class GraphDemo {

    public static void main(String[] args) {
        int size = 10;

        AdjacencyListGraph adjList = new AdjacencyListGraph(size);
        AdjacencyArrayGraph adjArray = new AdjacencyArrayGraph(size);
        AdjacencyMatrixGraph adjMatrix = new AdjacencyMatrixGraph(size);
        AdjacencyMapGraph adjMap = new AdjacencyMapGraph();
        EdgeListGraph edgeList = new EdgeListGraph();
        WeightedAdjacencyListGraph weightedAdjList = new WeightedAdjacencyListGraph(size);

        int[][] edges = {{0, 1}, {0, 2}, {4, 6}, {6, 8}, {5, 9}};
        for (int[] edge : edges) {
            adjList.connect(edge[0], edge[1]);
            adjArray.connect(edge[0], edge[1]);
            adjMatrix.connect(edge[0], edge[1]);
            adjMap.connect(edge[0], edge[1]);
            edgeList.connect(edge[0], edge[1]);
            weightedAdjList.connect(edge[0], edge[1], 1);
        }

        int[][] pairs = {{0, 1}, {0, 2}, {4, 6}, {6, 8}, {4, 8}, {5, 9}, {8, 9}, {9, 8}, {4, 9}};
        for (int[] pair : pairs) {
            int n1 = pair[0];
            int n2 = pair[1];
            System.out.printf(
                    "(%d, %d) -> list=%b dfs=%b dfsIter=%b array=%b matrix=%b map=%b edgeList=%b weighted=%b%n",
                    n1, n2,
                    adjList.isConnected(n1, n2),
                    adjList.isConnectedDFS(n1, n2),
                    adjList.isConnectedDFSIterative(n1, n2),
                    adjArray.isConnected(n1, n2),
                    adjMatrix.isConnected(n1, n2),
                    adjMap.isConnected(n1, n2),
                    edgeList.isConnected(n1, n2),
                    weightedAdjList.isConnected(n1, n2));
        }
    }
}
