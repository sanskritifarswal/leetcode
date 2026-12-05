class Solution {
    public int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, (interval1, interval2)-> interval1[0] - interval2[0]);
        Queue<int[]> minHeap = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        for(int[] currentInterval : intervals){
            if(!minHeap.isEmpty() && currentInterval[0] >= minHeap.peek()[1]){
                minHeap.poll();
            }

            minHeap.add(currentInterval);
        }

        return minHeap.size();
    }
}