// clang-format off
// ============================================================================
// 945. 使数组唯一的最小增量 - 方法二：计数 + 贪心
// 【算法思路】
// 最终数组中最大元素不超过 m = max(nums) + n，可用计数数组 cnt 统计每个数值的出现次数。
// 从小到大遍历每个值 i（0 到 m - 2），若 cnt[i] > 1，则保留 1 个留在 i，将多余的 diff = cnt[i] - 1 个元素全部加 1 推给 i + 1，同时将操作次数 diff 累加到答案中。
// 【图示推演】
// 例：nums = [1, 2, 2]，cnt[1]=1，cnt[2]=2
// i=1：cnt[1]=1，无需移动
// i=2：diff=cnt[2]-1=1 -> cnt[3]+=1，ans+=1
// 最终各位置最多 1 个元素，返回 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(m)，其中 m = max(nums) + n。空间复杂度：O(m)。
// ============================================================================
// clang-format on

class Solution {
    public int minIncrementForUnique(int[] nums) {
        // 计算计数数组所需上界 m
        int m = Arrays.stream(nums).max().getAsInt() + nums.length;
        int[] cnt = new int[m];
        for (int x : nums) {
            ++cnt[x];
        }
        int ans = 0;
        for (int i = 0; i < m - 1; ++i) {
            // 统计当前值 i 多余的元素个数
            int diff = cnt[i] - 1;
            if (diff > 0) {
                // 将多余元素全部递增到 i + 1 并计入总操作次数
                cnt[i + 1] += diff;
                ans += diff;
            }
        }
        return ans;
    }
}
