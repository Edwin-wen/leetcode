// clang-format off
// ============================================================================
// 745. 前缀和后缀搜索 - 方法一：预处理全前╱后缀对哈希表
//
// 【算法思路】
// 每个单词长度不超过 7，其所有「前缀 + 后缀」组合至多有 8 * 8 = 64 种。
// 初始化时按 words 下标 k 从小到大枚举每个单词 w 的所有前缀 a = w[0..i) 与后缀 b = w[j..n)，以 (a, b) 或拼接串 「a.b」 为键存入哈希表。
// 后出现的较大下标 k 会自然覆盖较小下标，因此调用 f(pref, suff) 时只需 O(1) 查表，缺失返回 -1。
//
// 【图示推演】
// words = [「apple」] (k = 0)
// 枚举前缀 「」, 「a」, 「ap」, ..., 「apple」 与后缀 「」, 「e」, 「le」, ..., 「apple」
// 写入 d[「a.e」] = 0, d[「ap.le」] = 0, ..., 若后续下标 k=2 也有 「a.e」 则覆盖为 2
// 查询 f(「a」, 「e」) -> 直接查 d[「a.e」] -> 返回最大下标
//
// 【复杂度分析】
// 时间复杂度：初始化 O(N * L^2)，单次查询 O(L)；空间复杂度 O(N * L^2)，其中 N 为单词数，L <= 7 为最大词长。
// ============================================================================
// clang-format on

class WordFilter {
public:
    unordered_map<string, int> d;

    WordFilter(vector<string>& words) {
        for (int k = 0; k < words.size(); ++k) {
            string w = words[k];
            int n = w.size();
            // 枚举单词 w 的所有前缀（含空前缀）
            for (int i = 0; i <= n; ++i) {
                string a = w.substr(0, i);
                // 枚举单词 w 的所有后缀（含空后缀），用 「.」 分隔防止前后缀粘连歧义
                for (int j = 0; j <= n; ++j) {
                    string b = w.substr(j, n - j);
                    // 下标 k 递增遍历，后写入的更大下标自动覆盖旧值
                    d[a + "." + b] = k;
                }
            }
        }
    }

    int f(string pref, string suff) {
        // 查询拼接键对应的最大下标，不存在则返回 -1
        string key = pref + "." + suff;
        if (d.count(key)) return d[key];
        return -1;
    }
};

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter* obj = new WordFilter(words);
 * int param_1 = obj->f(pref,suff);
 */