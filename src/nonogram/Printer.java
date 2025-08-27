package nonogram;

public class Printer {
    public static void boardPrint(int[] elements) {
        StringBuilder sb = new StringBuilder();

        sb.append("출력 : ");

        for(int out : elements) {
            sb.append(out == 1 ? "●" : "○");
        }

        System.out.println(sb.toString().trim());
    }

    public static void exceptionPrint(String message) {
        System.out.println(">> "+message+"\n");
    }
}
