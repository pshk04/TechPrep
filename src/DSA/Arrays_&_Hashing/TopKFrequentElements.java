import java.util.*;

public class TopKFrequentElements {

    public static void main(String[] args) {
        int[][] nums = {
                {1,2,3,3,4,4,4},
                {6}
        };

        int[] k = {2,1};

        for(int i = 0 ; i < nums.length; i++){
            System.out.println(Arrays.toString(topKFrequent(nums[i], k[i])));
        }
    }

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numsCountMap = new HashMap<>();
        PriorityQueue<int[]> numsMaxHeap = new PriorityQueue<>((a,b) -> Integer.compare(b[1],a[1]));
        int index = 0;
        int[] topKNumsArray = new int[k];

        for(int num : nums){
            if(numsCountMap.containsKey(num)){
                numsCountMap.put(num, numsCountMap.get(num) + 1);
            }else{
                numsCountMap.put(num, 1);
            }
        }

        for(Map.Entry<Integer, Integer> entry : numsCountMap.entrySet()){
            numsMaxHeap.offer(new int[]{entry.getKey(), entry.getValue()});
        }

        while(k > 0){
            topKNumsArray[index] = numsMaxHeap.poll()[0];
            k--;
            index++;
        }

        return topKNumsArray;
    }
}
