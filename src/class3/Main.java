package class3;

import class3.role.Alumni;
import class3.role.Lion;
import class3.role.Member;
import class3.role.Staff;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Member> members = new ArrayList<>();

        System.out.println("=== 아기사자 정보 입력 ===");
        members.add(createLion(scanner));

        System.out.println();
        System.out.println("=== 운영진 정보 입력 ===");
        members.add(createStaff(scanner));

        System.out.println();
        System.out.print("알럼나이 정보를 추가로 입력하시겠습니까? (y/n): ");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("y")) {
            System.out.println();
            System.out.println("=== 알럼나이 정보 입력 ===");
            members.add(createAlumni(scanner));
        }

        System.out.println();
        System.out.println("=== 역할별 정보 및 과제 제출 가능 여부 ===");
        for (Member member : members) {
            printResult(member);
        }
    }

    private static Lion createLion(Scanner scanner) {
        String name = read(scanner, "이름");
        String major = read(scanner, "전공");
        int generation = readInt(scanner, "기수");
        String part = read(scanner, "파트");
        String studentNumber = read(scanner, "학번");
        return new Lion(name, major, generation, part, studentNumber);
    }

    private static Staff createStaff(Scanner scanner) {
        String name = read(scanner, "이름");
        String major = read(scanner, "전공");
        int generation = readInt(scanner, "기수");
        String part = read(scanner, "파트");
        String position = read(scanner, "직책");
        return new Staff(name, major, generation, part, position);
    }

    private static Alumni createAlumni(Scanner scanner) {
        String name = read(scanner, "이름");
        String major = read(scanner, "전공");
        int generation = readInt(scanner, "기수");
        String part = read(scanner, "파트");
        String activity = read(scanner, "활동 상태");
        return new Alumni(name, major, generation, part, activity);
    }

    private static String read(Scanner scanner, String label) {
        System.out.print(label + ": ");
        return scanner.nextLine();
    }

    private static int readInt(Scanner scanner, String label) {
        while (true) {
            System.out.print(label + ": ");
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("숫자로 다시 입력해주세요.");
            }
        }
    }

    private static void printResult(Member member) {
        System.out.println(member.getInformation());
        System.out.println("과제 제출 가능 여부: " + formatSubmitResult(member.canSubmitAssignment()));
        System.out.println();
    }

    private static String formatSubmitResult(boolean canSubmit) {
        return canSubmit ? "가능" : "불가능";
    }
}
