import java.util.Scanner;

/** First-fit contiguous memory allocation: each process takes the first free block that fits. */
public class FirstFitAllocation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of memory blocks: ");
        int nBlock = sc.nextInt();
        int[] blockSize = new int[nBlock];
        for (int i = 0; i < nBlock; i++) {
            System.out.print("Block " + (i + 1) + " size: ");
            blockSize[i] = sc.nextInt();
        }

        System.out.print("Enter number of processes: ");
        int nProcess = sc.nextInt();
        int[] processSize = new int[nProcess];
        for (int i = 0; i < nProcess; i++) {
            System.out.print("Process " + (i + 1) + " size: ");
            processSize[i] = sc.nextInt();
        }

        int[] blockAllocate = new int[nBlock];   // process number in block, -1 = free
        int[] remaining = new int[nBlock];
        java.util.Arrays.fill(blockAllocate, -1);

        for (int i = 0; i < nProcess; i++) {
            for (int j = 0; j < nBlock; j++) {
                if (blockAllocate[j] == -1 && blockSize[j] >= processSize[i]) {
                    blockAllocate[j] = i + 1;
                    remaining[j] = blockSize[j] - processSize[i];
                    break;
                }
            }
        }

        System.out.printf("%n%-10s%-12s%-14s%-14s%-12s%n", "Block", "Block Size", "Process", "Process Size", "Remaining");
        for (int i = 0; i < nBlock; i++) {
            if (blockAllocate[i] == -1)
                System.out.printf("%-10d%-12d%-14s%-14s%-12s%n", i + 1, blockSize[i], "Not allocated", "-", "-");
            else
                System.out.printf("%-10d%-12dP%-13d%-14d%-12d%n", i + 1, blockSize[i], blockAllocate[i],
                        processSize[blockAllocate[i] - 1], remaining[i]);
        }
        sc.close();
    }
}
