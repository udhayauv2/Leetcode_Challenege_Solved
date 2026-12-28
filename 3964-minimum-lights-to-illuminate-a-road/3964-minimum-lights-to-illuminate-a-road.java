class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark all ranges illuminated by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Greedily place new bulbs (each covers 3 consecutive positions)
        int added = 0;
        int activeBulbs = 0;
        int coveredUntil = -1; // Furthest index covered by an added bulb

        for (int i = 0; i < n; i++) {
            activeBulbs += diff[i];

            // If position i is neither lit by an existing bulb nor an added bulb
            if (activeBulbs == 0 && i > coveredUntil) {
                added++;
                // Place new bulb at i + 1, covering [i, i + 1, i + 2]
                coveredUntil = i + 2;
            }
        }

        return added;
    }
}
