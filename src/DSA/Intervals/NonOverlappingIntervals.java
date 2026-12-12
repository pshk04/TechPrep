package Intervals;

import java.util.Arrays;

public class NonOverlappingIntervals {

    public static void main(String[] args) {
        int[][][] intervalsList = {
//                {
//                        {3, 4}, {2, 5}, {1, 6}, {4, 7} // 2
//                },
//                {
//                        {3, 5}, {5, 6} // 0
//                },
//                {
//                        {1,2},{2,3},{3,4},{1,3} // 1
//                },
//                {
//                        {1,2},{1,2},{1,2} // 2
//                },
//                {
//                        {1,5},{2,6},{3,7},{4,8},{5,9} // 3
//                },
                {
                        {5,6},{1,2},{2,3},{4,5} // 0
                }
        };

        for(int i = 0 ; i < intervalsList.length; i++){
            System.out.println(eraseOverlapIntervals(intervalsList[i]));
        }
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        int removalCount = 0, count = 0;
        int[] previousInterval, currentInterval;

        for(int i = 0 ; i < intervals.length - 1; i++){ // {1,2},{2,3},{3,4},{1,3} - 1 // {5,6},{1,2},{2,3},{4,5} - 0
            previousInterval = intervals[i];
            for(int j = i + 1; j < intervals.length; j++){
                currentInterval = intervals[j];

                if(currentInterval[0] == previousInterval[1] || currentInterval[1] == previousInterval[0]){
                    count++;
                    break;
                }
            }
            if(count == 0){
                removalCount++;
            }
            count = 0;
        }
        return removalCount;
    }
}
