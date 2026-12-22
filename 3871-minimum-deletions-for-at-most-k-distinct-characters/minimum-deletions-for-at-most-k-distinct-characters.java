class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (k >= map.size()) {
            return 0;
        }

        int num = 0;
        ArrayList<Integer> arr = new ArrayList<>(map.values());
        Collections.sort(arr);

        int size = arr.size();

        for (int ele : arr) {
            if (size == k) {
                break;
            }
            num += ele;
            size--;
        }

        return num;
    }
}