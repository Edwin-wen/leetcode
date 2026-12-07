// clang-format off
// ============================================================================
// 1948. 删除系统中的重复文件夹 - 方法一：字典树 + 子树序列化 DFS
//
// 【题目描述】
// 由于一个漏洞，文件系统中存在许多重复文件夹。给你一个二维数组 paths，其中 paths[i] 是一个表示文件系统中第 i 个文件夹的绝对路径的数组。
//
// - 例如，["one", "two", "three"] 表示路径 "/one/two/three" 。
//
// 如果两个文件夹（不需要在同一层级）包含 非空且相同的 子文件夹 集合 并具有相同的子文件夹结构，则认为这两个文件夹是相同文件夹。相同文件夹的根层级 不 需要相同。如果存在两个（或两个以上）相同 文件夹，则需要将这些文件夹和所有它们的子文件夹 标记 为待删除。
//
// - 例如，下面文件结构中的文件夹 "/a" 和 "/b" 相同。它们（以及它们的子文件夹）应该被 全部 标记为待删除：
//
// - /a
//
// - /a/x
//
// - /a/x/y
//
// - /a/z
//
// - /b
//
// - /b/x
//
// - /b/x/y
//
// - /b/z
//
// - 然而，如果文件结构中还包含路径 "/b/w" ，那么文件夹 "/a" 和 "/b" 就不相同。注意，即便添加了新的文件夹 "/b/w" ，仍然认为 "/a/x" 和 "/b/x" 相同。
//
// 一旦所有的相同文件夹和它们的子文件夹都被标记为待删除，文件系统将会 删除 所有上述文件夹。文件系统只会执行一次删除操作。执行完这一次删除操作后，不会删除新出现的相同文件夹。
//
// 返回二维数组 ans ，该数组包含删除所有标记文件夹之后剩余文件夹的路径。路径可以按 任意顺序 返回。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]
// 输出：[["d"],["d","a"]]
// 解释：文件结构如上所示。
// 文件夹 "/a" 和 "/c"（以及它们的子文件夹）都会被标记为待删除，因为它们都包含名为 "b" 的空文件夹。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：paths = [["a"],["c"],["a","b"],["c","b"],["a","b","x"],["a","b","x","y"],["w"],["w","y"]]
// 输出：[["c"],["c","b"],["a"],["a","b"]]
// 解释：文件结构如上所示。
// 文件夹 "/a/b/x" 和 "/w"（以及它们的子文件夹）都会被标记为待删除，因为它们都包含名为 "y" 的空文件夹。
// 注意，文件夹 "/a" 和 "/c" 在删除后变为相同文件夹，但这两个文件夹不会被删除，因为删除只会进行一次，且它们没有在删除前被标记。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：paths = [["a","b"],["c","d"],["c"],["a"]]
// 输出：[["c"],["c","d"],["a"],["a","b"]]
// 解释：文件系统中所有文件夹互不相同。
// 注意，返回的数组可以按不同顺序返回文件夹路径，因为题目对顺序没有要求。
//
// 示例 4：
//
// [图示见题面]
//
// 输入：paths = [["a"],["a","x"],["a","x","y"],["a","z"],["b"],["b","x"],["b","x","y"],["b","z"]]
// 输出：[]
// 解释：文件结构如上所示。
// 文件夹 "/a/x" 和 "/b/x"（以及它们的子文件夹）都会被标记为待删除，因为它们都包含名为 "y" 的空文件夹。
// 文件夹 "/a" 和 "/b"（以及它们的子文件夹）都会被标记为待删除，因为它们都包含一个名为 "z" 的空文件夹以及上面提到的文件夹 "x" 。
//
// 示例 5：
//
// [图示见题面]
//
// 输入：paths = [["a"],["a","x"],["a","x","y"],["a","z"],["b"],["b","x"],["b","x","y"],["b","z"],["b","w"]]
// 输出：[["b"],["b","w"],["b","z"],["a"],["a","z"]]
// 解释：本例与上例的结构基本相同，除了新增 "/b/w" 文件夹。
// 文件夹 "/a/x" 和 "/b/x" 仍然会被标记，但 "/a" 和 "/b" 不再被标记，因为 "/b" 中有名为 "w" 的空文件夹而 "/a" 没有。
// 注意，"/a/z" 和 "/b/z" 不会被标记，因为相同子文件夹的集合必须是非空集合，但这两个文件夹都是空的。
//
// 提示：
//
// - 1 <= paths.length <= 2 * 10^4
//
// - 1 <= paths[i].length <= 500
//
// - 1 <= paths[i][j].length <= 10
//
// - 1 <= sum(paths[i][j].length) <= 2 * 10^5
//
// - path[i][j] 由小写英文字母组成
//
// - 不会存在两个路径都指向同一个文件夹的情况
//
// - 对于不在根层级的任意文件夹，其父文件夹也会包含在输入中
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
    Map<String, Trie> children;
    boolean deleted;

    public Trie() {
        children = new HashMap<>();
        deleted = false;
    }
}

class Solution {
    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Trie root = new Trie();
        for (List<String> path : paths) {
            Trie cur = root;
            for (String name : path) {
                // 将所有路径逐层插入字典树
                if (!cur.children.containsKey(name)) {
                    cur.children.put(name, new Trie());
                }
                cur = cur.children.get(name);
            }
        }

        Map<String, Trie> g = new HashMap<>();

        var dfs = new Function<Trie, String>() {
            @Override
            public String apply(Trie node) {
                if (node.children.isEmpty()) {
                    return "";
                }
                List<String> subs = new ArrayList<>();
                for (var entry : node.children.entrySet()) {
                    // 后序递归序列化子树并排序，得到结构唯一签名
                    subs.add(entry.getKey() + "(" + apply(entry.getValue()) + ")");
                }
                Collections.sort(subs);
                String s = String.join("", subs);
                // 若签名已在哈希表中出现，将当前节点与已存节点同时标记删除
                if (g.containsKey(s)) {
                    node.deleted = true;
                    g.get(s).deleted = true;
                } else {
                    g.put(s, node);
                }
                return s;
            }
        };

        dfs.apply(root);

        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();

        var dfs2 = new Function<Trie, Void>() {
            @Override
            public Void apply(Trie node) {
                // 第二次 DFS 跳过已标记删除的节点，收集剩余路径
                if (node.deleted) {
                    return null;
                }
                if (!path.isEmpty()) {
                    ans.add(new ArrayList<>(path));
                }
                for (Map.Entry<String, Trie> entry : node.children.entrySet()) {
                    path.add(entry.getKey());
                    apply(entry.getValue());
                    path.remove(path.size() - 1);
                }
                return null;
            }
        };

        dfs2.apply(root);

        return ans;
    }
}
