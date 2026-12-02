// clang-format off
// ============================================================================
// 2032. 至少在两个数组中出现的值 - 方法二：哈希表 + 状态压缩位掩码
//
// 【算法思路】
// 使用哈希表 mask 记录每个数值在三个数组中的出现情况：若 x 出现在第 i 个数组（i = 0, 1, 2），则将 mask[x] 的第 i 位置 1（mask[x] |= 1 << i）。
// 遍历哈希表，利用位运算技巧 m & (m - 1) != 0 判断掩码 m 的二进制中是否至少包含两个 1，若是则说明 x 至少出现在两个数组中。
//
// 【图示推演】
// 以 nums1=[1,1,3,2], nums2=[2,3], nums3=[3] 为例：
//   mask[1] = 001(2) -> 1 & 0 == 0 (仅 1 个数组)
//   mask[2] = 011(2) -> 3 & 2 != 0 (2 个数组 ✓)
//   mask[3] = 111(2) -> 7 & 6 != 0 (3 个数组 ✓)  ==> [2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n1 + n2 + n3)，不依赖值域上界。
// 空间复杂度：O(n1 + n2 + n3)。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        Map<Integer, Integer> mask = new HashMap<>();
        int[][] nums = {nums1, nums2, nums3};
        for (int i = 0; i < 3; i++) {
            for (int x : nums[i]) {
                // 按位或记录元素 x 在第 i 个数组中的出现状态
                mask.merge(x, 1 << i, (oldVal, newVal) -> oldVal | newVal);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (var e : mask.entrySet()) {
            // 通过 v & (v - 1) != 0 判断是否至少有两个比特位为 1
            if ((e.getValue() & (e.getValue() - 1)) != 0) {
                // 将符合条件的元素加入结果列表
                ans.add(e.getKey());
            }
        }
        return ans;
    }
}
