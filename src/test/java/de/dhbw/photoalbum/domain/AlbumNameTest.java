package de.dhbw.photoalbum.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Grenzwerttests zu GR-01 (AK-01.1 bis AK-01.5). */
class AlbumNameTest {

    @Test
    void entferntRandLeerzeichen() {
        assertEquals("Urlaub", new AlbumName("  Urlaub  ").wert());
    }

    @Test
    void lehntNurLeerzeichenAb() {
        assertThrows(IllegalArgumentException.class, () -> new AlbumName("   "));
    }

    @Test
    void akzeptiertEinZeichen() {
        assertEquals("A", new AlbumName("A").wert());
    }

    @Test
    void akzeptiertFuenfzigZeichen() {
        String name = "a".repeat(50);
        assertEquals(name, new AlbumName(name).wert());
    }

    @Test
    void lehntEinundfuenfzigZeichenAb() {
        assertThrows(IllegalArgumentException.class, () -> new AlbumName("a".repeat(51)));
    }
}
