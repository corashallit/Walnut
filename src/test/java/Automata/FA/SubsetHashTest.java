package Automata.FA;

import it.unimi.dsi.fastutil.ints.IntLinkedOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.objects.Object2IntOpenCustomHashMap;
import org.junit.jupiter.api.Test;

import static Automata.FA.DeterminizationStrategies.SUBSET_HASH;
import static org.junit.jupiter.api.Assertions.*;

class SubsetHashTest {
  @Test
  void respectsSetEqualityAcrossRepresentations() {
    IntSet first = IntSet.of(0, 5, 9);
    IntSet second = new IntLinkedOpenHashSet(new int[]{9, 5, 0});
    assertTrue(SUBSET_HASH.equals(first, second));
    assertEquals(SUBSET_HASH.hashCode(first), SUBSET_HASH.hashCode(second));
    assertFalse(SUBSET_HASH.equals(first, null));
    assertFalse(SUBSET_HASH.equals(null, second));
    assertTrue(SUBSET_HASH.equals(null, null));
    assertFalse(SUBSET_HASH.equals(first, IntSet.of(1, 4, 9)));
  }

  @Test
  void separatesSubsetsOfNumberedStates() {
    // The default set hash would put these 4096 keys in at most 67 bins.
    var map = new Object2IntOpenCustomHashMap<IntSet>(SUBSET_HASH);
    var hashes = new IntOpenHashSet();
    for (int i = 0; i < 4096; i++) {
      var s = new IntOpenHashSet();
      for (int j = 0; j < 12; j++) {
        if ((i & (1 << j)) != 0) s.add(j);
      }
      s.trim();
      hashes.add(SUBSET_HASH.hashCode(s));
      map.put(s, i);
    }
    assertTrue(hashes.size() > 4000);
    assertEquals(4096, map.size());
    for (int i = 0; i < 4096; i++) {
      var s = new IntLinkedOpenHashSet();
      for (int j = 11; j >= 0; j--) {
        if ((i & (1 << j)) != 0) s.add(j);
      }
      assertEquals(i, map.getInt(s));
    }
  }
}
