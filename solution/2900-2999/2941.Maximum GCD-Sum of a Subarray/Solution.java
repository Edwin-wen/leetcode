// clang-format off
// ============================================================================
// 2941. 子数组的最大 GCD-Sum - 方法一：前缀和 + GCD 状态合并
//
// 【算法思路】
// 固定右端点 i 向左扩展子数组时，子数组的最大公约数（GCD）单调不增，且每次变化至少减半，因此以 i 结尾的子数组至多产生 O(log U) 个不同的 GCD 值。
// 维护列表 f 保存二元组 (最左起始下标 j, 对应的 GCD 值 x)：对于同一 GCD，左端点 j 越小则区间和 s[i+1] - s[j] 越大；每次右移 i 时更新 f 并合并相邻相同 GCD，再对长度 >= k 的候选段用前缀和乘以 GCD 更新答案。
//
// 【图示推演】
// 以 nums = [2, 1, 4, 4, 4, 2], k = 2 为例，追踪以 i 结尾的 (左端点, GCD)：
//   i=2 (4): f = [(0, 1), (2, 4)]
//   i=3 (4): f = [(0, 1), (2, 4)] -> [2..3] 长度 2>=k，得分 (4+4)*4 = 32
//   i=4 (4): f = [(0, 1), (2, 4)] -> [2..4] 长度 3>=k，得分 (4+4+4)*4 = 48
//   最终返回最大 GCD-Sum = 48
//
// 【复杂度分析】
// 时间复杂度：O(n log U)，其中 n 为数组长度，U 为数组最大值，每步 f 的长度不超过 O(log U)。
// 空间复杂度：O(n)，用于存储前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
    public long maxGcdSum(int[] nums, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        for (int i = 1; i <= n; ++i) {
            // 预处理前缀和数组，便于 O(1) 计算任意子数组元素和
            s[i] = s[i - 1] + nums[i - 1];
        }
        List<int[]> f = new ArrayList<>();
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            List<int[]> g = new ArrayList<>();
            for (var e : f) {
                int j = e[0], x = e[1];
                int y = gcd(x, nums[i]);
                // 相邻 GCD 相同时保留更靠左的起始下标 j，以最大化子数组和
                if (g.isEmpty() || g.get(g.size() - 1)[1] != y) {
                    g.add(new int[] {j, y});
                }
            }
            f = g;
            f.add(new int[] {i, nums[i]});
            for (var e : f) {
                int j = e[0], x = e[1];
                // 对长度至少为 k 的子数组计算 gcd-sum 并更新答案
                if (i - j + 1 >= k) {
                    ans = Math.max(ans, (s[i + 1] - s[j]) * x);
                }
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}