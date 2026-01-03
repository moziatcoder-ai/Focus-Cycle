package pomodoroaa;
import java.awt.Toolkit;
import java.util.Scanner;

public class Pomodoro {

    static void beep() {
        Toolkit.getDefaultToolkit().beep();
    }

    static void timer(int minutes, String label) throws Exception {
        int seconds = minutes * 60;

        while (seconds > 0) {
            int m = seconds / 60;
            int s = seconds % 60;
            System.out.printf("\r%s | %02d:%02d", label, m, s);
            Thread.sleep(1000);
            seconds--;
        }
        beep();
        System.out.println();
    }

    static void runSet(
        int setNumber,
        int workMinutes,
        int breakMinutes,
        int longBreakMinutes,
        int longBreakInterval,
        boolean useLongBreak
    ) throws Exception {

        System.out.println("=== Set " + setNumber + " ===");
        timer(workMinutes, "Set " + setNumber + " | Work");

        if (useLongBreak && setNumber % longBreakInterval == 0) {
            timer(longBreakMinutes, "Set " + setNumber + " | Long Break");
        } else {
            timer(breakMinutes, "Set " + setNumber + " | Break");
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Work minutes: ");
        int workMinutes = sc.nextInt();

        System.out.print("Break minutes: ");
        int breakMinutes = sc.nextInt();

        System.out.print("Use long break? (true/false): ");
        boolean useLongBreak = sc.nextBoolean();

        int longBreakMinutes = 0;
        int longBreakInterval = 0;

        if (useLongBreak) {
            System.out.print("Long break minutes: ");
            longBreakMinutes = sc.nextInt();

            System.out.print("Long break interval (sets): ");
            longBreakInterval = sc.nextInt();
        }

        int set = 1;
        while (true) {
            runSet(set, workMinutes, breakMinutes, longBreakMinutes, longBreakInterval, useLongBreak);
            set++;
        }
    }
}
