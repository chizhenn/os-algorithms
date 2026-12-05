import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

/** FIFO page replacement: replaces the page that has been in memory the longest. */
public class FIFOPageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of page frames: ");
        int frames = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the sequence of pages (space-separated): ");
        String[] pages = sc.nextLine().trim().split("\\s+");
        sc.close();

        String[] frame = new String[frames];
        Queue<String> queue = new ArrayDeque<>();
        int faults = 0;

        System.out.print("\n| Time | Page |");
        for (int f = 1; f <= frames; f++) System.out.printf(" Frame %d |", f);
        System.out.println();

        for (int t = 0; t < pages.length; t++) {
            String page = pages[t];
            boolean fault = !queue.contains(page);
            if (fault) {
                faults++;
                if (queue.size() < frames) {
                    for (int i = 0; i < frames; i++)
                        if (frame[i] == null) { frame[i] = page; break; }
                } else {
                    String victim = queue.poll(); // oldest page
                    for (int i = 0; i < frames; i++)
                        if (frame[i].equals(victim)) { frame[i] = page; break; }
                }
                queue.offer(page);
            }

            System.out.printf("| %4d | %4s |", t + 1, page);
            for (String f : frame) System.out.printf(" %7s |", f == null ? "-" : f);
            System.out.println(fault ? " * Page Fault" : "");
        }

        System.out.printf("%nPage faults: %d%n", faults);
        System.out.printf("Fault rate: %.2f%%%n", 100.0 * faults / pages.length);
    }
}
