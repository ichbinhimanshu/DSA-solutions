class Solution {
    public int prefixCount(String[] words, String pref) {
        int p = pref.length();
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() >= p) {
                String x = words[i].substring(0, p);
                if (x.equals(pref)) {
                    count++;
                }
            }

        }

        return count;
    }
}