// clang-format off
// ============================================================================
// 3350. 检测相邻递增子数组 II - 方法一：一次遍历统计递增段
// 【算法思路】
// 本题要求直接返回满足条件的两个相邻严格递增子数组的最大长度 k。
// 一次遍历将数组划分为若干极长严格递增段，维护当前段长度 cur 与上一段长度 pre。
// 在每个递增断裂处（或数组末尾），用 floor(cur / 2)（同段对半切）与 min(pre, cur)（相邻两段取较短）更新答案 ans，最后返回 ans。
// 【图示推演】
// 示例：nums = [1,2,3,4, 4, 4, 4,5,6,7]
// 第 1 段 [1,2,3,4]：cur=4, pre=0 -> ans = max(0, 4/2=2, 0) = 2；pre=4
// 中间三个单独的 4：cur=1 -> ans 保持 2；最后一段 [4,5,6,7]：cur=4 -> 4/2=2
// 最终返回最大 k = 2
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。
// 空间复杂度：O(1)，仅使用常量个变量。
// ============================================================================
// clang-format on

class Solution {
    public int maxIncreasingSubarrays(List<Integer> nums) {
        int ans = 0, pre = 0, cur = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            ++cur;
            if (i == n - 1 || nums.get(i) >= nums.get(i + 1)) {
                // 在递增断裂处用 cur/2 与 min(pre, cur) 更新最大长度 ans
                ans = Math.max(ans, Math.max(cur / 2, Math.min(pre, cur)));
                // 将当前段长度记为上一段 pre，重置 cur
                pre = cur;
                cur = 0;
            }
        }
        return ans;
    }
}
