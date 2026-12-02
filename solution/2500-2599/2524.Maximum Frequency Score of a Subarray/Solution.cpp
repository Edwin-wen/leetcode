// clang-format off
// ============================================================================
// 2524. 子数组的最大频率分数 - 方法一：哈希表 + 滑动窗口 + 快速幂
// 【算法思路】
// 维护长度为 k 的定长滑动窗口及窗口内各元素的频次哈希表 cnt，先利用快速幂计算初始窗口 [0, k-1] 的频率得分 cur。
// 窗口右移时，移出左端元素 a = nums[i-k]，移入右端元素 b = nums[i]：若 a == b 则得分不变；否则，b 的频次从 c 增至 c+1 时，若 c > 0 则增量贡献为 b^(c+1) - b^c = (b - 1) * b^c，若 c == 0 则增量贡献为 b；同理，a 的频次从 c 减至 c-1 时，若 c > 1 则减少 (a - 1) * a^(c-1)，若 c == 1 则减少 a。每次取模后更新最大得分 ans。
// 【图示推演】
// 以 nums = [1, 1, 1, 2, 1, 2], k = 3 为例：
//   窗口 [1, 1, 1]：cur = 1^3 = 1, ans = 1
//   窗口 [1, 1, 2]：移出 1 (减 0), 移入 2 (加 2) -> cur = 3, ans = 3
//   窗口 [1, 2, 1]：移出 1, 移入 1 -> a == b，cur = 3
//   窗口 [2, 1, 2]：移出 1 (减 0), 移入 2 (加 (2-1)*2^1=2) -> cur = 5, ans = 5。
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素进出窗口各做一次快速幂；空间复杂度：O(k)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxFrequencyScore(vector<int>& nums, int k) {
        using ll = long long;
        const int mod = 1e9 + 7;
        auto qpow = [&](ll a, ll n) {
            ll ans = 1;
            for (; n; n >>= 1) {
                if (n & 1) {
                    ans = ans * a % mod;
                }
                a = a * a % mod;
            }
            return ans;
        };
        unordered_map<int, int> cnt;
        for (int i = 0; i < k; ++i) {
            cnt[nums[i]]++;
        }
        ll cur = 0;
        for (auto& [k, v] : cnt) {
            // 利用快速幂计算初始长度为 k 的窗口频率得分
            cur = (cur + qpow(k, v)) % mod;
        }
        ll ans = cur;
        for (int i = k; i < nums.size(); ++i) {
            int a = nums[i - k], b = nums[i];
            if (a != b) {
                // 移入元素 b：频次由 c 变为 c+1，增量更新得分
                cur += cnt[b] ? (b - 1) * qpow(b, cnt[b]) % mod : b;
                // 移出元素 a：频次由 c 变为 c-1，减量更新得分
                cur -= cnt[a] > 1 ? (a - 1) * qpow(a, cnt[a] - 1) % mod : a;
                cur = (cur + mod) % mod;
                // 取模后更新所有窗口的最大频率得分
                ans = max(ans, cur);
                cnt[b]++;
                cnt[a]--;
            }
        }
        return ans;
    }
};