// clang-format off
// ============================================================================
// 2784. 检查数组是否是好的 - 方法一：计数
// 【算法思路】
// 1. 若 nums 是 base[n] 的排列，则数组长度必为 n + 1，即 n = nums.length - 1。
// 2. 统计每个元素的出现次数：好数组当且仅当 cnt[n] == 2 且对于所有 1 <= i < n 均有 cnt[i] == 1（长度固定为 n + 1，故不会有其他多余元素）。
// 【图示推演】
// 例: nums = [1, 3, 3, 2], n = 4 - 1 = 3
// 频次统计: cnt[1]=1, cnt[2]=1, cnt[3]=2
// 校验 cnt[3]==2 且 cnt[1]==1, cnt[2]==1 -> 全部满足，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(M)，其中 n 为数组长度，M = 201 为值域上限。
// ============================================================================
// clang-format on

class Solution {
    public boolean isGood(int[] nums) {
        // base[n] 长度为 n + 1，故唯一可能的 n 为 nums.length - 1
        int n = nums.length - 1;
        int[] cnt = new int[201];
        for (int x : nums) {
            ++cnt[x];
        }
        // 最大元素 n 必须恰好出现 2 次
        if (cnt[n] != 2) {
            return false;
        }
        // 1 到 n - 1 的每个整数必须恰好出现 1 次
        for (int i = 1; i < n; ++i) {
            if (cnt[i] != 1) {
                return false;
            }
        }
        return true;
    }
}