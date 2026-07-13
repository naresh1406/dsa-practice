package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #224 — Basic Calculator                             [HARD]
 * ============================================================
 * Evaluate a string expression containing non-negative integers,
 * '+', '-', '(', ')', and spaces. No '*' or '/'.
 *
 * Example:
 *  Input : "(1+(4+5+2)-3)+(6+8)"
 *  Output: 23
 *
 * Constraints:
 *  1 <= s.length <= 3*10^5
 *  s consists of digits, '+', '-', '(', ')', and ' '
 *  s is a valid expression
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: instead of building an explicit AST and evaluating
 * it (which is the "natural" but heavier approach), collapse the
 * whole expression into a single running accumulator using a stack
 * that only ever stores the "sign multiplier and partial result to
 * resume" at each nesting level.
 *
 * Maintain: `result` (running total), `sign` (+1/-1 to apply to the
 * NEXT number), `num` (digits accumulated so far).
 *   - digit: num = num*10 + digit
 *   - '+'/'-': fold `num` into result using current `sign`, reset num,
 *              update sign for the next term
 *   - '(': push (result-so-far, sign-so-far) onto the stack, then
 *          reset result=0, sign=1 to evaluate the sub-expression
 *          fresh, as if it were its own standalone expression
 *   - ')': fold the trailing num into result, then POP the saved
 *          (outerResult, outerSign) and combine:
 *          result = outerResult + outerSign * result
 *
 * WHY THIS WORKS: a parenthesized sub-expression evaluates to some
 * number V; from the perspective of the OUTER expression, that
 * whole sub-expression is just "a value with a sign in front of
 * it" — exactly what we saved on the stack. So resuming outer
 * context after ')' is just one multiply-add, no tree traversal
 * needed.
 * ============================================================
 */
public class P224BasicCalculator {

    // ── APPROACH 1: Brute Force — recursive-descent parser + AST ───────
    // Time : O(n)  |  Space: O(n) (tree nodes + recursion stack)
    // Builds an actual expression tree then evaluates it. Correct, but
    // heavier than necessary for an expression with only +/- and parens
    // (no operator precedence issue to justify a full AST here).
    private int pos;
    private String expr;

    public int calculateAST(String s) {
        this.expr = s.replaceAll("\\s+", "");
        this.pos = 0;
        Node root = parseExpr();
        return eval(root);
    }

    private static class Node {
        char op; // '+', '-', or 0 for a leaf number
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
        Node(char op, Node left, Node right) { this.op = op; this.left = left; this.right = right; }
    }

    private Node parseExpr() {
        Node node = parseTerm();
        while (pos < expr.length() && (expr.charAt(pos) == '+' || expr.charAt(pos) == '-')) {
            char op = expr.charAt(pos++);
            Node right = parseTerm();
            node = new Node(op, node, right);
        }
        return node;
    }

    private Node parseTerm() {
        if (expr.charAt(pos) == '(') {
            pos++; // consume '('
            Node inner = parseExpr();
            pos++; // consume ')'
            return inner;
        }
        int start = pos;
        while (pos < expr.length() && Character.isDigit(expr.charAt(pos))) pos++;
        return new Node(Integer.parseInt(expr.substring(start, pos)));
    }

    private int eval(Node node) {
        if (node.op == 0) return node.val;
        int l = eval(node.left), r = eval(node.right);
        return node.op == '+' ? l + r : l - r;
    }

    // ── APPROACH 2: Optimal — single pass, stack of (sign,result) ──────
    // Time : O(n)  |  Space: O(n) worst case (nesting depth)
    // TRICK: on '(' push current (result, sign) context; on ')' pop and
    // fold the just-finished sub-expression back into the outer context
    // as a single signed value — no AST needed.
    public int calculateOptimal(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int sign = 1;
        int num = 0;

        for (int i = 0; i <= s.length(); i++) {
            char c = i < s.length() ? s.charAt(i) : '\0';

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+' || c == '-' || c == '\0' || c == ')') {
                result += sign * num;
                num = 0;
                if (c == '+') sign = 1;
                else if (c == '-') sign = -1;
                else if (c == ')') {
                    int outerSign = stack.pop();
                    int outerResult = stack.pop();
                    result = outerResult + outerSign * result;
                }
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            }
            // spaces are ignored
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P224BasicCalculator sol = new P224BasicCalculator();

        String[] tests = {
                "(1+(4+5+2)-3)+(6+8)",
                "1 + 1",
                " 2-1 + 2 ",
                "(1+(4+5+2)-3)+(6+8)",
                "2-(5-6)",
        };
        int[] expected = {23, 2, 3, 23, 3};

        for (int i = 0; i < tests.length; i++) {
            String s = tests[i];
            int ast = sol.calculateAST(s);
            int opt = sol.calculateOptimal(s);
            System.out.printf("s=%-25s expected=%d ast=%d optimal=%d%n", "\"" + s + "\"", expected[i], ast, opt);
        }
    }
}
