// clang-format off
// ============================================================================
// 3897. 连接二进制片段得到的最大值 - 方法一：排序 + 贪心
// 【题目描述】
// 给你两个整数数组 nums1 和 nums0，每个数组的大小均为 n。
//
// - nums1[i] 表示第 i 个片段中 '1' 的数量。
//
// - nums0[i] 表示第 i 个片段中 '0' 的数量。
//
// 对于每个下标 i，构造一个由以下组成的二进制片段：
//
// - nums1[i] 个 '1'，后跟
//
// - nums0[i] 个 '0'。
//
// 你可以以任何方式 重新排列 这些 片段 的先后顺序。重新排列后，将所有片段 连接 起来形成一个单一的二进制字符串。
//
// 返回连接后的二进制字符串可能表示的 最大 整数值。
//
// 由于结果可能非常大，请返回对 10^9 + 7 取余 后的结果。
//
// 示例 1：
//
// 输入： nums1 = [1,2], nums0 = [1,0]
//
// 输出： 14
//
// 解释：
//
// - 在下标 0 处，nums1[0] = 1 且 nums0[0] = 1，因此形成的片段为 "10"。
//
// - 在下标 1 处，nums1[1] = 2 且 nums0[1] = 0，因此形成的片段为 "11"。
//
// - 将片段重新排序为 "11" 后跟 "10"，生成二进制字符串 "1110"。
//
// - 二进制数 "1110" 的值为 14，这是可能的最大值。
//
// 示例 2：
//
// 输入： nums1 = [3,1], nums0 = [0,3]
//
// 输出： 120
//
// 解释：
//
// - 在下标 0 处，nums1[0] = 3 且 nums0[0] = 0，因此形成的片段为 "111"。
//
// - 在下标 1 处，nums1[1] = 1 且 nums0[1] = 3，因此形成的片段为 "1000"。
//
// - 将片段重新排序为 "111" 后跟 "1000"，生成二进制字符串 "1111000"。
//
// - 二进制数 "1111000" 的值为 120，这是可能的最大值。
//
// 提示：
//
// - 1 <= n == nums1.length == nums0.length <= 10^5
//
// - 0 <= nums1[i], nums0[i] <= 10^4
//
// - nums1[i] + nums0[i] > 0
//
// - nums1 和 nums0 中所有元素的总和不超过 2 * 10^5。
//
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
