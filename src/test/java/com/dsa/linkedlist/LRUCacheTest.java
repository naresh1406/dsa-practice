package com.dsa.linkedlist;

import com.dsa.problems.linkedlist.LRUCache;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class LRUCacheTest {

    @Test
    void lcExample() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assertThat(cache.get(1)).isEqualTo(1);      // returns 1
        cache.put(3, 3);                             // evicts key 2
        assertThat(cache.get(2)).isEqualTo(-1);     // not found
        cache.put(4, 4);                             // evicts key 1
        assertThat(cache.get(1)).isEqualTo(-1);     // not found
        assertThat(cache.get(3)).isEqualTo(3);      // returns 3
        assertThat(cache.get(4)).isEqualTo(4);      // returns 4
    }

    @Test
    void updateExistingKey() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(1, 10);                            // update key 1
        assertThat(cache.get(1)).isEqualTo(10);     // updated value
        cache.put(3, 3);                             // evicts key 2 (LRU)
        assertThat(cache.get(2)).isEqualTo(-1);
        assertThat(cache.get(3)).isEqualTo(3);
    }

    @Test
    void capacityOne() {
        LRUCache cache = new LRUCache(1);
        cache.put(1, 1);
        cache.put(2, 2);                             // evicts key 1
        assertThat(cache.get(1)).isEqualTo(-1);
        assertThat(cache.get(2)).isEqualTo(2);
    }

    @Test
    void getMakesRecent() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.get(1);                                // 1 is now most recent
        cache.put(3, 3);                             // evicts key 2 (not 1)
        assertThat(cache.get(1)).isEqualTo(1);
        assertThat(cache.get(2)).isEqualTo(-1);
        assertThat(cache.get(3)).isEqualTo(3);
    }
}
