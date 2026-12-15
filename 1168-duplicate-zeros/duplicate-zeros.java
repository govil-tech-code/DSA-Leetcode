class Solution {
    public void duplicateZeros(int[] arr) {
        int n = arr.length;

        int[] temp = arr.clone();
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (j >= n) {
                break;
            }

            arr[j++] = temp[i];

            if (temp[i] == 0 && j < n) {
                arr[j++] = 0;
            }
        }
    }
}
