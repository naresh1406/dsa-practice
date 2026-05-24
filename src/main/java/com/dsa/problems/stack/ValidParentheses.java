package com.dsa.problems.stack;

import java.util.Stack;

/**
 * ============================================================
 *  LC #20 — Valid Parentheses                       [EASY]
 * ============================================================
 * Given a string with '(', ')', '{', '}', '[', ']',
 * determine if the input string is valid:
 *  - Open brackets must be closed by the same type.
 *  - Brackets must be closed in the correct order.
 *
 * Example:
 *  "()"       → true
 *  "()[]{}"   → true
 *  "(]"       → false
 *  "([)]"     → false
 *  "{[]}"     → true
 *
 * Approach: Stack  →  O(n) time | O(n) space
 *  Push every opening bracket onto the stack.
 *  For every closing bracket, check if the top of the stack
 *  is the matching opening bracket.
 * ============================================================
 */
public class ValidParentheses {

    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);                       // push opening bracket
            } else {
                if (stack.isEmpty()) return false;   // no matching opener
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty();  // all openers must have been matched
    }
}
