class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalSurplus = 0; // Tracks global feasibility across the whole circle
        int currentTank = 0;  // Tracks fuel from the current candidate 'start'
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalSurplus += net;
            currentTank += net;

            // If we run out of fuel trying to leave station i:
            if (currentTank < 0) {
                // None of the stations from 'start' through 'i' can work
                start = i + 1;
                currentTank = 0; // Reset tank for the new candidate start
            }
        }

        // If total gas >= total cost, 'start' is guaranteed to complete the circle
        return (totalSurplus >= 0) ? start : -1;
    }
}