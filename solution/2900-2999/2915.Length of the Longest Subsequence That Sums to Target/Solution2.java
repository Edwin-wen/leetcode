// clang-format off
// ============================================================================
// 2915. 和为目标值的最长子序列的长度 - 方法二：一维滚动数组 0-1 背包
//
// 【算法思路】
// 方法一中 f[i][j] 仅依赖上一行 f[i-1][j] 和 f[i-1][j-x]，可以去掉第一维优化为一维数组 f[j]。
// 为保证每个元素只被使用一次，内层循环对容量 j 从 target 到 x 倒序更新，使 f[j - x] 保持为上一轮的状态。
//
// 【图示推演】
// 以 nums = [1, 2, 3], target = 3 为例（- 表示 -inf）：
//   初始: f = [0, -, -, -]
//   x=1 (倒序 j=3..1): f = [0, 1, -, -]
//   x=2 (倒序 j=3..2): f[3]=f[1]+1=2, f[2]=f[0]+1=1 -> f = [0, 1, 1, 2]
//   x=3 (倒序 j=3..3): f[3]=max(2, f[0]+1)=2 -> f = [0, 1, 1, 2]
//   最终返回 f[3] = 2
//
// 【复杂度分析】
// 时间复杂度：O(n * target)，其中 n 为数组长度。
// 空间复杂度：O(target)，仅使用一维 DP 数组。
// ============================================================================
// clang-format on

class Solution {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[] f = new int[target + 1];
        final int inf = 1 << 30;
        Arrays.fill(f, -inf);
        f[0] = 0;
        for (int x : nums) {
            // 倒序枚举容量 j，防止同一元素被重复选取
            for (int j = target; j >= x; --j) {
                // 尝试将当前元素 x 加入和为 j-x 的子序列中
                f[j] = Math.max(f[j], f[j - x] + 1);
            }
        }
        return f[target] <= 0 ? -1 : f[target];
    }
}