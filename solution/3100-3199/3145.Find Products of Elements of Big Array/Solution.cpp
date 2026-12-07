// clang-format off
// ============================================================================
// 3145. 大数组元素的乘积 - 方法一：二分查找 + 位运算
//
// 【题目描述】
// 一个非负整数 x 的 强数组 指的是满足元素为 2 的幂且元素总和为 x 的最短有序数组。下表说明了如何确定 强数组 的示例。可以证明，x 对应的强数组是独一无二的。
//
// | 数字 |
// | 二进制表示 |
// | 强数组 |
//
// | 1 |
// | 00001 |
// | [1] |
//
// | 8 |
// | 01000 |
// | [8] |
//
// | 10 |
// | 01010 |
// | [2, 8] |
//
// | 13 |
// | 01101 |
// | [1, 4, 8] |
//
// | 23 |
// | 10111 |
// | [1, 2, 4, 16] |
//
// 我们将每一个升序的正整数 i （即1，2，3等等）的 强数组 连接得到数组 big_nums ，big_nums 开始部分为 [1, 2, 1, 2, 4, 1, 4, 2, 4, 1, 2, 4, 8, ...] 。
//
// 给你一个二维整数数组 queries ，其中 queries[i] = [from_i, to_i, mod_i] ，你需要计算 (big_nums[from_i] * big_nums[from_i + 1] * ... * big_nums[to_i]) % mod_i 。
//
// 请你返回一个整数数组 answer ，其中 answer[i] 是第 i 个查询的答案。
//
// 示例 1：
//
// 输入：queries = [[1,3,7]]
//
// 输出：[4]
//
// 解释：
//
// 只有一个查询。
//
// big_nums[1..3] = [2,1,2] 。它们的乘积为 4。结果为 4 % 7 = 4。
//
// 示例 2：
//
// 输入：queries = [[2,5,3],[7,7,4]]
//
// 输出：[2,2]
//
// 解释：
//
// 有两个查询。
//
// 第一个查询：big_nums[2..5] = [1,2,4,1] 。它们的乘积为 8 。结果为 8 % 3 = 2。
//
// 第二个查询：big_nums[7] = 2 。结果为 2 % 4 = 2。
//
// 提示：
//
// - 1 <= queries.length <= 500
//
// - queries[i].length == 3
//
// - 0 <= queries[i][0] <= queries[i][1] <= 10^15
//
// - 1 <= queries[i][2] <= 10^5
//
// 【算法思路】
// big_nums 中每个元素都是 2 的幂，区间乘积等价于求对应区间的幂次之和 power = f(right + 1) - f(left)，再用快速幂计算 2^power % mod。
// 预处理 cnt[i] 与 s[i] 分别表示 [0, 2^i - 1] 内所有整数的二进制 1 的总个数与幂次总和；通过按最高位拆分的 numIdxAndSum(x) 可在 O(log x) 内求出 [1, x] 的总元素数和幂次和。对每个前缀下标 i，二分出强数组总长小于 i 的最大整数 l，再将 l + 1 的最低若干个置位幂次补齐即可得到 f(i)。
//
// 【图示推演】
// 示例：queries = [[1, 3, 7]]，big_nums = [1, 2, 1, 2, 4, ...]（幂次为 [0, 1, 0, 1, 2, ...]）
//   求 f(4)（前 4 个元素幂次和）：
//     二分得 l = 2（1..2 强数组为 [1],[2]，共 2 项，幂次和 0+1=1）
//     剩余 4 - 2 = 2 项取自 l+1 = 3 (二进制 11)：最低 2 个置位幂次 0, 1 -> 总和 1+0+1 = 2
//   求 f(1)（前 1 个元素幂次和）：l = 0，取 1 的最低 1 位幂次 0 -> 总和 0
//   区间幂次和 power = f(4) - f(1) = 2，答案 = 2^2 % 7 = 4
//
// 【复杂度分析】
// 时间复杂度：O(q * log^2(R))，预处理 O(M)，每次查询二分 O(log R) 步、每步按位拆分 O(log R)，M = 50。
// 空间复杂度：O(M)，仅需长度 51 的预处理数组 cnt 与 s。
// ============================================================================
// clang-format on

using ll = long long;
const int m = 50;
ll cnt[m + 1];
ll s[m + 1];
ll p = 1;

auto init = [] {
    cnt[0] = 0;
    s[0] = 0;
    for (int i = 1; i <= m; ++i) {
        // 预处理 [0, 2^i - 1] 中所有数的二进制 1 总数 cnt[i] 与幂次总和 s[i]
        cnt[i] = cnt[i - 1] * 2 + p;
        s[i] = s[i - 1] * 2 + p * (i - 1);
        p *= 2;
    }
    return 0;
}();

pair<ll, ll> numIdxAndSum(ll x) {
    ll idx = 0;
    ll totalSum = 0;
    while (x > 0) {
        // 按最高位拆分 x，累加低位满区间贡献与当前最高位贡献
        int i = 63 - __builtin_clzll(x);
        idx += cnt[i];
        totalSum += s[i];
        x -= 1LL << i;
        totalSum += (x + 1) * i;
        idx += x + 1;
    }
    return make_pair(idx, totalSum);
}

ll f(ll i) {
    ll l = 0;
    ll r = 1LL << m;
    // 二分查找强数组总长度严格小于 i 的最大整数 l
    while (l < r) {
        ll mid = (l + r + 1) >> 1;
        auto idxAndSum = numIdxAndSum(mid);
        ll idx = idxAndSum.first;
        if (idx < i) {
            l = mid;
        } else {
            r = mid - 1;
        }
    }

    auto idxAndSum = numIdxAndSum(l);
    ll totalSum = idxAndSum.second;
    ll idx = idxAndSum.first;
    i -= idx;
    ll x = l + 1;
    for (int j = 0; j < i; ++j) {
        // 用 lowbit 依次取出 l + 1 的最低置位，补齐剩余幂次和
        ll y = x & -x;
        totalSum += __builtin_ctzll(y);
        x -= y;
    }
    return totalSum;
}

ll qpow(ll a, ll n, ll mod) {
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
}

class Solution {
public:
    vector<int> findProductsOfElements(vector<vector<ll>>& queries) {
        int n = queries.size();
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            ll left = queries[i][0];
            ll right = queries[i][1];
            ll mod = queries[i][2];
            // 利用前缀和差分求出区间幂次和，快速幂取模得结果
            ll power = f(right + 1) - f(left);
            ans[i] = static_cast<int>(qpow(2, power, mod));
        }
        return ans;
    }
};
