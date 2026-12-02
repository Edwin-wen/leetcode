// clang-format off
// ============================================================================
// 527. 单词缩写 - 方法一：按长度与尾字母分组 + 字典树计数
//
// 【算法思路】
// 两个单词的初始缩写要想发生冲突，它们的总长度 m 和最后一个字母必须完全相同（因为相同前缀之后紧接「省略长度 + 尾字母」）。
// 因此按 (m, 尾字母) 将所有单词分组，为每组单独建立一棵字典树 Trie；插入单词时沿路径累加每个节点的经过计数 cnt。
// 查询单词 w 的最短唯一前缀时，从根向下走到首个 cnt == 1 的节点即说明该前缀在同组内唯一；若缩写长度 cnt + 2 < m（中间至少省去 2 个字符，数字至少占 1 位），生成缩写，否则保留原单词。
//
// 【图示推演】
// 示例同组单词（m=8, 尾字母=「l」）：「internal」, 「interval」
// 插入后 Trie 路径：i(2)->n(2)->t(2)->e(2)->r(2)─┬─n(1)->a(1)->l(1)
//                                                └─v(1)->a(1)->l(1)
// 「internal」在第 6 步 n 处 cnt==1，cnt=6，判断 6+2 >= 8（不更短）-> 保留 「internal」
// 同理若同组为 「internet」(m=8,t) 独享首字母 i(cnt==1)，cnt=1 且 1+2<8 -> 缩写 「i6t」
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为所有单词长度之和，每个单词在所属字典树中插入和查询各走一遍。
// - 空间复杂度：O(L)，所有分组字典树的节点总数与总字符数成正比。
// ============================================================================
// clang-format on

class Trie {
public:
    Trie()
        : cnt(0) {
        fill(children.begin(), children.end(), nullptr);
    }

    void insert(const string& w) {
        Trie* node = this;
        // 插入单词并累加沿途每个节点的单词经过次数 cnt
        for (char c : w) {
            int idx = c - 'a';
            if (node->children[idx] == nullptr) {
                node->children[idx] = new Trie();
            }
            node = node->children[idx];
            ++node->cnt;
        }
    }

    int search(const string& w) {
        Trie* node = this;
        int ans = 0;
        // 沿字典树向下查找首个 cnt == 1 的位置，即当前分组内最短唯一前缀长度
        for (char c : w) {
            ++ans;
            int idx = c - 'a';
            node = node->children[idx];
            if (node->cnt == 1) {
                return ans;
            }
        }
        return w.size();
    }

private:
    array<Trie*, 26> children;
    int cnt;
};

class Solution {
public:
    vector<string> wordsAbbreviation(vector<string>& words) {
        map<pair<int, int>, Trie*> tries;
        for (const auto& w : words) {
            // 以「单词长度 + 尾字母」作为分组键，仅同组单词才可能缩写冲突
            pair<int, int> key = {static_cast<int>(w.size()), w.back() - 'a'};
            if (tries.find(key) == tries.end()) {
                tries[key] = new Trie();
            }
            tries[key]->insert(w);
        }

        vector<string> ans;
        for (const auto& w : words) {
            int m = w.size();
            pair<int, int> key = {m, w.back() - 'a'};
            int cnt = tries[key]->search(w);
            // 缩写后长度为 cnt + 数字位数 + 1 >= cnt + 2，若不严格短于 m 则保留原词
            ans.push_back((cnt + 2 >= m) ? w : w.substr(0, cnt) + to_string(m - cnt - 1) + w.back());
        }

        return ans;
    }
};