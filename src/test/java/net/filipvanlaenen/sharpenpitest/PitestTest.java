package net.filipvanlaenen.sharpenpitest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.filipvanlaenen.kolektoj.OrderedCollection;

/**
 * Unit tests on the <code>Pitest</code>.
 */
public class PitestTest {
    /**
     * The factory method <code>of</code> with an empty collection should return a plain Pitest instance.
     */
    @Test
    public void ofWithEmptyCollectionShouldReturnPlainPitestInstance() {
        assertTrue(Pitest.of(OrderedCollection.empty()) instanceof Pitest.PlainPitest);
    }
}
