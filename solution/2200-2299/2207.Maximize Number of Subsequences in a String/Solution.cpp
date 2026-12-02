// clang-format off
// ============================================================================
// 2207. 字符串中最多数目的子序列 - 方法一：一次遍历 + 贪心计数
// 【算法思路】
// 从左到右遍历 text，用 x、y 分别记录已出现的 pattern[0] 和 pattern[1] 的个数。每当遇到 c == pattern[1] 时，它能与前面所有 x 个 pattern[0] 组成子序列，因此 ans += x（注意：当 pattern[0] == pattern[1] 时必须先结算 pattern[1] 再递增 x，避免当前字符与自身配对）。
// 对于额外插入的一个字符：若在 text 开头插入 pattern[0]，可与全部 y 个 pattern[1] 配对（新增 y 个）；若在 text 结尾插入 pattern[1]，可与全部 x 个 pattern[0] 配对（新增 x 个）。贪心取 max(x, y) 加到 ans 中即可。
// 【图示推演】
// 以 text = 「abdcdbc」, pattern = 「ac」 为例：
// 遍历 text：遇到 'a' -> x=1；遇到第 1 个 'c' -> y=1, ans+=1(1)；遇到第 2 个 'c' -> y=2, ans+=1(2)
// 原串共有 ans = 2 个 「ac」，且 x = 1, y = 2
// 在开头插 'a' 可新增 y=2 个，在结尾插 'c' 可新增 x=1 个 -> ans + max(1, 2) = 4
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 text 长度，只需一次线性扫描。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumSubsequenceCount(string text, string pattern) {
        long long ans = 0;
        int x = 0, y = 0;
        for (char& c : text) {
            // 先处理 pattern[1] 再处理 pattern[0]，兼容两字符相同的情况
            if (c == pattern[1]) {
                ++y;
                // 当前 pattern[1] 可与前面所有 x 个 pattern[0] 构成子序列
                ans += x;
            }
            if (c == pattern[0]) {
                ++x;
            }
        }
        // 在开头插 pattern[0] 新增 y 个，在结尾插 pattern[1] 新增 x 个，取较大值
        ans += max(x, y);
        return ans;
    }
};
