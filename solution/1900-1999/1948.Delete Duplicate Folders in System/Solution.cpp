// clang-format off
// ============================================================================
// 1948. 删除系统中的重复文件夹 - 方法一：字典树 + 子树序列化 DFS
//
// 【算法思路】
// 将所有文件夹绝对路径插入一棵字典树（Trie），每个节点记录子文件夹映射 children 与删除标记 deleted。
// 第一次后序 DFS 对每个非叶子节点的子树结构进行规范化序列化：将每个子目录编码为 「name(子树编码)」，排序后拼接为唯一签名 s。
// 用哈希表 g 记录首次出现签名 s 的节点；若签名 s 再次出现，则将当前节点与 g[s] 均标记为 deleted。
// 第二次 DFS 从根出发，跳过所有 deleted 节点，收集剩余有效节点的路径作为答案。
//
// 【图示推演】
// 以 paths = [[a],[c],[d],[a,b],[c,b],[d,a]] 为例：
//   Trie 节点 a、c 的子树编码均为 「b()」 → 哈希表冲突，a 和 c 均标记 deleted=true
//   Trie 节点 d 的子树编码为 「a()」 → 唯一，保留
//   第二次 DFS 跳过已删的 a、c，收集剩余路径：[[d], [d, a]]。
//
// 【复杂度分析】
// 时间复杂度：O(L log L)（最坏情况受子树序列化字符串总长影响，其中 L 为路径总字符数）。
// 空间复杂度：O(L)，用于存储字典树节点与子树序列化哈希表。
// ============================================================================
// clang-format on

class Trie {
public:
    unordered_map<string, Trie*> children;
    bool deleted = false;
};

class Solution {
public:
    vector<vector<string>> deleteDuplicateFolder(vector<vector<string>>& paths) {
        Trie* root = new Trie();

        for (auto& path : paths) {
            Trie* cur = root;
            for (auto& name : path) {
                // 将所有文件夹路径插入字典树构建目录结构
                if (cur->children.find(name) == cur->children.end()) {
                    cur->children[name] = new Trie();
                }
                cur = cur->children[name];
            }
        }

        unordered_map<string, Trie*> g;

        auto dfs = [&](this auto&& dfs, Trie* node) -> string {
            if (node->children.empty()) return "";

            vector<string> subs;
            for (auto& child : node->children) {
                // 后序递归将子树结构编码为「子目录名(子编码)」并排序保证唯一性
                subs.push_back(child.first + "(" + dfs(child.second) + ")");
            }
            sort(subs.begin(), subs.end());
            string s = "";
            for (auto& sub : subs) s += sub;

            // 若相同子树结构已出现过，将当前节点与历史节点同时标记为待删除
            if (g.contains(s)) {
                node->deleted = true;
                g[s]->deleted = true;
            } else {
                g[s] = node;
            }
            return s;
        };

        dfs(root);

        vector<vector<string>> ans;
        vector<string> path;

        auto dfs2 = [&](this auto&& dfs2, Trie* node) -> void {
            // 第二次 DFS 遇到已删除节点直接剪枝，收集剩余合法路径
            if (node->deleted) return;
            if (!path.empty()) {
                ans.push_back(path);
            }
            for (auto& child : node->children) {
                path.push_back(child.first);
                dfs2(child.second);
                path.pop_back();
            }
        };

        dfs2(root);

        return ans;
    }
};
