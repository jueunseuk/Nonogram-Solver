package nonogram;

import nonogram.exception.InvalidElementException;

public class Solver {

    /**
     * A simple function to find intersection of one line which row or column.
     * Function will return board as marking abstract symbols.
     */
    public static void intersection(int length, int[] elements, int[] board) throws InvalidElementException {
        int sum = -1; // 요소 사이 최소 간격 1을 고려해 -1부터 시작
        for (int element : elements) {
            sum += element;
            sum++;
        }

        if (sum > length) {
            throw new InvalidElementException();
        }

        int surplus = length - sum;

        int idx = 0;
        for (int element : elements) {
            if (element > surplus) {
                int start = idx + surplus;
                int end = idx + element - 1;

                for (int i = start; i <= end; i++) {
                    board[i] = 1;
                }
            }

            idx += element + 1;
        }

        Printer.boardPrint(board);
    }

    public static void improveIntersection(int length, int[] elements, int[] board) {
        int neverCnt = 0;
        for (int i = 0; i < board.length; i++) {
            if(board[i] == 0) {
                if(i > 0 && board[i-1] != 0) {
                    neverCnt++;
                }
            }
        }


    }

    public static void neverMarking(int length, int[] elements, int[] board) {

    }
}
