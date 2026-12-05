import java.util.Scanner;

/** First-Come, First-Served CPU scheduling (non-preemptive), handles CPU idle time. */
public class FCFSScheduling {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number of processes: ");
        int n = in.nextInt();

        String[] id = new String[n];
        int[] burst = new int[n], arrival = new int[n], start = new int[n], end = new int[n];
        int[] turnaround = new int[n], waiting = new int[n];
        int clock = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nProcess " + (i + 1));
            System.out.print("Process ID: ");
            id[i] = in.next();
            System.out.print("Burst time: ");
            burst[i] = in.nextInt();
            do {
                System.out.print("Arrival time: ");
                arrival[i] = in.nextInt();
                if (i > 0 && arrival[i] < arrival[i - 1])
                    System.out.println("Arrival time must be >= the previous process's arrival time.");
            } while (i > 0 && arrival[i] < arrival[i - 1]);

            start[i] = Math.max(arrival[i], clock); // CPU idles if the process has not arrived
            end[i] = start[i] + burst[i];
            clock = end[i];
            turnaround[i] = end[i] - arrival[i];
            waiting[i] = turnaround[i] - burst[i];
        }

        System.out.printf("%n%-12s%-12s%-14s%-12s%-10s%-12s%-10s%n",
                "Process ID", "Burst", "Arrival", "Start", "End", "Turnaround", "Waiting");
        double totalTat = 0, totalWait = 0;
        for (int i = 0; i < n; i++) {
            System.out.printf("%-12s%-12d%-14d%-12d%-10d%-12d%-10d%n",
                    id[i], burst[i], arrival[i], start[i], end[i], turnaround[i], waiting[i]);
            totalTat += turnaround[i];
            totalWait += waiting[i];
        }
        System.out.printf("Average turnaround time: %.2f%n", totalTat / n);
        System.out.printf("Average waiting time: %.2f%n", totalWait / n);
    }
}
