package com.craftinginterpreters.lox;

public class Lox {
    public static void main(String[] args) {
        Chunk chunk = new Chunk();
        VM vm = new VM();

        int constant1 = chunk.addConstant(1.2);
        int constant2 = chunk.addConstant(3.4);

        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal());
        chunk.writeChunk((byte) constant1);

        chunk.writeChunk((byte) OpCode.OP_CONSTANT.ordinal());
        chunk.writeChunk((byte) constant2);

        chunk.writeChunk((byte) OpCode.OP_ADD.ordinal());
        chunk.writeChunk((byte) OpCode.OP_RETURN.ordinal());

        long start = System.nanoTime();
        vm.interpret(chunk);
        long end = System.nanoTime();

        System.out.println("Execution result");
        System.out.println(vm.pop());
        System.out.println("Execution time in nanoseconds");
        System.out.println(end - start);
        System.out.println("Optimization chapter completed successfully");
    }
}