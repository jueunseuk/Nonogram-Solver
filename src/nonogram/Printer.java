package nonogram;

public class Printer {
    public static void boardPrint(int[] elements) {
        StringBuilder sb = new StringBuilder();

        sb.append("출력 : ");

        for(int i = 0; i < elements.length; i++) {
            if(i % 5 == 0 && i > 0) sb.append(" ");
            sb.append(elements[i] == 1 ? "●" : "○");
        }

        System.out.println(sb.toString().trim());
    }

    public static void exceptionPrint(String message) {
        System.out.println(">> "+message+"\n");
    }
}
