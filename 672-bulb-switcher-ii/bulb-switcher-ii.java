import java.util.*;

class Solution {

    public int flipLights(int n, int presses) {

        Set<Integer> states = new HashSet<>();

        int bulbs = Math.min(n, 6);

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses ||
                (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < bulbs; i++) {

                boolean on = true;

                // Button 1: All bulbs
                if ((mask & 1) != 0) {
                    on = !on;
                }

                // Button 2: Even positions
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) {
                    on = !on;
                }

                // Button 3: Odd positions
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) {
                    on = !on;
                }

                // Button 4: Positions 1, 4, 7, 10...
                if ((mask & 8) != 0 && i % 3 == 0) {
                    on = !on;
                }

                if (on) {
                    state |= (1 << i);
                }
            }

            states.add(state);
        }

        return states.size();
    }
}
