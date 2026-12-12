package Intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public static void main(String[] args) {
        int[][][] intervalsList = {
                {
                        {2,5}, {3,7}, {10,12}, {15,18}
                },
                {
                        {1,3}, {3,6}
                }
        };

        for(int i = 0 ; i < intervalsList.length; i++){
            for(int[] result : merge(intervalsList[i])){
                System.out.println(Arrays.toString(result));
            }
        }
    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        int[][] result;
        List<int[]> intervalsList = new ArrayList<>();
        intervalsList.add(intervals[0]);
        int[] previousInterval, currentInterval;

        System.out.println("Intervals: "+intervals.length);

        for(int i = 1; i < intervals.length; i++){
            previousInterval = intervalsList.get(intervalsList.size() - 1);
            currentInterval = intervals[i];

            if(currentInterval[0] >= previousInterval[0] && currentInterval[0] <= previousInterval[1]){
                previousInterval[0] = Math.min(currentInterval[0], previousInterval[0]);
                previousInterval[1] = Math.max(currentInterval[1], previousInterval[1]);
            }else{
                intervalsList.add(currentInterval);
            }
        }
        result = new int[intervalsList.size()][];

        for(int i = 0; i < intervalsList.size(); i++){
            result[i] = intervalsList.get(i);
        }

        return result;
    }
}
