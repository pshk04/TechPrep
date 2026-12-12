package Intervals;

import java.util.Arrays;
import java.util.TreeMap;

public class CarRentalOptimization {

    public static int maxRentalRequests(int k, int[][] requests) {

        if (k <= 0 || requests == null || requests.length == 0) {
            return 0;
        }
        if (k >= requests.length) {
            return requests.length;
        }

        Arrays.sort(requests, (a, b) -> {
            int endTimeComparator = Integer.compare(a[1], b[1]);
            if (endTimeComparator != 0) {
                return endTimeComparator;
            }
            return Integer.compare(a[0], b[0]);
        });

        TreeMap<Integer, Integer> activeEndTimesMap = new TreeMap<>();
        int currentlyActiveCars = 0, acceptedRequests = 0;

        for(int i = 0 ; i < requests.length; i++){
            int pickUpTime = requests[i][0];
            int endTime = requests[i][1];

            Integer latestEndTime = activeEndTimesMap.floorKey(pickUpTime);

            if(latestEndTime != null){
                replaceRequest(activeEndTimesMap, latestEndTime);
                addRequest(activeEndTimesMap, endTime);
                acceptedRequests++;
            } else if (currentlyActiveCars < k) {
                currentlyActiveCars++;
                addRequest(activeEndTimesMap, endTime);
                acceptedRequests++;
            }
        }

        return acceptedRequests;
    }

    public static void replaceRequest(TreeMap<Integer, Integer> activeReqsMap, int key){
        Integer totalCarsActive = activeReqsMap.get(key);
        if(totalCarsActive == 1){
            activeReqsMap.remove(key);
        }else{
            activeReqsMap.put(key, totalCarsActive - 1);
        }
    }

    public static void addRequest(TreeMap<Integer, Integer> activeReqsMap, int key){
        Integer totalCarsActive = activeReqsMap.get(key);
        if(totalCarsActive == null){
            activeReqsMap.put(key, 1);
        }else{
            activeReqsMap.put(key, totalCarsActive + 1);
        }
    }


    public static void main(String[] args) {
        int[][][] rentalCarRequests = {
                {
                        {1,5},
                        {2,3},
                        {5,7},
                        {4,8}
                },// 4
                {
                        {1,4},
                        {2,3},
                        {3,5},
                        {4,6}
                },// 2
                {
                        {1,10},
                        {2,4},
                        {5,8},
                        {3,9},
                        {8,12},
                        {9,13}
                }// 5
        };

        int[] availableCars = {2,1,2};

        for(int i = 0 ; i < rentalCarRequests.length; i++){
            System.out.println(maxRentalRequests(availableCars[i], rentalCarRequests[i]));
        }
    }
}
