// clang-format off
// ============================================================================
// 1233. 删除子文件夹 - 方法二：字典树
//
// 【题目描述】
// 你是一位系统管理员，手里有一份文件夹列表 folder，你的任务是要删除该列表中的所有 子文件夹，并以 任意顺序 返回剩下的文件夹。
//
// 如果文件夹 folder[i] 位于另一个文件夹 folder[j] 下，那么 folder[i] 就是 folder[j] 的 子文件夹 。folder[j] 的子文件夹必须以 folder[j] 开头，后跟一个 "/"。例如，"/a/b" 是 "/a" 的一个子文件夹，但 "/b" 不是 "/a/b/c" 的一个子文件夹。
//
// 文件夹的「路径」是由一个或多个按以下格式串联形成的字符串：'/' 后跟一个或者多个小写英文字母。
//
// - 例如，"/leetcode" 和 "/leetcode/problems" 都是有效的路径，而空字符串和 "/" 不是。
//
// 示例 1：
//
// 输入：folder = ["/a","/a/b","/c/d","/c/d/e","/c/f"]
// 输出：["/a","/c/d","/c/f"]
// 解释："/a/b" 是 "/a" 的子文件夹，而 "/c/d/e" 是 "/c/d" 的子文件夹。
//
// 示例 2：
//
// 输入：folder = ["/a","/a/b/c","/a/b/d"]
// 输出：["/a"]
// 解释：文件夹 "/a/b/c" 和 "/a/b/d" 都会被删除，因为它们都是 "/a" 的子文件夹。
//
// 示例 3：
//
// 输入: folder = ["/a/b/c","/a/b/ca","/a/b/d"]
// 输出: ["/a/b/c","/a/b/ca","/a/b/d"]
//
// 提示：
//
// - 1 <= folder.length <= 4 * 10^4
//
// - 2 <= folder[i].length <= 100
//
// - folder[i] 只包含小写字母和 '/'
//
// - folder[i] 总是以字符 '/' 起始
//
// - folder 每个元素都是 唯一 的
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