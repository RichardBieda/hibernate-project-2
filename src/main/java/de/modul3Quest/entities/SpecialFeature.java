package de.modul3Quest.entities;

import static java.util.Objects.isNull;

public enum SpecialFeature {

    TRAILERS("Trailers"),
    COMMENTARIES("Commentaries"),
    DELETED_SCENES("Deleted scenes"),
    BEHIND_THE_SCENES("Behind the scenes");

    private final String value;

    SpecialFeature(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static SpecialFeature getSpecialFeature(String value) {
        SpecialFeature result = null;

        try {
            result = valueOf(SpecialFeature.class, value);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }

        return result;
    }
}
