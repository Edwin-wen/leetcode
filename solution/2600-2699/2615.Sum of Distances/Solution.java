// clang-format off
// ============================================================================
// 2615. 等值距离和 - 方法一：哈希表 + 前缀和
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums。
//
// 现有一个长度等于 nums.length 的数组 arr 。对于满足 nums[j] == nums[i] 且 j != i 的所有 j ，arr[i] 等于所有 |i - j| 之和。如果不存在这样的 j ，则令 arr[i] 等于 0 。
//
// 返回数组 arr 。
//
// 示例 1：
//
// 输入：nums = [1,3,1,1,2]
// 输出：[5,0,3,4,0]
// 解释：
// i = 0 ，nums[0] == nums[2] 且 nums[0] == nums[3] 。因此，arr[0] = |0 - 2| + |0 - 3| = 5 。
// i = 1 ，arr[1] = 0 因为不存在值等于 3 的其他下标。
// i = 2 ，nums[2] == nums[0] 且 nums[2] == nums[3] 。因此，arr[2] = |2 - 0| + |2 - 3| = 3 。
// i = 3 ，nums[3] == nums[0] 且 nums[3] == nums[2] 。因此，arr[3] = |3 - 0| + |3 - 2| = 4 。
// i = 4 ，arr[4] = 0 因为不存在值等于 2 的其他下标。
//
// 示例 2：
//
// 输入：nums = [0,5,3]
// 输出：[0,0,0]
// 解释：因为 nums 中的元素互不相同，对于所有 i ，都有 arr[i] = 0 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^9
//
// 注意：本题与 2121. 相同元素的间隔之和 相同。
//
// 【算法思路】
// 先用哈希表 d 按数值分组，收集每个值在 nums 中出现的所有下标列表 idx（天然按升序排列）。
// 对同一组下标 idx（长度为 m），用 left 维护当前下标左侧所有同值下标到它的距离和，right 维护右侧距离和。
// 初始时在 idx[0] 处，left = 0，right = sum(idx) - m * idx[0]；当指针从 i 移到 i + 1（位移 delta = idx[i+1] - idx[i]）时，
// 左侧 i + 1 个点距离各增加 delta，右侧 m - i - 1 个点距离各减少 delta，从而 O(1) 递推每个下标的答案。
// 【图示推演】
// nums = [1, 3, 1, 1, 2]，值 1 的下标列表 idx = [0, 2, 3] (m = 3)：
//   初始 i=0 (pos=0): left=0, right=(0+2+3)-3*0=5 -> ans[0]=5
//   移到 i=1 (pos=2, delta=2): left=0+2*1=2, right=5-2*2=1 -> ans[2]=3
//   移到 i=2 (pos=3, delta=1): left=2+1*2=4, right=1-1*1=0 -> ans[3]=4
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标仅入表和遍历一次。
// 空间复杂度：O(n)，哈希表存储全部下标。
// ============================================================================
// clang-format on

class Solution {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] ans = new long[n];
        Map<Integer, List<Integer>> d = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            // 用哈希表按值收集升序下标列表
            d.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        for (var idx : d.values()) {
            int m = idx.size();
            long left = 0;
            // 初始化首个位置 idx[0] 的右侧距离和
            long right = -1L * m * idx.get(0);
            for (int i : idx) {
                right += i;
            }
            for (int i = 0; i < m; ++i) {
                ans[idx.get(i)] = left + right;
                if (i + 1 < m) {
                    // 根据相邻下标差值 O(1) 更新左右两侧距离和
                    left += (idx.get(i + 1) - idx.get(i)) * (i + 1L);
                    right -= (idx.get(i + 1) - idx.get(i)) * (m - i - 1L);
                }
            }
        }
        return ans;
    }
}