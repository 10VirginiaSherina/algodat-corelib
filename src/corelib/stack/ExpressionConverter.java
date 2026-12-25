package corelib.stack;

/**
 * Konverter ekspresi infix ke postfix sederhana menggunakan stack.
 */
public final class ExpressionConverter {
    private ExpressionConverter() {
    }

    /**
     * Mengubah ekspresi infix menjadi postfix dipisah spasi.
     * Mendukung operand huruf/angka, tanda kurung ( ), dan operator +, -, *, /.
     */
    public static String infixToPostfix(String ekspresi) {
        if (ekspresi == null || ekspresi.trim().isEmpty()) {
            throw new IllegalArgumentException("Ekspresi tidak boleh kosong");
        }

        LinkedStack<Character> stack = new LinkedStack<>();
        StringBuilder hasil = new StringBuilder();
        boolean diDalamOperand = false;
        int saldoKurung = 0;

        for (int i = 0; i < ekspresi.length(); i++) {
            char c = ekspresi.charAt(i);

            if (c == ' ' || c == '\t') {
                diDalamOperand = false;
                continue;
            }

            if (Character.isLetterOrDigit(c)) {
                if (!diDalamOperand && hasil.length() > 0) {
                    hasil.append(' ');
                }
                hasil.append(c);
                diDalamOperand = true;
                continue;
            }

            diDalamOperand = false;

            if (c == '(') {
                stack.push(c);
                saldoKurung++;
            } else if (c == ')') {
                saldoKurung--;
                if (saldoKurung < 0) {
                    throw new IllegalArgumentException("Kurung tutup berlebih");
                }
                while (!stack.isEmpty() && stack.peek() != '(') {
                    if (hasil.length() > 0) {
                        hasil.append(' ');
                    }
                    hasil.append(stack.pop());
                }
                if (!stack.isEmpty() && stack.peek() == '(') {
                    stack.pop();
                }
            } else if (isOperator(c)) {
                while (!stack.isEmpty() && stack.peek() != '('
                        && prioritas(stack.peek()) >= prioritas(c)) {
                    if (hasil.length() > 0) {
                        hasil.append(' ');
                    }
                    hasil.append(stack.pop());
                }
                stack.push(c);
            } else {
                throw new IllegalArgumentException("Karakter tidak didukung: " + c);
            }
        }

        if (saldoKurung != 0) {
            throw new IllegalArgumentException("Kurung buka tidak seimbang");
        }

        while (!stack.isEmpty()) {
            char op = stack.pop();
            if (op == '(') {
                throw new IllegalArgumentException("Kurung buka tidak seimbang");
            }
            if (hasil.length() > 0) {
                hasil.append(' ');
            }
            hasil.append(op);
        }

        return hasil.toString();
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static int prioritas(char op) {
        if (op == '*' || op == '/') {
            return 2;
        }
        if (op == '+' || op == '-') {
            return 1;
        }
        return 0;
    }
}