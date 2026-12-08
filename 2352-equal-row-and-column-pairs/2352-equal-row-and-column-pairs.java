class Solution {
    public int equalPairs(int[][] grid) {
        int answer = 0;
        int n = grid.length;
        Map<List<Integer>, Integer> map = new HashMap<>();

        for (int[] row : grid) {
            List<Integer> list = new ArrayList<>(n);
            for (int t : row) {
                list.add(t);
            }
            map.put(list, map.getOrDefault(list, 0) + 1);
        }

        for (int c = 0; c < n; c++) {
            List<Integer> list = new ArrayList<>(n);

            for (int r = 0; r < n; r++) {
                list.add(grid[r][c]);
            }

            answer += map.getOrDefault(list, 0);
        }

        return answer;
    }
}
