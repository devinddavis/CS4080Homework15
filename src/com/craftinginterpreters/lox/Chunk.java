package com.craftinginterpreters.lox;

public class Chunk {
    public byte[] code = new byte[8];
    public int count = 0;
    public final ValueArray constants = new ValueArray();

    public void writeChunk(byte byteValue) {
        if (count >= code.length) {
            byte[] newCode = new byte[code.length * 2];
            System.arraycopy(code, 0, newCode, 0, code.length);
            code = newCode;
        }
        code[count++] = byteValue;
    }

    public int addConstant(Object value) {
        return constants.writeValue(value);
    }
}