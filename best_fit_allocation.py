"""Best-fit contiguous memory allocation: each process takes the smallest free block that fits."""


def best_fit(block_sizes, process_sizes):
    allocated = [False] * len(block_sizes)
    result = []  # (block index or None, remaining size)
    for p in process_sizes:
        best, lowest = None, float("inf")
        for j, b in enumerate(block_sizes):
            if not allocated[j] and 0 <= b - p < lowest:
                best, lowest = j, b - p
        if best is not None:
            allocated[best] = True
            result.append((best, lowest))
        else:
            result.append((None, None))
    return result


if __name__ == "__main__":
    print("Best Fit Memory Allocation")
    n_block = int(input("Enter the number of blocks: "))
    n_process = int(input("Enter the number of processes: "))
    blocks = [int(input(f"Block {i + 1} size: ")) for i in range(n_block)]
    processes = [int(input(f"Process {i + 1} size: ")) for i in range(n_process)]

    print("\nProcess\tSize\tBlock\tBlock Size\tRemaining")
    for i, (size, (blk, rem)) in enumerate(zip(processes, best_fit(blocks, processes)), start=1):
        if blk is None:
            print(f"{i}\t{size}\tNot allocated")
        else:
            print(f"{i}\t{size}\t{blk + 1}\t{blocks[blk]}\t\t{rem}")
