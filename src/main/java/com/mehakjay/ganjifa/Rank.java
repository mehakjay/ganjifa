package com.mehakjay.ganjifa;

public enum Rank {
    ONE(1,"1"), TWO(2,"2"), THREE(3,"3"), FOUR(4,"4"), FIVE(5,"5"),
    SIX(6,"6"), SEVEN(7,"7"), EIGHT(8,"8"), NINE(9,"9"), TEN(10,"10"),
    WAZIR(11,"Wazir"), MIR(12,"Mir");
    private final int value; private final String label;
    Rank(int value, String label) { this.value = value; this.label = label; }
    public int value() { return value; }
    public String label() { return label; }
}
