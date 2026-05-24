package com.dsa.graphs;

import com.dsa.problems.graphs.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class Blind75GraphsTest {

    // ── Course Schedule ───────────────────────────────────────────────
    @Test void canFinishTrue()  { assertThat(new CourseSchedule().canFinish(2, new int[][]{{1,0}})).isTrue(); }
    @Test void canFinishFalse() { assertThat(new CourseSchedule().canFinish(2, new int[][]{{1,0},{0,1}})).isFalse(); }
    @Test void canFinishDFS()   { assertThat(new CourseSchedule().canFinishDFS(2, new int[][]{{1,0}})).isTrue(); }

    // ── Graph Valid Tree ──────────────────────────────────────────────
    @Test void validTreeTrue()  { assertThat(new GraphValidTree().validTree(5, new int[][]{{0,1},{0,2},{0,3},{1,4}})).isTrue(); }
    @Test void validTreeFalse() { assertThat(new GraphValidTree().validTree(5, new int[][]{{0,1},{1,2},{2,3},{1,3},{1,4}})).isFalse(); }

    // ── Number of Connected Components ───────────────────────────────
    @Test void connectedComps()  { assertThat(new NumberOfConnectedComponents().countComponents(5, new int[][]{{0,1},{1,2},{3,4}})).isEqualTo(2); }
    @Test void connectedComps2() { assertThat(new NumberOfConnectedComponents().countComponents(5, new int[][]{{0,1},{1,2},{2,3},{3,4}})).isEqualTo(1); }

    // ── Pacific Atlantic ──────────────────────────────────────────────
    @Test void pacificAtlantic() {
        int[][] h = {{1,2,2,3,5},{3,2,3,4,4},{2,4,5,3,1},{6,7,1,4,5},{5,1,1,2,4}};
        assertThat(new PacificAtlanticWaterFlow().pacificAtlantic(h)).hasSize(7);
    }

    // ── Alien Dictionary ──────────────────────────────────────────────
    @Test void alienDict()    { assertThat(new AlienDictionary().alienOrder(new String[]{"wrt","wrf","er","ett","rftt"})).isEqualTo("wertf"); }
    @Test void alienDictInv() { assertThat(new AlienDictionary().alienOrder(new String[]{"z","x"})).isEqualTo("zx"); }
    @Test void alienDictCycle(){ assertThat(new AlienDictionary().alienOrder(new String[]{"z","x","z"})).isEqualTo(""); }
}
