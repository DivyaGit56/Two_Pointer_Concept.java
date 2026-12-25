class Solution {
    public static ArrayList<ArrayList<Integer>> triplets(int[] arr) {
        int n = arr.length;

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        Arrays.sort(arr);

        for(int i = 0; i < n-2; i++) {

            if(i > 0 && arr[i] == arr[i-1]) continue;

            int l = i+1;
            int r = n-1;

            while(l < r) {

                int sum = arr[i] + arr[l] + arr[r];

                if(sum == 0) {

                    ans.add(new ArrayList<>(
                        Arrays.asList(arr[i], arr[l], arr[r])
                    ));

                    l++;
                    r--;

                    while(l < r && arr[l] == arr[l-1]) {
                        l++;
                    }

                    while(l < r && arr[r] == arr[r+1]) {
                        r--;
                    }
                }
                else if(sum < 0) {
                    l++;
                }
                else {
                    r--;
                }
            }
        }

        return ans;
    }
}
