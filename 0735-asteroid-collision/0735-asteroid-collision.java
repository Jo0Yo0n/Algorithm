class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int asteroid : asteroids) {
            while (!stack.isEmpty() && asteroid < 0 && stack.peekLast() > 0) {
                int top = stack.peekLast();

                if (top > -asteroid) {
                    asteroid = 0;
                    break;
                }
                if (top < -asteroid) {
                    stack.pollLast();
                } else {
                    asteroid = 0;
                    stack.pollLast();
                    break;
                }
            }

            if (asteroid != 0) {
                stack.addLast(asteroid);
            }
        }

        int[] answer = new int[stack.size()];
        int i = 0;
        for (int s : stack) {
            answer[i++] = s;
        }

        return answer;
    }
}