class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> nums1Set = new HashSet<>();
        Set<Integer> nums2Set = new HashSet<>();

        for (int num : nums1) {
            nums1Set.add(num);
        }
        for (int num : nums2) {
            nums2Set.add(num);
        }

        Iterator<Integer> it = nums1Set.iterator();
        while (it.hasNext()) {
            int num = it.next();
            if (nums2Set.contains(num)) {
                it.remove();
                nums2Set.remove(num);
            }
        }

        List<Integer> answer1 = new ArrayList<>();
        List<Integer> answer2 = new ArrayList<>();

        for (int num : nums1Set) {
            answer1.add(num);
        }
        for (int num : nums2Set) {
            answer2.add(num);
        }

        List<List<Integer>> answer = new ArrayList<>();
        answer.add(answer1);
        answer.add(answer2);

        return answer;
    }
}