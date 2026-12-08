class Solution {
    public int equalPairs(int[][] grid) {
        int answer = 0;
        Map<List<Integer>, Integer> map = new HashMap<>();

        for (int[] row : grid) {
            List<Integer> list = new ArrayList<>();
            for (int n : row) {
                list.add(n);
            }
            map.put(list, map.getOrDefault(list, 0) + 1);
        }

        for (int c = 0; c < grid.length; c++) {
            List<Integer> list = new ArrayList<>();

            for (int r = 0; r < grid.length; r++) {
                list.add(grid[r][c]);
            }

            int count = map.getOrDefault(list, 0);
            if (count > 0) {
                answer += count;
            }
        }

        return answer;
    }
}
