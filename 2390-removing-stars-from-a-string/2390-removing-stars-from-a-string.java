class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        int length = 0;
        
        for (int i = 0; i < s.length(); i++) {
            if (length > 0 && s.charAt(i) == '*') {
                sb.deleteCharAt(length - 1);
                length -= 1;
            }
            else {
                sb.append(s.charAt(i));
                length += 1;
            }
        }

        return sb.toString();
    }
}