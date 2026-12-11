class Solution {
    public String decodeString(String s) {
        Deque<Integer> intStack = new ArrayDeque<>();
        Deque<String> strStack = new ArrayDeque<>();
        StringBuilder intTemp = new StringBuilder();
        StringBuilder strTemp = new StringBuilder();
        StringBuilder answer = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                intTemp.append(c);
            } else if (c == '[') {
                intStack.addLast(Integer.parseInt(intTemp.toString()));
                intTemp.setLength(0);

                strStack.addLast(strTemp.toString());
                strTemp.setLength(0);                
            } else if (c == ']') {
                String after = strTemp.toString().repeat(intStack.pollLast());

                String before = "";
                if (!strStack.isEmpty()) {
                    before = strStack.pollLast();
                }

                strTemp.setLength(0);

                if (!intStack.isEmpty()) {
                    strTemp.append(before);
                    strTemp.append(after);
                } else {
                    answer.append(before);
                    answer.append(after);
                }
            } else {
                strTemp.append(c);
            }
        }

        return answer.toString() + strTemp.toString();
    }
}

// ] 로 닫혔을 때 곱한다.
// intStack, strStack 모두 없으면 바로 추가한다.
// k가 한 자리 수가 아니라면?
// 처리가 다 끝난 문자열을 어떻게 해야할까