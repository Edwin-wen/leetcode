// clang-format off
// ============================================================================
// 3177. 求出最长好子序列 II - 方法一：动态规划
//
// 【算法思路】
// 在 3176 题的基础上，为消除内层 O(n) 枚举前驱 j，按不同次数 h 维护两类最值：
// 1) 哈希表 mp[h][x] 记录已遍历元素中、以值 x 结尾且不同次数不超过 h 的最大长度，用于 O(1) 处理相等转移；
// 2) 三元组 g[h] = [val, max1, max2] 记录第 h 层的全局最大值 max1、对应的结尾值 val 以及不同结尾值的次大值 max2，用于 O(1) 处理不等转移（若 g[h-1][0] != nums[i] 取 max1，否则取 max2）。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 1, 3], k = 2 为例：
//   对于每个 (i, h)：
//     相等来源 = mp[h][nums[i]]
//     不等来源 = (g[h-1][0] != nums[i] ? g[h-1][1] : g[h-1][2])  (h > 0)
//     f[i][h] = max(相等来源, 不等来源) + 1
//   随后用 f[i][h] 更新 mp[h][nums[i]] 与 g[h] 的最大/次大三元组
//   最终遍历所有状态取最大值，得到 4
//
// 【复杂度分析】
// 时间复杂度：O(n * k)，空间复杂度：O(n * k)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int maximumLength(int[] nums, int k) {
        int n = nums.length;
        int[][] f = new int[n][k + 1];
        Map<Integer, Integer>[] mp = new HashMap[k + 1];
        Arrays.setAll(mp, i -> new HashMap<>());
        int[][] g = new int[k + 1][3];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int h = 0; h <= k; ++h) {
                // O(1) 读取同值结尾在 h 层的历史最大长度
                f[i][h] = mp[h].getOrDefault(nums[i], 0);
                if (h > 0) {
                    if (g[h - 1][0] != nums[i]) {
                        // h-1 层最大值结尾与当前不同，直接取最大值
                        f[i][h] = Math.max(f[i][h], g[h - 1][1]);
                    } else {
                        // h-1 层最大值结尾与当前相同，改取次大值
                        f[i][h] = Math.max(f[i][h], g[h - 1][2]);
                    }
                }
                ++f[i][h];
                // 更新同值哈希表及第 h 层最大/次大三元组
                mp[h].merge(nums[i], f[i][h], Integer::max);
                if (g[h][0] != nums[i]) {
                    if (f[i][h] >= g[h][1]) {
                        g[h][2] = g[h][1];
                        g[h][1] = f[i][h];
                        g[h][0] = nums[i];
                    } else {
                        g[h][2] = Math.max(g[h][2], f[i][h]);
                    }
                } else {
                    g[h][1] = Math.max(g[h][1], f[i][h]);
                }
                ans = Math.max(ans, f[i][h]);
            }
        }
        return ans;
    }
}