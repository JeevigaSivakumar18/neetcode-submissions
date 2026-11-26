class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length <= 1){
            return nums.length;
        }else{
        Arrays.sort(nums);
      Set<Integer> set = new LinkedHashSet<>();
      for(int i=0;i<nums.length;i++){
        set.add(nums[i]);
      }
      Integer[] arr = set.toArray(new Integer[0]);
      int n = arr.length;
      int c = 1;
      int max = Integer.MIN_VALUE;
      for(int i=0;i<n;i++){
        if(i <n-1 && (arr[i]+1) == arr[i+1]){
            c++;
        }
        else{
            if(max < c){
                max = c;
            }
            c = 1;
        }
      }
      return max;
        }
    }
}
