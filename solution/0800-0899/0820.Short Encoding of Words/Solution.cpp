// clang-format off
// ============================================================================
// 820. 单词的压缩编码 - 方法一：前缀树（建树后 DFS 统计叶子）
// 【算法思路】
// 如果一个单词是另一个单词的后缀（如「me」是「time」的后缀），那么它可以直接复用更长单词末尾的编码，无需单独占一段长度。
// 为了把后缀匹配转化为前缀匹配，我们将每个单词倒序插入字典树（Trie）。插入完成后，只有位于字典树叶子节点的单词不被其他单词所包含，需要独立编码，其贡献长度为节点深度（单词长度 + 1 个「#」）。
// 通过 DFS 遍历整棵字典树，累加所有叶子节点对应的深度值即可。
// 【图示推演】
// 示例：words = [「time」, 「me」, 「bell」]，倒序插入为 [「emit」, 「em」, 「lleb」]
//         root
//        ╱    ╲
//       e      l
//       │      │
//       m      l -> e -> b (叶子, 深度 4+1 = 5)
//       │
//       i -> t (叶子, 深度 4+1 = 5)  [「em」非叶子被忽略]
//   总编码长度 = 5 + 5 = 10
// 【复杂度分析】
// 时间复杂度：O(sum(len(w)))，构建字典树与 DFS 遍历均与所有单词的总字符数呈线性关系。
// 空间复杂度：O(sum(len(w)) * 26)，最坏情况下字典树节点数与总字符数同阶。
// ============================================================================
// clang-format on

struct Trie {
    Trie* children[26] = {nullptr};
};

class Solution {
public:
    int minimumLengthEncoding(vector<string>& words) {
        auto root = new Trie();
        for (auto& w : words) {
            auto cur = root;
            // 从后往前遍历字符，将单词倒序插入字典树
            for (int i = w.size() - 1; i >= 0; --i) {
                if (cur->children[w[i] - 'a'] == nullptr) {
                    cur->children[w[i] - 'a'] = new Trie();
                }
                cur = cur->children[w[i] - 'a'];
            }
        }
        // 从根节点以初始长度 1（计入结尾的 #）开始 DFS 统计叶子深度
        return dfs(root, 1);
    }

private:
    int dfs(Trie* cur, int l) {
        bool isLeaf = true;
        int ans = 0;
        for (int i = 0; i < 26; ++i) {
            // 存在子节点说明当前节点不是叶子，继续向下递归
            if (cur->children[i] != nullptr) {
                isLeaf = false;
                ans += dfs(cur->children[i], l + 1);
            }
        }
        // 仅当为叶子节点时累加单词长度加 1
        if (isLeaf) {
            ans += l;
        }
        return ans;
    }
};