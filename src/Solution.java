import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution {
    private List<ProcessInfo> launchedProcesses = new ArrayList<>();

    // Показать все процессы
    public void showAllProcesses() {
        try {
            System.out.println("\nСписок всех процессов:");
            for (ProcessInfo info : launchedProcesses) {
                System.out.println("PID: " + info.pid + ", Имя: " + info.name);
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
                    new InputStreamReader(searchProcess.getInputStream()));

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
                    // Удаляем завершенные процессы из списка отслеживаемых
                    removeKilledProcesses(processName);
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
            Process process = Runtime.getRuntime().exec(command);
            long pid = process.pid();
            String processName = getProcessNameFromCommand(command);

            if (pid != -1) {
                ProcessInfo info = new ProcessInfo(pid, processName);
                launchedProcesses.add(info);
                System.out.println("Процесс '" + processName + "' запущен с PID: " + pid);
            } else {
                System.out.println("Процесс запущен, но не удалось получить PID");
            }

        } catch (Exception e) {
            System.out.println("Ошибка запуска: " + e.getMessage());
        }
    }

    // Удалить завершенные процессы из списка
    private void removeKilledProcesses(String processName) {
        launchedProcesses.removeIf(info -> info.name.equalsIgnoreCase(processName));
    }

    // Получить имя процесса из команды
    private String getProcessNameFromCommand(String command) {
        if (command.contains(".exe")) {
            return command;
        } else {
            return command + ".exe";
        }
    }

    // Класс для хранения информации о процессе
    private static class ProcessInfo {
        long pid;
        String name;

        ProcessInfo(long pid, String name) {
            this.pid = pid;
            this.name = name;
        }
    }
}