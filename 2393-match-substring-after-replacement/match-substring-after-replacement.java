class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] allowed = new boolean[128][128];

        // A character can always match itself
        for (int i = 0; i < 128; i++) {
            allowed[i][i] = true;
        }

        // Store allowed replacements
        for (char[] mapping : mappings) {
            char oldChar = mapping[0];
            char newChar = mapping[1];

            allowed[oldChar][newChar] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible substring
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                if (!allowed[subChar][sChar]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
