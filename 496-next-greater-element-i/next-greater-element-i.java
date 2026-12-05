class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        Arrays.fill(result, -1);

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums1.length; i++){
            map.put(nums1[i], i);
        }
        Stack<Integer> stack = new Stack<>();

        for(int num : nums2){
            while(!stack.isEmpty() && num > stack.peek()){
                int smallerNum = stack.pop();
                
                if(map.containsKey(smallerNum)){
                    result[map.get(smallerNum)] = num;
                }
            }

            stack.push(num);
        }

        return result;

    }
}