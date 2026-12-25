class Solution {
    public int minEatingSpeed(int[] piles, int h) {
       int minspeed=1;
       //find max pile size
       int maxspeed=0;
       for(int pile:piles)
       maxspeed=Math.max(maxspeed,pile);
       while(minspeed<maxspeed){
        int mid=minspeed + (maxspeed-minspeed)/2;
                    // hours needed at speed mid
            long hours = 0;   // long avoids overflow
            for (int pile : piles)
                hours += (pile + mid - 1) / mid;   // ceil(pile / mid)

            if (hours <= h)
                maxspeed = mid;       // fast enough, try slower
            else
                minspeed = mid + 1;   // too slow, go faster
        }
        return minspeed;

    
            
    }
}
