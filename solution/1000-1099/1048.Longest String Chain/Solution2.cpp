// clang-format off
// ============================================================================
// 1048. 最长字符串链 - 方法二：动态规划 + 哈希表
//
// 【算法思路】
// 将 words 按长度升序排序后，用哈希表 f[w] 记录以单词 w 结尾的最长词链长度。
// 对当前单词 w，直接枚举删除第 i 位字符得到所有可能的前身 pred（至多 L 个），若 pred 存在于哈希表中，则用 f[pred] + 1 更新 f[w]，避免了 O(n) 扫描所有更短单词。
//
// 【图示推演】
// 示例：排序后处理 「bdca」
// 枚举删 1 位：pred ∈ {「dca」, 「bca」, 「bda」, 「bdc」}
// 查哈希表：f[「bda」]=3, f[「bca」]=3 -> f[「bdca」] = 3 + 1 = 4
// 全局最大值 ans 更新为 4
//
// 【复杂度分析】
// - 时间复杂度：O(n * (log n + L^2))，排序 O(n log n)，每个单词枚举 L 个前身并切片哈希耗时 O(L^2)。
// - 空间复杂度：O(n * L)，哈希表存储最多 n 个长度为 O(L) 的单词。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestStrChain(vector<string>& words) {
        // 按单词长度升序排序，保证所有前身已存入哈希表
        ranges::sort(words, [](const string& a, const string& b) { return a.size() < b.size(); });
        unordered_map<string, int> f;
        int ans = 0;
        for (auto& w : words) {
            int x = 1;
            for (int i = 0; i < w.size(); ++i) {
                // 删除第 i 个字符构造候选前身 pred
                string pred = w.substr(0, i) + w.substr(i + 1);
                // 通过哈希表查询前身对应的最长词链并尝试延长
                x = max(x, f[pred] + 1);
            }
            f[w] = x;
            ans = max(ans, x);
        }
        return ans;
    }
};
