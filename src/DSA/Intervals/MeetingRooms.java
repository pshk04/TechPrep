package Intervals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MeetingRooms {

    public static boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, (a,b) -> Integer.compare(a.getStart(), b.getStart()));
        int index = 0;
        Interval previousMeetingInterval, nextMeetingInterval;

        for(int i = 1; i < intervals.size(); i++){
            previousMeetingInterval = intervals.get(index);
            nextMeetingInterval = intervals.get(i);

            if(nextMeetingInterval.getStart() < previousMeetingInterval.getEnd()){
                return false;
            }else{
                index++;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][][] meetings = {
                {
                        {1,40},{15,25},{35,45} // 2
                },
                {
                        {2,7},{8,12}
                },
        };
        List<Interval> intervalsList;


        for(int i = 0 ; i < meetings.length; i++) {
            intervalsList = new ArrayList<>();
            for(int j = 0; j < meetings[i].length; j++) {
                Interval interval = new Interval(meetings[i][j][0], meetings[i][j][1]);
                intervalsList.add(interval);
            }
            System.out.println(canAttendMeetings(intervalsList));
        }

    }
}
