package nonogram;

import java.io.IOException;

public class Input {
    static Reader rd = new Reader();

    public static int readOneInteger() {
        try {
            return rd.nextInt();
        } catch(IOException e) {
            Printer.exceptionPrint(ExceptionMessage.INVALID_INPUT.getMessage());
            return 0;
        }
    }

    public static char readOneCharacter() {
        try {
            return rd.nextChar();
        } catch(IOException e) {
            Printer.exceptionPrint(ExceptionMessage.INVALID_INPUT.getMessage());
            return '\n';
        }
    }

    static class Reader {
        private final int SIZE = 1 << 13;
        private final byte[] buffer = new byte[SIZE];
        private int index, size;

        int nextInt() throws IOException {
            int lis = 0;
            byte c;
            boolean isMinus = false;
            while ((c = read()) <= 32);
            if (c == 45) { c = read(); isMinus = true; }
            do lis = (lis << 3) + (lis << 1) + (c & 15);
            while (isnumber(c = read()));
            return isMinus ? ~lis + 1 : lis;
        }

        long nextLong() throws IOException {
            long val = 0L;
            byte c;
            boolean neg = false;
            while ((c = read()) <= 32);
            if (c == 45) {
                neg = true;
                c = read();
            }
            do val = (val << 3) + (val << 1) + (c & 15);
            while (isnumber(c = read()));
            return neg ? -val : val;
        }

        char nextChar() throws IOException {
            byte c;
            while ((c = read()) <= 32);
            return (char) c;
        }

        String nextString() throws IOException {
            StringBuilder sb = new StringBuilder();
            byte c;
            while ((c = read()) <= 32);
            do sb.append((char) c);
            while ((c = read()) > 32);
            return sb.toString();
        }

        private boolean isnumber(byte c) {
            return 47 < c && c < 58;
        }

        private byte read() throws IOException {
            if (index == size) {
                size = System.in.read(buffer, index = 0, SIZE);
                if (size < 0) buffer[0] = -1;
            }
            return buffer[index++];
        }
    }
}