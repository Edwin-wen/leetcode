// clang-format off
// ============================================================================
// 1268. 搜索推荐系统 - 方法一：排序 + 前缀树
//
// 【算法思路】
// 先将 products 按字典序升序排序，再依次将每个产品名及其下标 i 插入前缀树（Trie）。
// 前缀树每个节点维护一个最多存 3 个下标的列表 v：由于产品已按字典序排序，插入过程中途经的每个前缀节点只需在 v.size() < 3 时追加当前下标 i，即可保证 v 中恰好保存该前缀下字典序最小的至多 3 个产品。
// 查询时沿 searchWord 逐字符在前缀树中向下走，收集每个前缀节点保存的下标列表并映射回商品名；若中途失配则后续前缀均为空列表。
//
// 【图示推演】
// 排序后: 0:mobile, 1:moneypot, 2:monitor, 3:mouse, 4:mousepad
// 插入 Trie: 节点 「m」->[0,1,2], 「mo」->[0,1,2], 「mou」->[3,4], 「mous」->[3,4], 「mouse」->[3,4]
// 沿 searchWord = 「mouse」 走树，依次映射各节点下标即得推荐列表
//
// 【复杂度分析】
// 时间复杂度：O(L log n + m)，其中 L 为 products 总字符数，n 为产品数，m 为 searchWord 长度。
// 空间复杂度：O(L)，用于存储前缀树节点。
// ============================================================================
// clang-format on

class Trie {
public:
    void insert(string& w, int i) {
        Trie* node = this;
        for (int j = 0; j < w.size(); ++j) {
            int idx = w[j] - 'a';
            if (!node->children[idx]) {
                node->children[idx] = new Trie();
            }
            node = node->children[idx];
            // products 已按字典序排好，每个前缀节点只需保留最先到达的至多 3 个下标
            if (node->v.size() < 3) {
                node->v.push_back(i);
            }
        }
    }

    vector<vector<int>> search(string& w) {
        Trie* node = this;
        int n = w.size();
        vector<vector<int>> ans(n);
        for (int i = 0; i < w.size(); ++i) {
            int idx = w[i] - 'a';
            // 当前前缀在树中不存在时，后续更长前缀也必无匹配，直接退出
            if (!node->children[idx]) {
                break;
            }
            node = node->children[idx];
            ans[i] = move(node->v);
        }
        return ans;
    }

private:
    vector<Trie*> children = vector<Trie*>(26);
    vector<int> v;
};

class Solution {
public:
    vector<vector<string>> suggestedProducts(vector<string>& products, string searchWord) {
        // 先按字典序排序，确保插入前缀树的顺序即为字典序
        sort(products.begin(), products.end());
        Trie* trie = new Trie();
        for (int i = 0; i < products.size(); ++i) {
            trie->insert(products[i], i);
        }
        vector<vector<string>> ans;
        for (auto& v : trie->search(searchWord)) {
            vector<string> t;
            for (int i : v) {
                t.push_back(products[i]);
            }
            ans.push_back(move(t));
        }
        return ans;
    }
};