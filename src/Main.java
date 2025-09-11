//Написать программу, запускающую экземпляр процесса, получающую информацию о этом процессе, завершающую процесс,
// для 3х произвольных процессов( Блокнот, калькулятор и т.п.)
// на 5 имя процесса должно вводится с экрана, а завершение процесса по запросу с экрана "Завершить д/н"

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();

        System.out.println("=== Простой менеджер процессов ===");

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Показать все процессы");
            System.out.println("2 - Найти и завершить процесс");
            System.out.println("3 - Запустить новый процесс");
            System.out.println("4 - Выйти");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    solution.showAllProcesses();
                    break;
                case "2":
                    solution.findAndKillProcess(scanner);
                    break;
                case "3":
                    solution.startNewProcess(scanner);
                    break;
                case "4":
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }
}