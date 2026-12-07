// clang-format off
// ============================================================================
// 3574. 最大子数组 GCD 分数 - 方法一：枚举 + 数学
// 【算法思路】
// 每个元素最多翻倍（乘 2）一次，因此任意子数组的 GCD 最多只能变为原来的 2 倍。
// 子数组 GCD 能否翻倍，取决于区间内因子 2 幂次最小的元素个数 t 是否不超过 k（只需将这 t 个元素全部乘 2，即可使整体因子 2 的最小幂次加 1）。预处理每个数的因子 2 个数 cnt[i]，再枚举所有子数组 [l, r]，动态维护区间 GCD、最小幂次 mi 及出现次数 t 并更新最大分数。
// 【图示推演】
// 以 nums = [2, 4], k = 1 为例，预处理因子 2 的幂次 cnt = [1, 2]：
// l=0, r=0: [2], g=2, mi=1, t=1 <= k -> 可翻倍，score = 1 × (2×2) = 4
// l=0, r=1: [2, 4], g=2, mi=1, t=1 <= k -> 可将 2 翻倍为 4，score = 2 × (2×2) = 8
// l=1, r=1: [4], g=4, mi=2, t=1 <= k -> 可翻倍，score = 1 × (4×2) = 8，最大分数为 8。
// 【复杂度分析】
// 时间复杂度：O(n² log U)，枚举 O(n²) 个子数组，每次更新 GCD 均摊耗时极小（U 为元素最大值）。
// 空间复杂度：O(n)，用于存储每个数的因子 2 个数数组 cnt。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxGCDScore(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> cnt(n);
        for (int i = 0; i < n; ++i) {
            // 预处理每个数包含的质因子 2 的个数
            for (int x = nums[i]; x % 2 == 0; x /= 2) {
                ++cnt[i];
            }
        }

        long long ans = 0;
        for (int l = 0; l < n; ++l) {
            int g = 0;
            int mi = INT32_MAX;
            int t = 0;
            for (int r = l; r < n; ++r) {
                // 向右扩展子数组右端点，增量更新区间 GCD
                g = gcd(g, nums[r]);
                // 维护区间内因子 2 幂次的最小值 mi 及其出现次数 t
                if (cnt[r] < mi) {
                    mi = cnt[r];
                    t = 1;
                } else if (cnt[r] == mi) {
                    ++t;
                }
                // 若最小幂次元素个数 t <= k，则可将它们全部翻倍使 GCD 乘 2
                long long score = static_cast<long long>(r - l + 1) * (t > k ? g : g * 2);
                ans = max(ans, score);
            }
        }

        return ans;
    }
};
