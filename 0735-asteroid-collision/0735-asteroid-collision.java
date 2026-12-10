class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int asteroid : asteroids) {
            while (stack.size() > 0) {
                int top = stack.peekLast();

                if (asteroid > 0 || (asteroid < 0 && top < 0)) {
                    break;
                }
                else {
                    int absTop = Math.abs(top);
                    int absAsteroid = Math.abs(asteroid);

                    if (absTop > absAsteroid) {
                        asteroid = 0;
                        break;
                    } else if (absTop < absAsteroid) {
                        stack.pollLast();
                        
                    } else {
                        asteroid = 0;
                        stack.pollLast();
                        break;
                    }
                }
            }

            if (asteroid != 0) {
                stack.addLast(asteroid);
            }
        }

        return stack.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}