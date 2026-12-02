// clang-format off
// ============================================================================
// 2448. 使数组相等的最小开销 - 方法一：前缀和 + 排序 + 枚举
//
// 【算法思路】
// 将所有元素变为目标值 x 的总开销为 sum(|a_i - x| * b_i)，这是关于 x 的分段线性凸函数，其最小值必然在某个 a_i 处取得。
// 将数对 (nums[i], cost[i]) 按 nums[i] 升序排列，并预处理加权前缀和 f[i] = sum(a_j * b_j) 与权重前缀和 g[i] = sum(b_j)。
// 枚举每个 a_i 作为目标值：左侧开销为 a_i * g[i-1] - f[i-1]，右侧开销为 (f[n] - f[i]) - a_i * (g[n] - g[i])，O(1) 计算总开销并取最小值。
//
// 【图示推演】
// 示例：nums = [1, 3, 5, 2], cost = [2, 3, 1, 14]
// 按 a 排序: [(1,2), (2,14), (3,3), (5,1)]
// 前缀和 f(a*b): [0, 2, 30, 39, 44];  g(b): [0, 2, 16, 19, 20]
// 枚举 a=2 (i=2): 左开销 = 2*2 - 2 = 2; 右开销 = (44-30) - 2*(20-16) = 6
// 总开销 = 2 + 6 = 8 (全局最小)
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序耗时 O(n log n)，前缀和与枚举耗时 O(n)。
// - 空间复杂度：O(n)，用于存储排序后的数对及前缀和数组。
// ============================================================================
// clang-format on

using ll = long long;

class Solution {
public:
    long long minCost(vector<int>& nums, vector<int>& cost) {
        int n = nums.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) arr[i] = {nums[i], cost[i]};
        // 按元素值升序排序，便于拆分为左右两段计算绝对值
        sort(arr.begin(), arr.end());
        vector<ll> f(n + 1), g(n + 1);
        for (int i = 1; i <= n; ++i) {
            auto [a, b] = arr[i - 1];
            // 预处理加权前缀和 f (a*b) 与权重前缀和 g (b)
            f[i] = f[i - 1] + 1ll * a * b;
            g[i] = g[i - 1] + b;
        }
        ll ans = 1e18;
        for (int i = 1; i <= n; ++i) {
            auto [a, _] = arr[i - 1];
            // O(1) 计算将所有元素变为当前值 a 的左侧与右侧总开销
            ll l = 1ll * a * g[i - 1] - f[i - 1];
            ll r = f[n] - f[i] - 1ll * a * (g[n] - g[i]);
            ans = min(ans, l + r);
        }
        return ans;
    }
};