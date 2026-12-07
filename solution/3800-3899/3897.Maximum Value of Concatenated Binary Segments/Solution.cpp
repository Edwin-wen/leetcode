// clang-format off
// ============================================================================
// 3897. 连接二进制片段得到的最大值 - 方法一：排序 + 贪心
// 【算法思路】
// 为使拼接后的二进制串数值最大，需令高位尽可能多地出现 1。将每个片段 (cnt1, cnt0) 分为三组：全 1 片段（cnt0 == 0）最先且按 cnt1 降序；既有 1 又有 0 的片段次之，按 cnt1 降序、cnt0 升序；全 0 片段（cnt1 == 0）垫后。
// 无需实际构造字符串：设总位数为 b，预处理 2^0..2^(b-1) mod (10^9 + 7)，按排序后的片段顺序从高位向低位推进，遇到 1 累加对应 2 的幂权值，遇到 0 直接跳过 cnt0 位。
// 【图示推演】
// 以 nums1 = [1, 2], nums0 = [1, 0] 为例：
//   片段 (1,1) 属第 1 组「10」，片段 (2,0) 属第 0 组「11」，总位数 b = 4
//   排序后顺序：[(2,0), (1,1)] -> 对应二进制串 「1110」
//   按位累加权值：2^3 + 2^2 + 2^1 = 8 + 4 + 2 = 14
// 【复杂度分析】
// 时间复杂度：O(n log n + m)，其中 m 为总位数；空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
public:
    static constexpr int MOD = 1'000'000'007;

    int maxValue(vector<int>& nums1, vector<int>& nums0) {
        vector<pair<int, int>> pairs;
        int b = 0;
        for (int i = 0; i < nums1.size(); ++i) {
            pairs.emplace_back(nums1[i], nums0[i]);
            b += nums1[i] + nums0[i];
        }

        sort(pairs.begin(), pairs.end(), [](const auto& a, const auto& b) {
            auto group = [](const pair<int, int>& p) {
                // 按全 1、混合、全 0 分三组贪心排序以最大化拼接字典序
                if (p.second == 0) {
                    return 0;
                }
                if (p.first > 0) {
                    return 1;
                }
                return 2;
            };

            int g1 = group(a), g2 = group(b);
            if (g1 != g2) {
                return g1 < g2;
            }
            if (g1 == 0) {
                return a.first > b.first;
            }
            if (g1 == 1) {
                if (a.first != b.first) {
                    return a.first > b.first;
                }
                return a.second < b.second;
            }
            return a.second < b.second;
        });

        vector<long long> p(b, 1);
        for (int i = 1; i < b; ++i) {
            // 预处理 2 的各次幂对 MOD 取模的结果
            p[i] = p[i - 1] * 2 % MOD;
        }

        long long ans = 0;
        --b;
        for (auto& [cnt1, cnt0] : pairs) {
            while (cnt1--) {
                // 从最高位起依次累加每个 1 的位权并跳过后续 cnt0 个 0
                ans = (ans + p[b--]) % MOD;
            }
            b -= cnt0;
        }
        return (int) ans;
    }
};
