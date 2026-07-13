package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #68 — Text Justification                            [HARD]
 * ============================================================
 * Given an array of words and a maxWidth, format the text into
 * lines of exactly maxWidth characters, fully justified (extra
 * spaces distributed as evenly as possible, left gaps get priority
 * when spaces don't divide evenly). The last line, and any line
 * with a single word, is left-justified with trailing spaces to
 * pad out to maxWidth.
 *
 * Example:
 *  Input : words = ["This","is","an","example","of","text","justification."], maxWidth = 16
 *  Output: [
 *    "This    is    an",
 *    "example  of text",
 *    "justification.  "
 *  ]
 *
 * Constraints:
 *  1 <= words.length <= 300
 *  1 <= words[i].length <= 20
 *  words[i] consists of only English letters/symbols
 *  1 <= maxWidth <= 100
 *  words[i].length <= maxWidth
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: this problem has essentially one correct approach —
 * greedily pack as many words as fit on each line (fit test: total
 * word lengths + at least 1 space between each pair <= maxWidth),
 * then justify. The only real design decision is HOW you distribute
 * the extra spaces once you know which words are on a line.
 *
 * SPACE DISTRIBUTION TRICK (avoids simulation): once a line's words
 * are fixed, let
 *     totalWordLen = sum of word lengths on this line
 *     spaces       = maxWidth - totalWordLen
 *     gaps         = words.size() - 1        (number of gaps between words)
 * Then:
 *     base  = spaces / gaps    (every gap gets at least this many spaces)
 *     extra = spaces % gaps    (this many gaps get ONE more space each)
 * The LEFTMOST `extra` gaps get `base+1` spaces; the rest get `base`.
 * This distributes the remainder correctly in one arithmetic step —
 * no need to simulate "add a space to each gap round-robin."
 *
 * EDGE CASES: a line with exactly ONE word has gaps=0 (would divide
 * by zero) — such lines, and the LAST line of the whole output, are
 * always left-justified: words joined by a single space, then padded
 * with trailing spaces to maxWidth.
 * ============================================================
 */
public class P68TextJustification {

    // ── APPROACH 1: Greedy packing + naive left-justify-then-pad ───────
    // Time : O(total characters)  |  Space: O(total characters) for output
    // Packs words greedily but does NOT fully justify interior lines —
    // just left-justifies everything with single spaces then pads the
    // line with trailing spaces. This under-fills the visual "block"
    // look real text justification requires; included to contrast with
    // the properly-justified optimal version below.
    public List<String> fullJustifyNaiveLeftPad(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = words.length;

        while (i < n) {
            int lineLen = words[i].length();
            int j = i + 1;
            while (j < n && lineLen + 1 + words[j].length() <= maxWidth) {
                lineLen += 1 + words[j].length();
                j++;
            }

            StringBuilder line = new StringBuilder();
            for (int k = i; k < j; k++) {
                if (k > i) line.append(' ');
                line.append(words[k]);
            }
            while (line.length() < maxWidth) line.append(' ');
            result.add(line.toString());

            i = j;
        }
        return result;
    }

    // ── APPROACH 2: Optimal — greedy packing + even space distribution ─
    // Time : O(total characters)  |  Space: O(total characters) for output
    // TRICK: spaces/gaps + leftmost (spaces%gaps) gaps get one extra
    // space — computed directly, no simulation needed.
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = words.length;

        while (i < n) {
            int lineLen = words[i].length();
            int j = i + 1;
            while (j < n && lineLen + 1 + words[j].length() <= maxWidth) {
                lineLen += 1 + words[j].length();
                j++;
            }

            int wordCount = j - i;
            boolean isLastLine = (j == n);

            StringBuilder line = new StringBuilder();
            if (wordCount == 1 || isLastLine) {
                // left-justify: single space between words, pad right
                for (int k = i; k < j; k++) {
                    if (k > i) line.append(' ');
                    line.append(words[k]);
                }
                while (line.length() < maxWidth) line.append(' ');
            } else {
                int totalWordLen = 0;
                for (int k = i; k < j; k++) totalWordLen += words[k].length();
                int spaces = maxWidth - totalWordLen;
                int gaps = wordCount - 1;
                int base = spaces / gaps;
                int extra = spaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int gapIdx = k - i;
                        int spacesHere = base + (gapIdx < extra ? 1 : 0);
                        line.append(" ".repeat(spacesHere));
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P68TextJustification sol = new P68TextJustification();

        String[] words1 = {"This", "is", "an", "example", "of", "text", "justification."};
        print("Test 1 (optimal)", sol.fullJustify(words1, 16));
        print("Test 1 (naive left-pad)", sol.fullJustifyNaiveLeftPad(words1, 16));

        String[] words2 = {"What", "must", "be", "acknowledgment", "shall", "be"};
        print("Test 2 (optimal)", sol.fullJustify(words2, 16));

        String[] words3 = {"Science", "is", "what", "we", "understand", "well", "enough", "to", "explain",
                "to", "a", "computer.", "Art", "is", "everything", "else", "we", "do"};
        print("Test 3 (optimal)", sol.fullJustify(words3, 20));
    }

    private static void print(String label, List<String> lines) {
        System.out.println(label + ":");
        for (String line : lines) System.out.println("[" + line + "]");
        System.out.println();
    }
}
