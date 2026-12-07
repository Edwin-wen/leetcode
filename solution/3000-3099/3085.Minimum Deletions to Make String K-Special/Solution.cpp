// clang-format off
// ============================================================================
// 3085. 成为 K 特殊字符串需要删除的最少字符数 - 方法一：计数 + 枚举
//
// 【算法思路】
// 1. 统计 word 中 26 种小写字母的出现频次，收集所有非零频次到数组 nums 中（长度不超过 26）。
// 2. 最终保留下来的字符频次必落在某个区间 [v, v + k] 内；若枚举下界 v（0 <= v <= n），则频次 x < v 的字母必须全部删完（代价 x），频次 x > v + k 的字母删至 v + k（代价 x - v - k）。
// 3. 枚举所有可能的下界 v，计算总删除代价 f(v) 并取最小值。
//
// 【图示推演】
// 以 word = 「aabcaba」, k = 0 为例，频次 nums = [4, 2, 1]（a:4, b:2, c:1）：
// v = 1（区间 [1,1]）：删 (4-1) + (2-1) + 0 = 4
// v = 2（区间 [2,2]）：删 (4-2) + 0 + 1 = 3
// v = 4（区间 [4,4]）：删 0 + 2 + 1 = 3
// 遍历所有 v 后最小删除次数为 3。
//
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|)，其中 n 为字符串长度，|Σ| <= 26 为字符集大小。
// 空间复杂度：O(|Σ|)，用于存储各字母频次。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumDeletions(string word, int k) {
        int freq[26]{};
        // 统计 26 个小写字母在 word 中的出现频次
        for (char& c : word) {
            ++freq[c - 'a'];
        }
        vector<int> nums;
        for (int v : freq) {
            if (v) {
                nums.push_back(v);
            }
        }
        int n = word.size();
        int ans = n;
        auto f = [&](int v) {
            int ans = 0;
            for (int x : nums) {
                // 频次低于下界 v 的字符必须全部删除，高于 v+k 的削减至 v+k
                if (x < v) {
                    ans += x;
                } else if (x > v + k) {
                    ans += x - v - k;
                }
            }
            return ans;
        };
        // 枚举目标频次区间 [i, i+k] 的下界，取最小删除数
        for (int i = 0; i <= n; ++i) {
            ans = min(ans, f(i));
        }
        return ans;
    }
};