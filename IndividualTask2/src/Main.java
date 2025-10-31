import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        do {
            System.out.println("Введите 1 для арифм. прогрессии, 2 для геом. прогрессии, 0 для завершения работы.");
            a = sc.nextInt();
            if (a != 1 && a != 2) break;
            System.out.println("Введите первый член прогрессии:");
            double first = sc.nextDouble();
            System.out.println("Введите шаг прогрессии:");
            double step = sc.nextDouble();
            System.out.println("Введите искомый номер члена прогрессии (j):");
            int j = sc.nextInt();
            if (a == 1) {
                Linear p = new Linear(first, step);
                System.out.println(p.toString());
                System.out.println("J-й член = " + p.getJthElem(j) + ", сумма J первых членов = " + p.JthSum(j));
            } else {
                Exponential s = new Exponential(first, step);
                System.out.println(s.toString());
                System.out.println("J-й член = " + s.getJthElem(j) + ", сумма J первых членов = " + s.JthSum(j));
            }

        }
        while (a == 1 || a == 2);
    }
}