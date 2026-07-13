package com.dsa.companies.tiktok;

/**
 * ============================================================
 *  LC #1041 — Robot Bounded In Circle                     [MEDIUM]
 * ============================================================
 * On an infinite plane, a robot starts at (0, 0) facing North. Given
 * a string `instructions` containing only 'G' (go forward 1 unit),
 * 'L' (turn 90 deg left), and 'R' (turn 90 deg right), the robot
 * performs these instructions in order, then repeats them forever.
 * Return true if there exists a circle in the plane such that the
 * robot never leaves it (i.e. the robot's path is bounded).
 *
 * Example:
 *  Input : instructions = "GGLLGG"
 *  Output: true   (robot ends up back near the start, looping)
 *
 *  Input : instructions = "GG"
 *  Output: false  (keeps moving North forever, unbounded)
 *
 * Constraints:
 *  1 <= instructions.length <= 100, instructions[i] in {'G','L','R'}
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: the robot repeats the SAME instruction string forever.
 * So its trajectory is a sequence of identical "transformations" T
 * applied over and over, where T = (net rotation after one pass, net
 * displacement after one pass, both relative to facing North at the
 * start of the pass).
 *   - If after one pass the robot faces anywhere OTHER than North,
 *     then applying T four times in a row rotates a total of 360
 *     degrees, returning to facing North — and because rotation is a
 *     LINEAR transformation, the four net displacement vectors from
 *     each pass are just the ORIGINAL displacement vector rotated by
 *     0, 90, 180, and 270 degrees. Four vectors of equal magnitude at
 *     90-degree increments around a point always sum to (0, 0) by
 *     symmetry — so after 4 passes the robot is back at the origin,
 *     no matter how far each individual pass wandered. That proves
 *     boundedness WITHOUT ever needing to simulate past one pass.
 *   - If after one pass the robot is already back at the origin, it's
 *     obviously bounded — it retraces a closed loop forever.
 *   - Otherwise (position != origin after one pass AND facing is
 *     still North), each pass repeats the exact same net displacement
 *     vector in the exact same direction forever -> position grows
 *     without bound -> NOT bounded.
 *
 * APPROACH 1 (naive simulation) exists here only to CONTRAST with the
 * proof above: brute-force simulating hundreds of steps and checking
 * "did we return near the origin" periodically works empirically on
 * small test cases but has no rigorous stopping guarantee — how many
 * repetitions is "enough" to safely conclude "unbounded"? It never
 * really is, in general. This is exactly the kind of open-ended
 * simulation the math argument below lets us completely avoid.
 *
 * APPROACH 2 (optimal/correct) simulates exactly ONE pass through the
 * instructions, tracking position (x, y) and a direction index into a
 * 4-element direction-vector array (N, E, S, W in rotational order),
 * turning left/right by retreating/advancing that index mod 4. Then
 * checks: position == origin, OR direction != North. TRICK: because
 * of the 4-passes-cancel argument, NO instruction string ever needs
 * more than one pass simulated to determine boundedness.
 * ============================================================
 */
public class P1041RobotBoundedInCircle {

    // Directions in clockwise rotational order starting at North, so that
    // "turn right" = advance index by 1, "turn left" = retreat index by 1 (mod 4).
    private static final int[][] DIRS = {
        {0, 1},   // 0: North
        {1, 0},   // 1: East
        {0, -1},  // 2: South
        {-1, 0}   // 3: West
    };

    // ── APPROACH 1: Naive — simulate many repetitions, check periodically ──
    // Time : O(passesToTry * instructions.length)  |  Space: O(1)
    // Simulates the instruction string repeated up to `passesToTry` times
    // (e.g. 400 steps' worth), checking after EACH full pass whether the
    // robot has returned to the origin. Included only to CONTRAST with
    // Approach 2's proof that a single pass always suffices — this
    // version has no formal stopping guarantee (an unbounded robot never
    // returns, so we just give up after passesToTry and guess "false",
    // which happens to be right here but isn't proven in general) and
    // wastes work on every bounded case that needs more than 1 pass to
    // visibly re-cross the origin.
    public boolean isRobotBoundedNaiveSimulation(String instructions, int passesToTry) {
        int x = 0, y = 0, dir = 0; // start at origin facing North (index 0)

        for (int pass = 1; pass <= passesToTry; pass++) {
            for (char instr : instructions.toCharArray()) {
                switch (instr) {
                    case 'G':
                        x += DIRS[dir][0];
                        y += DIRS[dir][1];
                        break;
                    case 'L':
                        dir = (dir + 3) % 4; // turn left = -90 deg
                        break;
                    case 'R':
                        dir = (dir + 1) % 4; // turn right = +90 deg
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown instruction: " + instr);
                }
            }
            if (x == 0 && y == 0) return true; // returned to origin after this pass
        }
        return false; // never returned to origin within passesToTry passes (inconclusive in general!)
    }

    // ── APPROACH 2: Optimal — simulate ONE pass, check position/direction ──
    // Time : O(instructions.length)  |  Space: O(1)
    // TRICK: bounded iff position is back at origin after one pass, OR the
    // final facing direction isn't North (in which case 4 repeats of this
    // pass are proven to cancel out both rotation and net displacement).
    public boolean isRobotBounded(String instructions) {
        int x = 0, y = 0, dir = 0; // facing North

        for (char instr : instructions.toCharArray()) {
            switch (instr) {
                case 'G':
                    x += DIRS[dir][0];
                    y += DIRS[dir][1];
                    break;
                case 'L':
                    dir = (dir + 3) % 4;
                    break;
                case 'R':
                    dir = (dir + 1) % 4;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown instruction: " + instr);
            }
        }

        // Bounded iff we're back at the origin, or we're no longer facing
        // North (so 4 repeats of this net transformation cancel out).
        return (x == 0 && y == 0) || dir != 0;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1041RobotBoundedInCircle sol = new P1041RobotBoundedInCircle();

        System.out.println(sol.isRobotBounded("GGLLGG"));                     // true
        System.out.println(sol.isRobotBoundedNaiveSimulation("GGLLGG", 400)); // true

        System.out.println(sol.isRobotBounded("GG"));                         // false
        System.out.println(sol.isRobotBoundedNaiveSimulation("GG", 400));     // false (never returns)

        System.out.println(sol.isRobotBounded("GL"));                         // true (traces a square)
        System.out.println(sol.isRobotBoundedNaiveSimulation("GL", 400));     // true

        System.out.println(sol.isRobotBounded("GRGRGRGR"));                   // true (ends facing North at origin)

        System.out.println(sol.isRobotBounded("GLGLGLG"));                    // true

        System.out.println(sol.isRobotBounded("GR"));                         // true (ends off-origin but facing East, not North)
    }
}
