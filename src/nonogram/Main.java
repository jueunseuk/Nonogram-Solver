package nonogram;

import nonogram.exception.InvalidElementException;
import nonogram.message.FlowMessage;
import nonogram.message.ResponseMessage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println(FlowMessage.WELCOME);

        String start = br.readLine();

        int length, element;
        int[] board;
        int[] elements;
        while(start == null || start.isEmpty() || start.equalsIgnoreCase("y")) {
            System.out.println(FlowMessage.MENU);

            int menu = Input.readOneInteger();
            if(menu < 1 || menu > Menu.values().length) {
                System.out.println(ResponseMessage.INVALID_VALUE);
                continue;
            }

            System.out.println(FlowMessage.LENGTH_PROMPT);

            length = Input.readOneInteger();
            element = Input.readOneInteger();
            if(length < element*2 - 1) {
                System.out.println(ResponseMessage.TOO_LONG_ELEMENTS_SUM);
                continue;
            }

            System.out.println(FlowMessage.ELEMENT_PROMPT);

            board = new int[length];
            elements = new int[element];
            for(int i = 0; i < element; i++) {
                elements[i] = Input.readOneInteger();
            }

            switch(menu) {
                case 1: {
                    try {
                        Solver.intersection(length, elements, board);
                    } catch (InvalidElementException e) {
                        Printer.exceptionPrint(ExceptionMessage.INVALID_ELEMENT_VALUE.getMessage());
                        continue;
                    }
                    break;
                }
                case 2: {
                    System.out.println(FlowMessage.ONE_MARKING_PROMPT);

                    char[] input;
                    try {
                        input = br.readLine().toCharArray();

                        if(input.length != element) {
                            throw new InvalidElementException();
                        }

                        for (int i = 0; i < input.length; i++) {
                            if (input[i] < '0' | input[i] > '2') {
                                throw new NumberFormatException();
                            }

                            board[i] = input[i] - '0';
                        }

                        Solver.improveIntersection(length, elements, board);
                    } catch (InvalidElementException e) {
                        Printer.exceptionPrint(ExceptionMessage.ELEMENT_COUNT_MISMATCH.getMessage());
                        return;
                    } catch (NullPointerException e) {
                        Printer.exceptionPrint(ExceptionMessage.INVALID_NUMBER_FORMAT.getMessage());
                    }

                    try {
                        // 교집합 검증
                        Solver.improveIntersection(length, elements, board);

                        // 불가 셀 검증
                        Solver.neverMarking(length, elements, board);
                    } catch (Exception e) {
                        Printer.exceptionPrint(ExceptionMessage.UNEXPECTED_EXCEPTION_OCCUR.getMessage());
                    }

                    break;
                }

                case 3: {

                    break;
                }
            }

            System.out.println("프로그램을 더 사용하시겠습니까? (Y/n)");
            start = br.readLine();
        }

        System.out.println(FlowMessage.EXIT);
    }
}