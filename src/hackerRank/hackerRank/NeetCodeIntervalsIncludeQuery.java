package hackerRank;
import java.util.*;

/**
 *
 * You are given a 2D integer array intervals, where intervals[i] = [left_i, right_i] represents the ith
 * interval starting at left_i and ending at right_i (inclusive).
 * You are also given an integer array of query points queries. The result of queries[j] is the length of
 * the shortest interval i such that left_i <= queries[j] <= right_i. If no such interval exists, the result of this query is -1.
 * Return an array output where output[j] is the result of queries[j].
 * Problem: For each query point, find the size of the smallest interval that contains it.
 * Algorithm Overview:
 * 1. Sort intervals by start time and queries in ascending order
 * 2. Use a min-heap to track valid intervals by size
 * 3. For each query, add intervals that have started and remove intervals that have ended
 * 4. Return the smallest interval size (top of min-heap) or -1 if none exist
 *
 * Time Complexity: O(n log n + m log m + (n+m) log n) where n = intervals, m = queries
 * Space Complexity: O(n) for the priority queue
 */
public class NeetCodeIntervalsIncludeQuery {
    public static void main(String[] args) {
        // Test data: each interval is represented as [start, end] inclusive
        // Example: {1, 3} means interval covers points 1, 2, and 3
        int[][] intervals = {{1, 3}, {2, 3}, {3, 7}, {6, 6}};

        // Query points to check - for each point, find the smallest interval containing it
        int[] queries = {2, 3, 1, 7, 6, 8};

        // Map to store the original index of each query for output ordering
        HashMap<Integer, Integer> tempResult = new HashMap<>();

        // Store the result: size of smallest interval for each query (in original query order after sorting)
        ArrayList<Integer> result = new ArrayList<>();

        // Pointer to track our current position in the sorted intervals array
        // Ensures we only process each interval once as we scan through queries
        int index = 0;

        // Sort intervals by start time (ascending order)
        // This allows us to efficiently add intervals as we move through query points
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Sort queries in ascending order
        // This enables single-pass processing where we only move forward through intervals
        Arrays.sort(queries);

        // Min-heap (priority queue) to maintain valid intervals sorted by size
        // Each element is an array: [interval_size, end_time]
        // - interval_size: used for heap ordering (smallest on top)
        // - end_time: used to check if interval still contains the current query point
        PriorityQueue<Integer[]> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // Min-heap by size

        // Process each query point in sorted order
        for (int i : queries) {
            // Phase 1: Add all intervals that have started by the current query point
            // An interval [start, end] "has started" if start <= query point
            while (index < intervals.length && intervals[index][0] <= i) {
                    // Calculate interval size: end - start + 1 (inclusive range)
                    // Store as [size, end_time] where end_time is used for validity checking later
                    pq.add(new Integer[]{intervals[index][1] - intervals[index][0] + 1, intervals[index][1]});
                    index++; // Move to next interval (never revisit due to sorted order)
                }

            // Phase 2: Remove intervals that have ended before the current query point
            // An interval [start, end] doesn't contain query point i if end < i
            while (!pq.isEmpty() && pq.peek()[1] < i) {
                    pq.poll(); // Remove invalid interval from consideration
                }

            // Phase 3: Answer the query
            // If heap is empty: no interval contains this query point, return -1
            // Otherwise: return the size of the smallest valid interval (top of min-heap)
            tempResult.put(i, pq.isEmpty() ? -1 : pq.peek()[0]);
            //result.add(pq.isEmpty() ? -1 : pq.peek()[0]);
            }

        for (int i : queries) {
            result.add(tempResult.get(i));
        }

        // Output results: size of smallest interval for each query (in sorted query order)
        // For queries {1, 2, 3, 6, 7, 8}, output shows the smallest interval size for each
        System.out.println(result);
        }
}