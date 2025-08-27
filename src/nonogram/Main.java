package nonogram;

import nonogram.exception.InvalidElementException;
import nonogram.message.FlowMessage;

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

        StringTokenizer st;
        int length, element;
        int[] board;
        int[] elements;
        while(start == null || start.isEmpty() || start.equalsIgnoreCase("y")) {
            System.out.println(FlowMessage.MENU);

            int menu;
            try {
                menu = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                Printer.exceptionPrint(ExceptionMessage.INVALID_NUMBER_FORMAT.getMessage());
                continue;
            }

            System.out.println(FlowMessage.LENGTH_PROMPT);

            try {
                st = new StringTokenizer(br.readLine());
                length = Integer.parseInt(st.nextToken());
                element = Integer.parseInt(st.nextToken());

                if(length < element*2 - 1) {
                    throw new IllegalArgumentException();
                }
            } catch (NumberFormatException e) {
                Printer.exceptionPrint(ExceptionMessage.INVALID_NUMBER_FORMAT.getMessage());
                continue;
            } catch (NoSuchElementException e) {
                Printer.exceptionPrint(ExceptionMessage.ELEMENT_COUNT_MISMATCH.getMessage());
                continue;
            } catch (NullPointerException e) {
                Printer.exceptionPrint(ExceptionMessage.EMPTY_INPUT.getMessage());
                continue;
            } catch (IllegalArgumentException e) {
                Printer.exceptionPrint(ExceptionMessage.INVALID_NUMBER_VALUE.getMessage());
                continue;
            } catch (Exception e) {
                Printer.exceptionPrint(ExceptionMessage.UNEXPECTED_EXCEPTION_OCCUR.getMessage());
                continue;
            }

            board = new int[length];
            elements = new int[element];

            System.out.println(FlowMessage.ELEMENT_PROMPT);

            try {
                st = new StringTokenizer(br.readLine());
                for(int i = 0; i < element; i++) {
                    elements[i] = Integer.parseInt(st.nextToken());
                }
            } catch (NumberFormatException e) {
                Printer.exceptionPrint(ExceptionMessage.INVALID_NUMBER_FORMAT.getMessage());
                continue;
            } catch (NoSuchElementException e) {
                Printer.exceptionPrint(ExceptionMessage.ELEMENT_COUNT_MISMATCH.getMessage());
                continue;
            } catch (NullPointerException e) {
                Printer.exceptionPrint(ExceptionMessage.EMPTY_INPUT.getMessage());
                continue;
            } catch (Exception e) {
                Printer.exceptionPrint(ExceptionMessage.UNEXPECTED_EXCEPTION_OCCUR.getMessage());
                continue;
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
                    System.out.println(FlowMessage.MARKING_PROMPT);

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
                    }

                    break;
                }
            }

            System.out.println("프로그램을 더 사용하시겠습니까? (Y/n)");
            start = br.readLine();
        }

        System.out.println(FlowMessage.EXIT);
    }
}