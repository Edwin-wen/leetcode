// clang-format off
// ============================================================================
// 3266. K 次乘运算后的最终数组 II - 方法一：优先队列（小根堆）+ 模拟
// 【题目描述】
// 给你一个整数数组 nums ，一个整数 k 和一个整数 multiplier 。
//
// 你需要对 nums 执行 k 次操作，每次操作中：
//
// - 找到 nums 中的 最小 值 x ，如果存在多个最小值，选择最 前面 的一个。
//
// - 将 x 替换为 x * multiplier 。
//
// k 次操作以后，你需要将 nums 中每一个数值对 10^9 + 7 取余。
//
// 请你返回执行完 k 次乘运算以及取余运算之后，最终的 nums 数组。
//
// 示例 1：
//
// 输入：nums = [2,1,3,5,6], k = 5, multiplier = 2
//
// 输出：[8,4,6,5,6]
//
// 解释：
//
// | 操作 |
// | 结果 |
//
// | 1 次操作后 |
// | [2, 2, 3, 5, 6] |
//
// | 2 次操作后 |
// | [4, 2, 3, 5, 6] |
//
// | 3 次操作后 |
// | [4, 4, 3, 5, 6] |
//
// | 4 次操作后 |
// | [4, 4, 6, 5, 6] |
//
// | 5 次操作后 |
// | [8, 4, 6, 5, 6] |
//
// | 取余操作后 |
// | [8, 4, 6, 5, 6] |
//
// 示例 2：
//
// 输入：nums = [100000,2000], k = 2, multiplier = 1000000
//
// 输出：[999999307,999999993]
//
// 解释：
//
// | 操作 |
// | 结果 |
//
// | 1 次操作后 |
// | [100000, 2000000000] |
//
// | 2 次操作后 |
// | [100000000000, 2000000000] |
//
// | 取余操作后 |
// | [999999307, 999999993] |
//
// 提示：
//
// - 1 <= nums.length <= 10^4
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= k <= 10^9
//
// - 1 <= multiplier <= 10^6
//
// 【算法思路】
// 特判 multiplier == 1 时直接返回原数组。否则设 m = max(nums)，先用小根堆模拟操作直到 k 耗尽或堆顶元素 >= m（此阶段所有值不超过 m * multiplier <= 10^15，不溢出 64 位整数）。
// 当所有元素均 >= m 后，每次将最小元素乘以 multiplier 都会使其成为新的最大元素，因此剩余 k 次操作将严格按当前有序顺序循环分配：前 k % n 个最小元素各乘 k / n + 1 次，其余各乘 k / n 次，使用快速幂取模即可。
// 【图示推演】
// 以 nums = [2, 1, 3], k = 5, multiplier = 2 为例，m = 3：
// 阶段一（模拟至全 >= 3）：1->2 (k=4), 2->4 (k=3), 2->4 (k=2)，此时堆有序为 [(3,2), (4,0), (4,1)]
// 阶段二（剩余 k=2, n=3）：k//n = 0, k%n = 2
// 前 2 个元素 (3,2) 与 (4,0) 各多乘 1 次得 6 与 8，第 3 个 (4,1) 乘 0 次得 4。
// 【复杂度分析】
// 时间复杂度 O(n log n log M + n log k)，空间复杂度 O(n)，其中 M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> getFinalState(vector<int>& nums, int k, int multiplier) {
        // multiplier 为 1 时乘法无变化，直接返回避免死循环
        if (multiplier == 1) {
            return nums;
        }

        using ll = long long;
        using pli = pair<ll, int>;
        auto cmp = [](const pli& a, const pli& b) {
            if (a.first == b.first) {
                return a.second > b.second;
            }
            return a.first > b.first;
        };
        priority_queue<pli, vector<pli>, decltype(cmp)> pq(cmp);

        int n = nums.size();
        int m = *max_element(nums.begin(), nums.end());

        for (int i = 0; i < n; ++i) {
            pq.emplace(nums[i], i);
        }

        // 先用小根堆模拟直到 k 用完或所有元素均不小于原最大值 m
        while (k > 0 && pq.top().first < m) {
            auto p = pq.top();
            pq.pop();
            p.first *= multiplier;
            pq.emplace(p);
            --k;
        }

        auto qpow = [&](ll a, ll n, ll mod) {
            ll ans = 1 % mod;
            a = a % mod;
            while (n > 0) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
                n >>= 1;
            }
            return ans;
        };

        const int mod = 1e9 + 7;
        for (int i = 0; i < n; ++i) {
            auto p = pq.top();
            pq.pop();
            long long x = p.first;
            int j = p.second;
            // 剩余操作按顺序均分，前 k % n 个最小元素多乘一次，用快速幂取模
            nums[j] = static_cast<int>((x % mod) * qpow(multiplier, k / n + (i < k % n ? 1 : 0), mod) % mod);
        }

        return nums;
    }
};
