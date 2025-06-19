package me.xemor.skillslibrary2;

import com.fasterxml.jackson.annotation.JsonClassDescription;

@JsonClassDescription("A mode of operation for conditions and effects")
public enum Mode {
    SELF, OTHER, LOCATION, ITEM, ALL;

    public boolean runs(Mode target) {
        return this == Mode.ALL || this == target;
    }
}