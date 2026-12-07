// clang-format off
// ============================================================================
// 1772. 按受欢迎程度排列功能 - 方法一：哈希表 + 自定义排序
//
// 【题目描述】
// 给定一个字符串数组 features ，其中 features[i] 是一个单词，描述你最近参与开发的项目中一个功能的名称。你调查了用户喜欢哪些功能。另给定一个字符串数组 responses，其中 responses[i] 是一个包含以空格分隔的一系列单词的字符串。
//
// 你想要按照受欢迎程度排列这些功能。 严格地说，令 appearances(word) 是满足 responses[i] 中包含单词 word 的 i 的个数，则当 appearances(features[x]) > appearances(features[y]) 时，第 x 个功能比第 y 个功能更受欢迎。
//
// 返回一个数组 sortedFeatures ，包含按受欢迎程度排列的功能名称。当第 x 个功能和第 y 个功能的受欢迎程度相同且 x 时，你应当将第 x 个功能放在第 y 个功能之前。
//
// 示例 1：
//
// 输入：features = ["cooler","lock","touch"], responses = ["i like cooler cooler","lock touch cool","locker like touch"]
// 输出：["touch","cooler","lock"]
// 解释：appearances("cooler") = 1，appearances("lock") = 1，appearances("touch") = 2。由于 "cooler" 和 "lock" 都出现了 1 次，且 "cooler" 在原数组的前面，所以 "cooler" 也应该在结果数组的前面。
//
// 示例 2：
//
// 输入：features = ["a","aa","b","c"], responses = ["a","a aa","a a a a a","b a"]
// 输出：["a","aa","b","c"]
//
// 提示：
//
// - 1
//
// - 1
//
// - features 不包含重复项。
//
// - features[i] 由小写字母构成。
//
// - 1
//
// - 1
//
// - responses[i] 由小写字母和空格组成。
//
// - responses[i] 不包含两个连续的空格。
//
// - responses[i] 没有前置或后置空格。
//
// 【算法思路】
// 同一条回复中多次出现同一个单词只计 1 次流行度，因此对每条回复分词后先用哈希集合去重，再累加到计数哈希表 cnt 中。
// 随后按 cnt[word] 从大到小对 features 进行稳定排序（或对下标排序，次数相同时按原下标升序）。
//
// 【图示推演】
// 以 features = [「cooler」,「lock」,「touch」] 为例：
//   回复 1 去重：{「i」,「like」,「cooler」} -> cnt[cooler]=1
//   回复 2 去重：{「lock」,「touch」,「cool」} -> cnt[lock]=1, cnt[touch]=1
//   回复 3 去重：{「locker」,「like」,「touch」} -> cnt[touch]=2
//   稳定降序排序 -> [「touch」(2), 「cooler」(1), 「lock」(1)]
//
// 【复杂度分析】
// 时间复杂度：O(L + n log n)，其中 L 为 responses 总字符长度，n 为 features 长度。
// 空间复杂度：O(L + n)，用于存储分词集合、计数哈希表及排序索引。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> sortFeatures(vector<string>& features, vector<string>& responses) {
        unordered_map<string, int> cnt;
        for (auto& s : responses) {
            istringstream iss(s);
            string w;
            unordered_set<string> st;
            // 对当前回复分词并存入集合 st 去重
            while (iss >> w) {
                st.insert(w);
            }
            // 将去重后的单词逐个累加到全局出现次数 cnt 中
            for (auto& w : st) {
                ++cnt[w];
            }
        }
        int n = features.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            // 按出现次数降序排序，次数相同时按原始下标升序保持稳定
            int x = cnt[features[i]], y = cnt[features[j]];
            return x == y ? i < j : x > y;
        });
        vector<string> ans(n);
        for (int i = 0; i < n; ++i) {
            ans[i] = features[idx[i]];
        }
        return ans;
    }
};