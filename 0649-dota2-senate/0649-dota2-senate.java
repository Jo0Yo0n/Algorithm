class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Character> deque = new ArrayDeque<>();
        int dire = 0, radiant = 0;
        int banD = 0, banR = 0;

        for(int i = 0; i < senate.length(); i++) {
            deque.addLast(senate.charAt(i));
            if (senate.charAt(i) == 'D') {
                dire += 1;
            } else {
                radiant += 1;
            }
        }

        while(dire > 0 && radiant > 0) {
            char cur = deque.peekFirst();
            
            if (cur == 'D') {
                if (banD > 0) {
                    deque.pollFirst();
                    banD -= 1;
                    dire -= 1;
                } else {
                    banR += 1;
                    deque.addLast(deque.pollFirst());
                }
            } else {
                if (banR > 0) {
                    deque.pollFirst();
                    banR -= 1;
                    radiant -= 1;
                } else {
                    banD += 1;
                    deque.addLast(deque.pollFirst());
                }
            }
        }

        return dire > 0 ? "Dire" : "Radiant";
    }
}
