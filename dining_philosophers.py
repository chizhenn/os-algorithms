"""Dining philosophers with threads and locks.

Deadlock is prevented by resource ordering: every philosopher picks up the
lower-numbered chopstick first, so a circular wait cannot form.
"""
import random
import threading
import time

NUM_PHILOSOPHERS = 5
MEALS = 3  # set to None to run forever

chopsticks = [threading.Lock() for _ in range(NUM_PHILOSOPHERS)]


class Philosopher(threading.Thread):
    def __init__(self, pid):
        super().__init__()
        self.pid = pid

    def run(self):
        left, right = self.pid, (self.pid + 1) % NUM_PHILOSOPHERS
        first, second = chopsticks[min(left, right)], chopsticks[max(left, right)]
        meals = 0
        while MEALS is None or meals < MEALS:
            print(f"Philosopher {self.pid} is thinking.")
            time.sleep(random.uniform(1, 3))
            with first, second:
                print(f"Philosopher {self.pid} is eating.")
                time.sleep(random.uniform(1, 3))
                print(f"Philosopher {self.pid} has finished eating.")
            meals += 1


if __name__ == "__main__":
    philosophers = [Philosopher(i) for i in range(NUM_PHILOSOPHERS)]
    for p in philosophers:
        p.start()
    for p in philosophers:
        p.join()
