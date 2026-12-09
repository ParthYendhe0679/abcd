class Solution {
    public int compress(char[] chars) {

        int n = chars.length;
        int count = 1;
        StringBuilder s = new StringBuilder();

        for (int i = 0; i < n; i++) {

            if (i < n - 1 && chars[i] == chars[i + 1]) {
                count++;
            }
            else {
                s.append(chars[i]);

                if (count > 1) {
                    s.append(count);
                }

                count = 1;
            }
        }

        for (int i = 0; i < s.length(); i++) {
            chars[i] = s.charAt(i);
        }

        return s.length();
    }
}