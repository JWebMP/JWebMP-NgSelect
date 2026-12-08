package com.jwebmp.plugins.ngselect;

/**
 * The ng-select {@code dropdownPosition} input values.
 */
public enum NgSelectDropDownPosition {
    Bottom,
    Top,
    Left,
    Right,
    Auto;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
