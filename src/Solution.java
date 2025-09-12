import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Solution {

    // Показать все процессы
    public void showAllProcesses() {
        try {
            System.out.println("\nСписок всех процессов:");
            Process process = Runtime.getRuntime().exec("tasklist");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), "CP866"));

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Найти и завершить процесс
    public void findAndKillProcess(Scanner scanner) {
        System.out.print("Введите имя процесса с .exe: ");
        String processName = scanner.nextLine().trim();

        if (processName.isEmpty()) {
            System.out.println("Имя процесса не может быть пустым");
            return;
        }

        // Показываем процессы с таким именем
        try {
            System.out.println("\nПоиск процессов '" + processName + "':");
            Process searchProcess = Runtime.getRuntime().exec("tasklist /fi \"imagename eq " + processName + "\"");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(searchProcess.getInputStream(), "CP866"));

            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                if (line.contains(processName)) {
                    found = true;
                }
            }

            if (!found) {
                System.out.println("Процессы с именем '" + processName + "' не найдены.");
                return;
            }

        } catch (Exception e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
            return;
        }

        // Запрос на завершение
        System.out.print("\nЗавершить все процессы '" + processName + "'? (да/нет): ");
        String answer = scanner.nextLine().trim();

        if (answer.equalsIgnoreCase("да")) {
            try {
                Process killProcess = Runtime.getRuntime().exec("taskkill /f /im " + processName);
                int result = killProcess.waitFor();

                if (result == 0) {
                    System.out.println("Процессы '" + processName + "' успешно завершены!");
                } else {
                    System.out.println("Не удалось завершить процессы");
                }

            } catch (Exception e) {
                System.out.println("Ошибка завершения: " + e.getMessage());
            }
        } else {
            System.out.println("Отменено.");
        }
    }

    // Запустить новый процесс
    public void startNewProcess(Scanner scanner) {
        System.out.print("Введите команду для запуска: ");
        String command = scanner.nextLine().trim();

        if (command.isEmpty()) {
            System.out.println("Пустая команда");
            return;
        }

        try {
            //запускаем процесс без получения PID
            Runtime.getRuntime().exec(command);
            System.out.println("Процесс '" + command + "' запущен");

        } catch (Exception e) {
            System.out.println("Ошибка запуска: " + e.getMessage());
        }
    }
}
//pid заносят в список и отдельно выводят на экран
