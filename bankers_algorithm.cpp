// Banker's algorithm (deadlock avoidance): checks for a safe state and prints the safe sequence.
#include <iostream>
using namespace std;

const int MAX_P = 10;
const int MAX_R = 10;

int main() {
    int n, m;
    int alloc[MAX_P][MAX_R], maxm[MAX_P][MAX_R], need[MAX_P][MAX_R], avail[MAX_R];

    cout << "Enter number of processes: ";
    cin >> n;
    cout << "Enter number of resource types: ";
    cin >> m;

    cout << "Enter allocation matrix:\n";
    for (int i = 0; i < n; i++) {
        cout << "P" << i << ": ";
        for (int j = 0; j < m; j++) cin >> alloc[i][j];
    }
    cout << "Enter maximum matrix:\n";
    for (int i = 0; i < n; i++) {
        cout << "P" << i << ": ";
        for (int j = 0; j < m; j++) cin >> maxm[i][j];
    }
    cout << "Enter available resources: ";
    for (int j = 0; j < m; j++) cin >> avail[j];

    for (int i = 0; i < n; i++)
        for (int j = 0; j < m; j++) need[i][j] = maxm[i][j] - alloc[i][j];

    // Safety algorithm
    bool finish[MAX_P] = {false};
    int safeSeq[MAX_P], work[MAX_R], count = 0;
    for (int j = 0; j < m; j++) work[j] = avail[j];

    while (count < n) {
        bool found = false;
        for (int i = 0; i < n; i++) {
            if (finish[i]) continue;
            bool canRun = true;
            for (int j = 0; j < m; j++)
                if (need[i][j] > work[j]) { canRun = false; break; }
            if (canRun) {
                for (int j = 0; j < m; j++) work[j] += alloc[i][j];
                safeSeq[count++] = i;
                finish[i] = true;
                found = true;
            }
        }
        if (!found) {
            cout << "System is not in a safe state (deadlock possible).\n";
            return 1;
        }
    }

    cout << "System is in a safe state.\nSafe sequence: ";
    for (int i = 0; i < n; i++) cout << "P" << safeSeq[i] << (i < n - 1 ? " -> " : "\n");
    return 0;
}
