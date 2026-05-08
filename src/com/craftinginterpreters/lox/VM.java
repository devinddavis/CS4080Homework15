package com.craftinginterpreters.lox;

public class VM {
    private final Object[] stack = new Object[256];
    private int stackTop = 0;

    public void push(Object value) { stack[stackTop++] = value; }
    public Object pop() { return stack[--stackTop]; }

    public void interpret(Chunk chunk) {
        int ip = 0;
        while (ip < chunk.count) {
            byte instruction = chunk.code[ip++];
            OpCode op = OpCode.values()[instruction];

            switch (op) {
                case OP_CONSTANT:
                    int constantIndex = Byte.toUnsignedInt(chunk.code[ip++]);
                    push(chunk.constants.values[constantIndex]);
                    break;
                case OP_ADD:
                    double b = (double) pop();
                    double a = (double) pop();
                    push(a + b);
                    break;
                case OP_RETURN:
                    return;
                default:
                    System.err.println("Unknown opcode");
                    return;
            }
        }
    }
}