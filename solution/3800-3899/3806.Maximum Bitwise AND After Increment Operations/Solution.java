// clang-format off
// ============================================================================
// 3806. 增加操作后最大按位与的结果 - 方法一：试填法 + 位运算
// 【算法思路】
// 按位与结果的高位权重高于所有低位之和，因此从最高可能位向低位依次试填 1。
// 设当前试填目标为 target = ans | (1 << bit)，对每个数 x 找到 target 为 1 而 x 为 0 的最高冲突位 j - 1。
// 只需将 x 的低 j 位提升至 target 的低 j 位，操作代价为 (target & mask) - (x & mask)；取最小的 m 个代价之和，若不超过 k 则确认该位为 1。
// 【图示推演】
// 示例：nums = [3, 1, 2], k = 8, m = 2，最大可能值 3 + 8 = 11 (4 位)
//   bit=3: target=1000(8) -> cost=[5, 7, 6] -> 最小 2 个和 5+6=11 > 8 (放弃)
//   bit=2: target=0100(4) -> cost=[1, 3, 2] -> 最小 2 个和 1+2=3 <= 8 (保留 ans=4)
//   bit=1: target=0110(6) -> cost=[3, 5, 4] -> 最小 2 个和 3+4=7 <= 8 (保留 ans=6)
//   bit=0: target=0111(7) -> cost=[4, 6, 5] -> 最小 2 个和 4+5=9 > 8 (放弃)
// 最终返回 ans = 6
// 【复杂度分析】
// 时间复杂度：O(n log n * log M)，空间复杂度：O(n)，其中 n 为数组长度，M = max(nums) + k。
// ============================================================================
// clang-format on

class Solution {
    public int maximumAND(int[] nums, int k, int m) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        max += k;

        // 计算 max(nums) + k 的二进制位宽，确定试填上限
        int mx = 32 - Integer.numberOfLeadingZeros(max);
        int n = nums.length;

        int ans = 0;
        int[] cost = new int[n];

        for (int bit = mx - 1; bit >= 0; bit--) {
            // 构造尝试将第 bit 位置 1 的目标掩码 target
            int target = ans | (1 << bit);
            for (int i = 0; i < n; i++) {
                int x = nums[i];
                // 提取 target 为 1 且 x 为 0 的冲突位集合
                int diff = target & ~x;
                int j = diff == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(diff);
                int mask = (1 << j) - 1;
                // 通过低 j 位掩码差值得到 x 满足 target 所需的最小增量
                cost[i] = (target & mask) - (x & mask);
            }
            Arrays.sort(cost);
            long sum = 0;
            for (int i = 0; i < m; i++) {
                sum += cost[i];
            }
            // 若最小的 m 个增量之和不超过 k，则更新 ans
            if (sum <= k) {
                ans = target;
            }
        }

        return ans;
    }
}
