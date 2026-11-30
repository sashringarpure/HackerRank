package hackerRank;
import java.util.*;
/*
Given an array of meeting time interval objects consisting of start and end times [[start_1,end_1],
[start_2,end_2],...] (start_i < end_i), find the minimum number of rooms required to schedule all
meetings without any conflicts.
Steps:
Sort 2D array based on start time of each meeting.
Iterate through the sorted array and check if the end time of the current meeting is greater than
the start time of the next meeting. If it is, increment the result counter.
 */
public class NeetCodeIntervalsMeetingRoomII {
        public static void main(String args[]) {
            int[][] intervals = {{0,40}, {0,20} , {5,10}, {15, 20}};
            //int[][] intervals = {{0,40}};
            int result=1;
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
            for (int i = 0; i < intervals.length-1; i++) {
                if (intervals[i][1] > intervals[i+1][0])
                    result++;
                System.out.println(Arrays.toString(intervals[i]));
            }
            System.out.println(result);
        }
}
