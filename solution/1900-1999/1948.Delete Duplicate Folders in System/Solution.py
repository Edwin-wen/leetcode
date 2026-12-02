# ============================================================================
# 1948. 删除系统中的重复文件夹 - 方法一：字典树 + 子树序列化 DFS
#
# 【算法思路】
# 将所有文件夹绝对路径插入一棵字典树（Trie），每个节点记录子文件夹映射 children 与删除标记 deleted。
# 第一次后序 DFS 对每个非叶子节点的子树结构进行规范化序列化：将每个子目录编码为 「name(子树编码)」，排序后拼接为唯一签名 s。
# 用哈希表 g 记录首次出现签名 s 的节点；若签名 s 再次出现，则将当前节点与 g[s] 均标记为 deleted。
# 第二次 DFS 从根出发，跳过所有 deleted 节点，收集剩余有效节点的路径作为答案。
#
# 【图示推演】
# 以 paths = [[a],[c],[d],[a,b],[c,b],[d,a]] 为例：
#   Trie 节点 a、c 的子树编码均为 「b()」 → 哈希表冲突，a 和 c 均标记 deleted=true
#   Trie 节点 d 的子树编码为 「a()」 → 唯一，保留
#   第二次 DFS 跳过已删的 a、c，收集剩余路径：[[d], [d, a]]。
#
# 【复杂度分析】
# 时间复杂度：O(L log L)（最坏情况受子树序列化字符串总长影响，其中 L 为路径总字符数）。
# 空间复杂度：O(L)，用于存储字典树节点与子树序列化哈希表。
# ============================================================================

class Trie:
    def __init__(self):
        self.children: Dict[str, "Trie"] = defaultdict(Trie)
        self.deleted: bool = False


class Solution:
    def deleteDuplicateFolder(self, paths: list[list[str]]) -> list[list[str]]:
        root = Trie()
        for path in paths:
            cur = root
            for name in path:
                if cur.children[name] is None:
                    cur.children[name] = Trie()
                cur = cur.children[name]

        g: Dict[str, Trie] = {}

        def dfs(node: Trie) -> str:
            if not node.children:
                return ""
            subs: list[str] = []
            for name, child in node.children.items():
                # 后序递归序列化每个子目录并排序拼接，生成子树唯一签名
                subs.append(f"{name}({dfs(child)})")
            s = "".join(sorted(subs))
            # 若相同子树签名已存在，将双方同时标记为待删除
            if s in g:
                node.deleted = g[s].deleted = True
            else:
                g[s] = node
            return s

        def dfs2(node: Trie) -> None:
            # 第二次 DFS 剪枝跳过已删节点，收集所有剩余路径
            if node.deleted:
                return
            if path:
                ans.append(path[:])
            for name, child in node.children.items():
                path.append(name)
                dfs2(child)
                path.pop()

        dfs(root)
        ans: list[list[str]] = []
        path: list[str] = []
        dfs2(root)
        return ans
