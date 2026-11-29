class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        var minK = 1;
        var maxK = Arrays.stream(piles).max().getAsInt();
        var k = maxK;

        while (minK <= maxK) {
            var mid = (minK + maxK) / 2;
            var currenTotalHours = 0.0;
            for (var pile : piles) {
                var pileHours = Math.ceil((double) pile / mid);
                currenTotalHours = currenTotalHours + pileHours;
            }
            if (currenTotalHours <= h) {
                k = mid;
                maxK = mid - 1;
            } else {
                minK = mid + 1;
            }
        }
        return k;
    }
}
