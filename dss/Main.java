package dss;

import dss.dao.*;
import dss.analytics.DecisionEngine;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        AlternativeDAO altDAO = new AlternativeDAO();
        CriterionDAO critDAO = new CriterionDAO();
        EvaluationDAO evalDAO = new EvaluationDAO();
        DecisionEngine engine = new DecisionEngine();

        while (true) {
            System.out.println("\n1. Додати альтернативу");
            System.out.println("2. Додати критерій");
            System.out.println("3. Додати оцінку");
            System.out.println("4. Показати матрицю");
            System.out.println("5. Редагувати альтернативу");
            System.out.println("6. Редагувати критерій");
            System.out.println("7. Редагувати оцінку");
            System.out.println("8. Розрахувати рішення та пояснити результат");
            System.out.println("0. Вийти");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Назва: ");
                    String name = sc.nextLine();
                    System.out.print("Опис: ");
                    String desc = sc.nextLine();
                    altDAO.add(name, desc);
                    System.out.println("Альтернатива додана ");
                    break;

                case 2:
                    System.out.print("Назва: ");
                    String cname = sc.nextLine();
                    System.out.print("Тип (maximize/minimize): ");
                    String type = sc.nextLine();
                    System.out.print("Опис: ");
                    String cdesc = sc.nextLine();
                    System.out.print("Вага: ");
                    double weight = sc.nextDouble();
                    sc.nextLine();
                    critDAO.add(cname, type, cdesc, weight);
                    System.out.println("Критерій додано ");
                    break;

                case 3:
                    System.out.print("ID альтернативи: ");
                    int a = sc.nextInt();
                    System.out.print("ID критерію: ");
                    int c = sc.nextInt();
                    System.out.print("Значення: ");
                    double v = sc.nextDouble();
                    evalDAO.add(a, c, v);
                    System.out.println("Оцінка додана ");
                    break;

                case 4:
                    evalDAO.showMatrix();
                    break;

                case 5:
                    System.out.print("ID альтернативи для редагування: ");
                    int eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Нова назва: ");
                    String ename = sc.nextLine();
                    System.out.print("Новий опис: ");
                    String edesc = sc.nextLine();
                    altDAO.edit(eid, ename, edesc);
                    System.out.println("Альтернатива відредагована ");
                    break;

                case 6:
                    System.out.print("ID критерію для редагування: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Нова назва: ");
                    String ncname = sc.nextLine();
                    System.out.print("Новий тип (maximize/minimize): ");
                    String ntype = sc.nextLine();
                    System.out.print("Новий опис: ");
                    String ncdesc = sc.nextLine();
                    System.out.print("Нова вага: ");
                    double newWeight = sc.nextDouble();
                    sc.nextLine();
                    critDAO.edit(cid, ncname, ntype, ncdesc, newWeight);
                    System.out.println("Критерій відредаговано ");
                    break;

                case 7:
                    System.out.print("ID альтернативи: ");
                    int ea = sc.nextInt();
                    System.out.print("ID критерію: ");
                    int ec = sc.nextInt();
                    System.out.print("Нове значення: ");
                    double ev = sc.nextDouble();
                    evalDAO.edit(ea, ec, ev);
                    System.out.println("Оцінка відредагована ");
                    break;

                case 8:
                    System.out.println("\n--- АНАЛІТИЧНИЙ БЛОК ---");
                    engine.calculate();
                    System.out.println("--- КІНЕЦЬ АНАЛІЗУ ---\n");
                    break;

                case 0:
                    System.out.println("Вихід із програми. До побачення!");
                    return;
            }
        }
    }
}