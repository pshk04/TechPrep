package Intervals;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class MeetingRoomsII {

    public static int minMeetingRoomsOptimized(Interval[] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            if (a.start != b.start) {
                return Integer.compare(a.start, b.start);
            }
            return Integer.compare(a.end, b.end);
        });

        int currentRoomNumber = 1;
        Map<Integer, Interval> meetingsRoomMap = new TreeMap<>();
        Interval previousInterval, currentInterval;
        boolean roomNotFound = false;

        for(int i = 0; i < intervals.length; i++) {
            currentInterval = intervals[i];

            if(meetingsRoomMap.size() == 0){
                meetingsRoomMap.put(currentRoomNumber, currentInterval);
            }else{
                for(Map.Entry<Integer, Interval> entry : meetingsRoomMap.entrySet()){
                    previousInterval = entry.getValue();
                    currentRoomNumber = entry.getKey();

                    if (currentInterval.start >= previousInterval.end) {
                        meetingsRoomMap.put(currentRoomNumber, currentInterval);
                        roomNotFound = false;
                        break;
                    }else if(currentInterval.start < previousInterval.end){
                        roomNotFound = true;
                    }
                }
                if(roomNotFound){
                    currentRoomNumber = meetingsRoomMap.size() + 1;
                    meetingsRoomMap.put(currentRoomNumber, currentInterval);
                }
            }
        }

        return meetingsRoomMap.size();
    }

    public static int minMeetingRooms(Interval[] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        Interval previousInterval, currentInterval;
        int totalMeetingRooms = 1;

        for(int i = 1; i < intervals.length; i++){
            currentInterval = intervals[i];
            for(int j = 0; j < i; j++){
                previousInterval = intervals[j];
                if(currentInterval.start < previousInterval.end){
                    if(j == (i - 1)) {
                        totalMeetingRooms++;
                        break;
                    }else{
                        break;
                    }
                } else if(currentInterval.start >= previousInterval.end){
                    break;
                }
            }
        }

        return totalMeetingRooms;
    }

    public static void main(String[] args) {
        int[][][] meetings = {
                {
                        {1,40},{15,25},{35,45} // 2
                },
                {
                        {2,7},{8,12} // 1
                },
                {
                        {3, 15}, {7, 11}, {12, 18} // 2
                },
                {
                        {8,12} // 1
                },
                {
                        {0, 1},{0, 2},{2, 3},{1, 4},{4, 5} // 2
                },
                {
                        {1,2},{2,3},{3,4} // 1
                },
                {
                        {0,1000},{500,1500},{1200,2000} // 2
                },
                {
                        {10,20},{15,25},{20,30},{0,10} // 2
                },
                {
                        {1,100},{1,50},{50,100},{25,75},{60,110} // 4
                }
        };

        Interval[] intervals;
        Interval interval;

        for(int i = 0 ; i < meetings.length; i++) {
            intervals = new Interval[meetings[i].length];
            for(int j = 0; j < meetings[i].length; j++) {
                interval = new Interval(meetings[i][j][0], meetings[i][j][1]);
                intervals[j] = interval;
            }
            System.out.println(minMeetingRoomsOptimized(intervals));
        }
    }
}
