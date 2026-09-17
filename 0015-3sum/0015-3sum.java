class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        HashSet<List<Integer>> set = new HashSet<>();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            int start = i + 1;
            int end = arr.length - 1;

            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            while (start < end) {

                int sum = arr[i] + arr[start] + arr[end];
                if (sum == 0) {
                    List<Integer> list = new ArrayList<>();
                    list.add(arr[i]);
                    list.add(arr[start]);
                    list.add(arr[end]);
                    set.add(list);
                    start++;
                    end--;
                } else if (sum < 0) {
                    start++;
                } else {
                    end--;
                }
                
            }
        }

        List<List<Integer>> result = new ArrayList<>(set);
        return result;
    }
}