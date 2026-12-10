class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        Arrays.sort(arr1);

        int[] ans = new int[arr1.length];
        boolean[] visited = new boolean[arr1.length];

        int k = 0;

       
        for (int i = 0; i < arr2.length; i++) {

           
            for (int j = 0; j < arr1.length; j++) {

                if (arr2[i] == arr1[j] && visited[j] == false) {

                    ans[k] = arr1[j];
                    visited[j] = true;
                    k++;
                }
            }
        }

        for (int j = 0; j < arr1.length; j++) {

            if (visited[j] == false) {
                ans[k] = arr1[j];
                k++;
            }
        }

        return ans;
    }
}