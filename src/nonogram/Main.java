package nonogram;

import nonogram.exception.InvalidElementException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("================================");
        System.out.println("아직 교집합 추출 기능만 지원합니다.");
        System.out.println("계속 진행하시겠습니까? (Y/n)");
        System.out.println("================================");

        String start = br.readLine();

        StringTokenizer st;
        int length = 0, element = 0;
        int[] board;
        int[] elements;
        while(start == null || start.isEmpty() || start.equalsIgnoreCase("y")) {
            System.out.println("길이, 요소 개수를 공백으로 구분해서 입력해주세요.");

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
                Printer.exceptionPrint(ExceptionMessage.INSUFFICIENT_ELEMENTS.getMessage());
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

            System.out.println("각 요소를 차례대로 공백으로 구분해서 입력해주세요.");
            System.out.println("각 요소를 길이 내에 배치하는 것이 불가능할 경우 프로그램이 다시 시작됩니다.");

            try {
                st = new StringTokenizer(br.readLine());
                for(int i = 0; i < element; i++) {
                    elements[i] = Integer.parseInt(st.nextToken());
                }
            } catch (NumberFormatException e) {
                Printer.exceptionPrint(ExceptionMessage.INVALID_NUMBER_FORMAT.getMessage());
                continue;
            } catch (NoSuchElementException e) {
                Printer.exceptionPrint(ExceptionMessage.INSUFFICIENT_ELEMENTS.getMessage());
                continue;
            } catch (NullPointerException e) {
                Printer.exceptionPrint(ExceptionMessage.EMPTY_INPUT.getMessage());
                continue;
            } catch (Exception e) {
                Printer.exceptionPrint(ExceptionMessage.UNEXPECTED_EXCEPTION_OCCUR.getMessage());
                continue;
            }

            try {
                Solver.intersection(length, elements, board);
            } catch (InvalidElementException e) {
                Printer.exceptionPrint(ExceptionMessage.INVALID_ELEMENT_VALUE.getMessage());
                continue;
            }

            System.out.println("해당 프로그램을 더 사용하시겠습니까? (Y/n)");
            start = br.readLine();
        }

        System.out.println("===================");
        System.out.println("프로그램이 종료됩니다.");
        System.out.println("===================");
    }
}