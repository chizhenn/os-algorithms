import java.util.*;

/** File allocation strategies on a 100-block disk: sequential (contiguous) and indexed. */
public class FileAllocation {
    static final int TOTAL_BLOCKS = 100;
    static boolean[] disk = new boolean[TOTAL_BLOCKS];

    record FileEntry(String name, int startOrIndexBlock, List<Integer> dataBlocks) {}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Sequential Allocation\n2. Indexed Allocation");
        System.out.print("Enter choice (1 or 2): ");
        int choice = sc.nextInt();
        if (choice == 1) simulateSequential(sc);
        else if (choice == 2) simulateIndexed(sc);
        else System.out.println("Invalid choice.");
    }

    static void simulateSequential(Scanner sc) {
        Arrays.fill(disk, false);
        List<FileEntry> table = new ArrayList<>();
        System.out.print("Enter number of files: ");
        int numFiles = sc.nextInt();
        for (int i = 0; i < numFiles; i++) {
            System.out.print("Enter file name: ");
            String name = sc.next();
            System.out.print("Enter number of blocks needed: ");
            int length = sc.nextInt();
            int start = findSequentialSpace(length);
            if (start == -1) {
                System.out.println("No contiguous space for " + name + ". Allocation failed.");
                continue;
            }
            List<Integer> blocks = new ArrayList<>();
            for (int j = 0; j < length; j++) {
                disk[start + j] = true;
                blocks.add(start + j);
            }
            table.add(new FileEntry(name, start, blocks));
        }
        printTable(table, "Start Block", "Blocks Allocated");
    }

    static void simulateIndexed(Scanner sc) {
        Arrays.fill(disk, false);
        List<FileEntry> table = new ArrayList<>();
        System.out.print("Enter number of files: ");
        int numFiles = sc.nextInt();
        for (int i = 0; i < numFiles; i++) {
            System.out.print("Enter file name: ");
            String name = sc.next();
            System.out.print("Enter number of blocks needed: ");
            int length = sc.nextInt();

            int indexBlock = findFreeBlock();
            if (indexBlock == -1) {
                System.out.println("No free block for index block. Allocation failed.");
                continue;
            }
            disk[indexBlock] = true;
            List<Integer> blocks = new ArrayList<>();
            for (int j = 0; j < length; j++) {
                int b = findFreeBlock();
                if (b == -1) { // roll back
                    System.out.println("Not enough space for " + name + ". Allocation failed.");
                    disk[indexBlock] = false;
                    for (int x : blocks) disk[x] = false;
                    blocks.clear();
                    break;
                }
                disk[b] = true;
                blocks.add(b);
            }
            if (!blocks.isEmpty()) table.add(new FileEntry(name, indexBlock, blocks));
        }
        printTable(table, "Index Block", "Data Blocks");
    }

    static void printTable(List<FileEntry> table, String col2, String col3) {
        System.out.printf("%n%-10s %-15s %s%n", "File", col2, col3);
        System.out.println("-".repeat(60));
        for (FileEntry f : table)
            System.out.printf("%-10s %-15d %s%n", f.name(), f.startOrIndexBlock(), f.dataBlocks());
    }

    static int findFreeBlock() {
        for (int i = 0; i < TOTAL_BLOCKS; i++) if (!disk[i]) return i;
        return -1;
    }

    static int findSequentialSpace(int length) {
        outer:
        for (int i = 0; i <= TOTAL_BLOCKS - length; i++) {
            for (int j = 0; j < length; j++) if (disk[i + j]) continue outer;
            return i;
        }
        return -1;
    }
}
