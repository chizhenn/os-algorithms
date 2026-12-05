import java.util.Scanner;

/** Shortest Job First CPU scheduling (non-preemptive, all processes arrive at time 0). */
public class SJFScheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int n = sc.nextInt();

        int[] process = new int[n], burst = new int[n], waiting = new int[n], turnaround = new int[n];
        for (int i = 0; i < n; i++) {
            process[i] = i;
            System.out.print("Enter burst time for P" + i + ": ");
            burst[i] = sc.nextInt();
        }

        // Sort by burst time (shortest job first)
        for (int i = 0; i < n; i++) {
            for (int k = i + 1; k < n; k++) {
                if (burst[i] > burst[k]) {
                    int t = burst[i]; burst[i] = burst[k]; burst[k] = t;
                    t = process[i]; process[i] = process[k]; process[k] = t;
                }
            }
        }

        double waitingSum = 0, turnaroundSum = 0;
        for (int i = 0; i < n; i++) {
            waiting[i] = (i == 0) ? 0 : waiting[i - 1] + burst[i - 1];
            turnaround[i] = waiting[i] + burst[i];
            waitingSum += waiting[i];
            turnaroundSum += turnaround[i];
        }

        System.out.printf("%n%-10s%-14s%-14s%-16s%n", "Process", "Burst Time", "Waiting Time", "Turnaround Time");
        for (int i = 0; i < n; i++)
            System.out.printf("P%-9d%-14d%-14d%-16d%n", process[i], burst[i], waiting[i], turnaround[i]);
        System.out.printf("Average waiting time: %.2f%n", waitingSum / n);
        System.out.printf("Average turnaround time: %.2f%n", turnaroundSum / n);
    }
}
