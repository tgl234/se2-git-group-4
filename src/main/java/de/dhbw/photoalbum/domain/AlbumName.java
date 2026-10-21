package de.dhbw.photoalbum.domain;

import java.util.Objects;

/** Wertobjekt für einen Albumnamen nach GR-01: getrimmt 1 bis 50 Zeichen. */
public record AlbumName(String wert) {

    public static final int MAX_LAENGE = 50;

    public AlbumName {
        Objects.requireNonNull(wert, "Der Albumname darf nicht fehlen.");
        wert = wert.strip();
        int laenge = wert.codePointCount(0, wert.length());
        if (laenge == 0) {
            throw new IllegalArgumentException("Der Albumname darf nicht leer sein.");
        }
        if (laenge > MAX_LAENGE) {
            throw new IllegalArgumentException(
                    "Der Albumname darf höchstens " + MAX_LAENGE + " Zeichen haben.");
        }
    }
}
