class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Character> deque = new ArrayDeque<>();
        int dire = 0, radiant = 0;
        int d = 0, r = 0;

        for(int i = 0; i < senate.length(); i++) {
            deque.addLast(senate.charAt(i));
            if (senate.charAt(i) == 'D') {
                dire += 1;
            } else {
                radiant += 1;
            }
        }

        while(deque.size() > 1 && dire > 0 && radiant > 0) {
            char cur = deque.peekFirst();
            
            if (cur == 'D') {
                if (d > 0) {
                    deque.pollFirst();
                    d -= 1;
                    dire -= 1;
                } else {
                    r += 1;
                    deque.addLast(deque.pollFirst());
                }
            } else {
                if (r > 0) {
                    deque.pollFirst();
                    r -= 1;
                    radiant -= 1;
                } else {
                    d += 1;
                    deque.addLast(deque.pollFirst());
                }
            }
        }

        return dire > 0 ? "Dire" : "Radiant";
    }
}

// 투표 가능한 정당이 하나만 남았을 때 승리 선언할 수 있지만,
// Queue 안의 내용을 모두 알려면 O(n)이 필요하니까 그냥 1명만 남을 때까지 삭제하고
// 남은 한 명의 정당을 출력 -> 팀킬이 가능해짐
// 처음 deque에 넣을 때 정당 별 인원 수 카운트

// DDRRR
// DRRD
// RDD
// DR
// D