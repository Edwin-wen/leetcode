// clang-format off
// ============================================================================
// 1658. 将 x 减到 0 的最小操作数 - 方法一：哈希表 + 前缀和
//
// 【算法思路】
// 从数组两端移除最少元素使其和为 x，等价于在数组中间保留和为 s = sum(nums) - x 的最长连续子数组。
// 遍历数组维护前缀和 t，用哈希表 vis 记录每个前缀和首次出现的下标（初始化 vis[0] = -1）。
// 若 t - s 已在 vis 中，则区间 [vis[t - s] + 1, i] 的和为 s，更新最长长度 mx；最终答案为 n - mx（若不存在返回 -1）。
//
// 【图示推演】
// 示例：nums = [1, 1, 4, 2, 3], x = 5 -> sum = 11, 目标子数组和 s = 6
//   i=0: t=1, vis={0:-1, 1:0}
//   i=1: t=2, vis={..., 2:1}
//   i=2: t=6, t-s=0 在 vis[-1] -> mx = 2 - (-1) = 3（子数组 [1,1,4]）
//   最终 mx = 3 -> 最少移除次数 n - mx = 5 - 3 = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组。
// 空间复杂度：O(n)，哈希表存储前缀和下标。
// ============================================================================
// clang-format on

class Solution {
public:
    int minOperations(vector<int>& nums, int x) {
        // 转化为求中间和为 s = sum(nums) - x 的最长连续子数组
        int s = accumulate(nums.begin(), nums.end(), 0) - x;
        unordered_map<int, int> vis = {{0, -1}};
        int mx = -1, t = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            t += nums[i];
            // 仅记录前缀和首次出现的下标，以保证子数组尽可能长
            if (!vis.contains(t)) {
                vis[t] = i;
            }
            // 若存在前缀和 t - s，则找到和为 s 的子数组并更新最长长度
            if (vis.contains(t - s)) {
                mx = max(mx, i - vis[t - s]);
            }
        }
        return mx == -1 ? -1 : n - mx;
    }
};