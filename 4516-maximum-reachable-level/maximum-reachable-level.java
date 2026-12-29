class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        
        int totalMinutes = 0;

        while (x <= 100 && totalMinutes <= t) {
            
            boolean fastRateUsed = true;

            if (x < 70) {
                totalMinutes += fastRate;
            } else {
                totalMinutes += slowRate;
                fastRateUsed = false;
            }
            x++;

            if (x > 100 || totalMinutes > t) {
                if (fastRateUsed) {
                    totalMinutes -= fastRate;
                } else {
                    totalMinutes -= slowRate;
                }
                x--;
                break;
            }
        }

        return x;
    }
}