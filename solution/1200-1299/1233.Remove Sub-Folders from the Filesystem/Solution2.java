// clang-format off
// ============================================================================
// 1233. 删除子文件夹 - 方法二：字典树
//
// 【算法思路】
// 按 '/' 将每条路径切分为目录分量并依次插入字典树，在路径终点节点记录该文件夹的下标 fid（非终点为 -1）。
// 构建完成后从根节点进行 DFS：一旦遇到 fid != -1 的节点，说明该路径是一个顶层保留文件夹，直接将其下标加入答案并剪枝返回，不再访问其子树（子树均为其子文件夹）。
// 最后根据收集到的下标列表还原对应的文件夹路径返回。
//
// 【图示推演】
// 输入: [「/a」, 「/a/b」, 「/c/d」, 「/c/d/e」]
// Trie: root -> a(fid=0) -> b(fid=1)
//       root -> c(-1) -> d(fid=2) -> e(fid=3)
// DFS 遇 a(fid=0) 收集并剪枝(跳过 b); 经 c 遇 d(fid=2) 收集并剪枝(跳过 e)
//
// 【复杂度分析】
// 时间复杂度：O(nm)，其中 n 为文件夹数量，m 为路径最大长度，每个路径分量仅插入与访问一次。
// 空间复杂度：O(nm)，用于存储字典树节点与路径分量。
// ============================================================================
// clang-format on

class Trie {
    private Map<String, Trie> children = new HashMap<>();
    private int fid = -1;

    public void insert(int fid, String f) {
        Trie node = this;
        // 按斜杠分割路径分量，逐层插入字典树节点
        String[] ps = f.split("/");
        for (int i = 1; i < ps.length; ++i) {
            String p = ps[i];
            if (!node.children.containsKey(p)) {
                node.children.put(p, new Trie());
            }
            node = node.children.get(p);
        }
        // 在路径末尾节点记录该文件夹的原始下标
        node.fid = fid;
    }

    public List<Integer> search() {
        List<Integer> ans = new ArrayList<>();
        dfs(this, ans);
        return ans;
    }

    private void dfs(Trie root, List<Integer> ans) {
        // 遇到 fid != -1 说明是顶层目录，加入答案并停止向下搜索
        if (root.fid != -1) {
            ans.add(root.fid);
            return;
        }
        for (var child : root.children.values()) {
            dfs(child, ans);
        }
    }
}

class Solution {
    public List<String> removeSubfolders(String[] folder) {
        Trie trie = new Trie();
        for (int i = 0; i < folder.length; ++i) {
            trie.insert(i, folder[i]);
        }
        List<String> ans = new ArrayList<>();
        for (int i : trie.search()) {
            ans.add(folder[i]);
        }
        return ans;
    }
}