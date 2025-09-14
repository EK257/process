import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        String[] processes = new String[3];
        Process[] runningProcesses = new Process[processes.length];
        String[] pids = new String[processes.length];
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Введите имена трех исполняемых файлов: ");
        for(int i = 0; i < 3; i++) {
            processes[i] = reader.readLine();
            try {
                ProcessBuilder pb = new ProcessBuilder(processes[i]);

                runningProcesses[i] = pb.start();

                long pid = runningProcesses[i].pid();
                System.out.println("Процесс запущен с PID: " + pid);
                pids[i] = String.valueOf(pid);


            } catch (IOException e) {
                System.out.println("Ошибка запуска процесса: " + e.getMessage());
                pids[i] = null;
            }
        }
        System.out.println("Процессы: ");
        for(int i = 0; i < 3; i++){
            System.out.println(i+1+". " + processes[i] + ", "+ pids[i]);
        }
        boolean finish = false;
        while(!finish) {
            System.out.print("Хотите завершить какой-либо процесс? (Да/Нет): ");
            String answer = reader.readLine().trim().toLowerCase();

            if ("нет".equals(answer)) {
                System.out.println("Продолжаю работу...");
            } else if ("да".equals(answer)) {
                System.out.print("Какой процесс завершить (1-" + processes.length + ") ? : ");
                int indexToKill = Integer.parseInt(reader.readLine()) - 1;

                if(indexToKill >= 0 && indexToKill < processes.length) {
                    killProcess(runningProcesses[indexToKill], processes[indexToKill]);
                    runningProcesses[indexToKill] = null;
                } else {
                    System.out.println("Некорректный индекс процесса.");
                }
            } else {
                System.out.println("Неправильный ввод. Повторите попытку.");
            }
            finish = check(runningProcesses);
        }
        System.out.println("Все процессы завершены.");
    }

    private static void killProcess(Process process, String processName) {
        try {
            Process terminateProc = Runtime.getRuntime().exec("taskkill /F /IM " + processName);
            terminateProc.waitFor();
            System.out.println("Процесс '" + processName + "' успешно завершен.");
        } catch (IOException | InterruptedException e) {
            System.err.println("Ошибка завершения процесса: " + e.getMessage());
        }
    }
    private static boolean check(Process[] processes) {
        for (Process p : processes) {
            if (p != null) return false;
        }
        return true;
    }
}