package com.craftinginterpreters.lox;

public class ValueArray {
    public Object[] values = new Object[8];
    public int count = 0;

    public int writeValue(Object value) {
        if (count >= values.length) {
            Object[] newValues = new Object[values.length * 2];
            System.arraycopy(values, 0, newValues, 0, values.length);
            values = newValues;
        }
        values[count] = value;
        return count++;
    }
}