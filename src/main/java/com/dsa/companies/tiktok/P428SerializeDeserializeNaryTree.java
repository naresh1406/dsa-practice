package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #428 — Serialize and Deserialize N-ary Tree           [HARD]
 * ============================================================
 * Design an algorithm to serialize and deserialize an N-ary tree,
 * where each node holds a value and a List<Node> of children
 * (arbitrary count, not just 0/2 like a binary tree).
 *
 * Example:
 *  Input : root = [1,null,3,2,4,null,5,6]  (LeetCode's level-order-
 *          with-null-separators N-ary encoding)
 *  serialize(root) -> some string encoding
 *  deserialize(serialize(root)) -> structurally identical tree
 *
 * Constraints:
 *  0 <= number of nodes <= 10^4, -1000 <= Node.val <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A binary tree can use a single "#" per missing child
 * because every node implicitly has exactly 2 fixed slots (left,
 * right) — a null marker just fills a known slot. An N-ary node has a
 * VARIABLE number of children, so there's no fixed slot to mark as
 * empty; instead we must explicitly encode HOW MANY children follow
 * (or use an explicit end-of-children sentinel), or deserialization
 * has no way to know when one node's children stop and the next
 * sibling begins.
 *
 * THE TRICK — DFS preorder with child-count encoding: for each node
 * write "value childCount" and recursively serialize each child.
 * During deserialization, read value, read childCount, then
 * recursively deserialize exactly that many children. This is
 * unambiguous because the count is read BEFORE attempting to parse
 * the children, so the parser always knows exactly how many recursive
 * calls to make. (LeetCode's own encoding instead uses a "null after
 * each sibling group" separator — functionally the same idea, just an
 * end-marker instead of a count; we implement the count-based version
 * since it's the cleaner trick to reason about.)
 * ============================================================
 */
public class P428SerializeDeserializeNaryTree {

    static class Node {
        int val;
        List<Node> children;
        Node() { children = new ArrayList<>(); }
        Node(int val) { this.val = val; children = new ArrayList<>(); }
        Node(int val, List<Node> children) { this.val = val; this.children = children; }
    }

    // ── APPROACH 1: BFS level order with explicit child-count markers ─
    // Time : serialize/deserialize O(n)  |  Space: O(n)
    // Each dequeued node writes "val,childCount," then enqueues its
    // children; reconstruction mirrors the same queue-driven expansion.
    static class CodecBFS {
        public String serialize(Node root) {
            if (root == null) return "";
            StringBuilder sb = new StringBuilder();
            Queue<Node> queue = new LinkedList<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                Node node = queue.poll();
                sb.append(node.val).append(',').append(node.children.size()).append(',');
                queue.addAll(node.children);
            }
            return sb.toString();
        }

        public Node deserialize(String data) {
            if (data.isEmpty()) return null;
            String[] tokens = data.split(",");
            int i = 0;
            Node root = new Node(Integer.parseInt(tokens[i++]));
            int rootChildCount = Integer.parseInt(tokens[i++]);
            Queue<Node> queue = new LinkedList<>();
            Queue<Integer> pendingChildCounts = new LinkedList<>();
            queue.offer(root);
            pendingChildCounts.offer(rootChildCount);

            while (!queue.isEmpty()) {
                Node parent = queue.poll();
                int childCount = pendingChildCounts.poll();
                for (int c = 0; c < childCount; c++) {
                    Node child = new Node(Integer.parseInt(tokens[i++]));
                    int grandChildCount = Integer.parseInt(tokens[i++]);
                    parent.children.add(child);
                    queue.offer(child);
                    pendingChildCounts.offer(grandChildCount);
                }
            }
            return root;
        }
    }

    // ── APPROACH 2: Optimal — DFS preorder with child-count encoding ──
    // Time : serialize/deserialize O(n)  |  Space: O(n) (+ O(h) recursion)
    // TRICK: write childCount right after the node's value so the
    // recursive parser knows exactly how many children to pull next —
    // no separator/end-marker scanning required.
    static class CodecDFS {
        public String serialize(Node root) {
            StringBuilder sb = new StringBuilder();
            serializeHelper(root, sb);
            return sb.toString();
        }

        private void serializeHelper(Node node, StringBuilder sb) {
            if (node == null) return; // only called for a non-null root; children loop guards nulls
            sb.append(node.val).append(',').append(node.children.size()).append(',');
            for (Node child : node.children) {
                serializeHelper(child, sb);
            }
        }

        public Node deserialize(String data) {
            if (data.isEmpty()) return null;
            Deque<String> tokens = new ArrayDeque<>(Arrays.asList(data.split(",")));
            return deserializeHelper(tokens);
        }

        private Node deserializeHelper(Deque<String> tokens) {
            int val = Integer.parseInt(tokens.poll());
            int childCount = Integer.parseInt(tokens.poll());
            Node node = new Node(val);
            for (int c = 0; c < childCount; c++) {
                node.children.add(deserializeHelper(tokens));
            }
            return node;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    private static Node buildSample() {
        //         1
        //       / | \
        //      3  2  4
        //     / \
        //    5   6
        Node n5 = new Node(5);
        Node n6 = new Node(6);
        Node n3 = new Node(3, new ArrayList<>(List.of(n5, n6)));
        Node n2 = new Node(2);
        Node n4 = new Node(4);
        return new Node(1, new ArrayList<>(List.of(n3, n2, n4)));
    }

    private static boolean sameTree(Node a, Node b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a.val != b.val || a.children.size() != b.children.size()) return false;
        for (int i = 0; i < a.children.size(); i++) {
            if (!sameTree(a.children.get(i), b.children.get(i))) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Node original = buildSample();

        CodecBFS bfs = new CodecBFS();
        Node bfsTree = bfs.deserialize(bfs.serialize(original));
        System.out.println("BFS round-trip matches: " + sameTree(original, bfsTree)); // true

        CodecDFS dfs = new CodecDFS();
        Node dfsTree = dfs.deserialize(dfs.serialize(original));
        System.out.println("DFS round-trip matches: " + sameTree(original, dfsTree)); // true

        System.out.println("Empty round-trip matches: " + (dfs.deserialize(dfs.serialize(null)) == null)); // true
    }
}
