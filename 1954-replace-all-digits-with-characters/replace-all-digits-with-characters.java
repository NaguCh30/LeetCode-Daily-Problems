class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            char prev = arr[i - 1];
            char curr = (char) ( ((int) prev) + (arr[i] - '0') );
            arr[i] = curr;
        }
        System.out.println(arr);
        return new String(arr);
    }
}