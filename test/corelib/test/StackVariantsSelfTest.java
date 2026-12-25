package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.stack.ArrayStack;
import corelib.stack.ExpressionConverter;

public final class StackVariantsSelfTest {
    private StackVariantsSelfTest() {
    }

    public static void main(String[] args) {
        ujiArrayStack();
        ujiInfixToPostfix();
        System.out.println("StackVariantsSelfTest: ALL PASSED");
    }

    private static void ujiArrayStack() {
        ArrayStack<String> stack = new ArrayStack<>();
        boolean kenaError = false;
        try {
            stack.pop();
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("ArrayStack kosong harus lempar exception");
        }

        stack.push("satu");
        stack.push("dua");
        stack.push("tiga");
        cek("tiga", stack.peek(), "peek salah");
        cek("tiga", stack.pop(), "pop #1 salah");
        cek("dua", stack.pop(), "pop #2 salah");
        cek(1, stack.size(), "size salah");
        stack.clear();
        cek(true, stack.isEmpty(), "clear harus mengosongkan stack");
    }

    private static void ujiInfixToPostfix() {
        cek("A B C * +", ExpressionConverter.infixToPostfix("A + B * C"), "prioritas perkalian salah");
        cek("A B + C *", ExpressionConverter.infixToPostfix("(A + B) * C"), "tanda kurung salah");
        cek("12 3 + 4 -", ExpressionConverter.infixToPostfix("12 + 3 - 4"), "asosiatif kiri salah");
    }

    private static void cek(Object expected, Object actual, String pesan) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(pesan + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}