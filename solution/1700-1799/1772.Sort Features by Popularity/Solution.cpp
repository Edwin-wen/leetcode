// clang-format off
// ============================================================================
// 1772. 按受欢迎程度排列功能 - 方法一：哈希表 + 自定义排序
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