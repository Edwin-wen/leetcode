// clang-format off
// ============================================================================
// 2818. 操作使得分最大 - 方法一：单调栈 + 排序贪心
//
// 【算法思路】
// 先通过试除法计算每个元素的质数分数（不同质因子的个数）。
// 使用单调栈求出每个位置 i 左侧第一个质数分数 >= f[i] 的位置 left[i]，以及右侧第一个质数分数 > f[i] 的位置 right[i]（保证质数分数相同时取最左下标）。
// 则 nums[i] 可作为最高质数分数被选中的子数组共有 cnt = (i - left[i]) * (right[i] - i) 个。将元素按数值降序排列，贪心地用快速幂累乘 nums[i]^min(cnt, k) 直至用完 k 次操作。
//
// 【图示推演】
// nums = [8, 3, 9, 3, 8], k = 2
// 质数分数均为 1 (8=2^3, 3=3, 9=3^2)
// 按数值降序首项为 nums[2] = 9: left[2]=1, right[2]=5 -> cnt = (2-1)*(5-2) = 3 >= k(2)
// 直接取 9^2 = 81 用尽 k=2 次操作，返回 81
//
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(M) + n log n)，空间复杂度 O(n)，其中 n 为数组长度，M 为数组最大值。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumScore(vector<int>& nums, int k) {
        const int mod = 1e9 + 7;
        int n = nums.size();
        vector<tuple<int, int, int>> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = {i, primeFactors(nums[i]), nums[i]};
        }
        vector<int> left(n, -1);
        vector<int> right(n, n);
        stack<int> stk;
        for (auto [i, f, _] : arr) {
            // 单调栈寻找左侧第一个质数分数大于等于当前元素的位置
            while (!stk.empty() && get<1>(arr[stk.top()]) < f) {
                stk.pop();
            }
            if (!stk.empty()) {
                left[i] = stk.top();
            }
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; ~i; --i) {
            int f = get<1>(arr[i]);
            // 单调栈寻找右侧第一个质数分数严格大于当前元素的位置
            while (!stk.empty() && get<1>(arr[stk.top()]) <= f) {
                stk.pop();
            }
            if (!stk.empty()) {
                right[i] = stk.top();
            }
            stk.push(i);
        }
        // 按元素数值降序排序，优先使用数值更大的元素贡献乘积
        sort(arr.begin(), arr.end(), [](const auto& lhs, const auto& rhs) {
            return get<2>(rhs) < get<2>(lhs);
        });
        long long ans = 1;
        auto qpow = [&](long long a, int n) {
            long long ans = 1;
            for (; n; n >>= 1) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
            }
            return ans;
        };
        for (auto [i, _, x] : arr) {
            int l = left[i], r = right[i];
            // 计算 nums[i] 可主导的子数组总数 cnt，并用快速幂累乘
            long long cnt = 1LL * (i - l) * (r - i);
            if (cnt <= k) {
                ans = ans * qpow(x, cnt) % mod;
                k -= cnt;
            } else {
                ans = ans * qpow(x, k) % mod;
                break;
            }
        }
        return ans;
    }

    int primeFactors(int n) {
        int i = 2;
        unordered_set<int> ans;
        while (i <= n / i) {
            while (n % i == 0) {
                ans.insert(i);
                n /= i;
            }
            ++i;
        }
        if (n > 1) {
            ans.insert(n);
        }
        return ans.size();
    }
};