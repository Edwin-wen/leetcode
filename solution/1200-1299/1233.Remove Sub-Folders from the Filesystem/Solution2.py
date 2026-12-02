# ============================================================================
# 1233. 删除子文件夹 - 方法二：字典树
#
# 【算法思路】
# 按 '/' 将每条路径切分为目录分量并依次插入字典树，在路径终点节点记录该文件夹的下标 fid（非终点为 -1）。
# 构建完成后从根节点进行 DFS：一旦遇到 fid != -1 的节点，说明该路径是一个顶层保留文件夹，直接将其下标加入答案并剪枝返回，不再访问其子树（子树均为其子文件夹）。
# 最后根据收集到的下标列表还原对应的文件夹路径返回。
#
# 【图示推演】
# 输入: [「/a」, 「/a/b」, 「/c/d」, 「/c/d/e」]
# Trie: root -> a(fid=0) -> b(fid=1)
#       root -> c(-1) -> d(fid=2) -> e(fid=3)
# DFS 遇 a(fid=0) 收集并剪枝(跳过 b); 经 c 遇 d(fid=2) 收集并剪枝(跳过 e)
#
# 【复杂度分析】
# 时间复杂度：O(nm)，其中 n 为文件夹数量，m 为路径最大长度，每个路径分量仅插入与访问一次。
# 空间复杂度：O(nm)，用于存储字典树节点与路径分量。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = {}
        self.fid = -1

    def insert(self, i, f):
        node = self
        # 按斜杠切分路径分量并跳过开头的空串，逐层插入字典树
        ps = f.split('/')
        for p in ps[1:]:
            if p not in node.children:
                node.children[p] = Trie()
            node = node.children[p]
        # 在终点节点标记当前文件夹下标
        node.fid = i

    def search(self):
        def dfs(root):
            # DFS 碰到终点节点即收集并直接返回，自动过滤其子树
            if root.fid != -1:
                ans.append(root.fid)
                return
            for child in root.children.values():
                dfs(child)

        ans = []
        dfs(self)
        return ans


class Solution:
    def removeSubfolders(self, folder: list[str]) -> list[str]:
        trie = Trie()
        for i, f in enumerate(folder):
            trie.insert(i, f)
        return [folder[i] for i in trie.search()]
