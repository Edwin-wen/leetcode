# ============================================================================
# 212. 单词搜索 II - 方法一：前缀树 + 网格 DFS 回溯
#
# 【算法思路】
# 将待查找列表 words 中的所有单词先插入同一棵前缀树，在词尾节点记录该单词在 words 中的下标 ref（非词尾置为 -1）。
# 从棋盘 board 的每个格子出发进行四方向 DFS 回溯，并同步在前缀树上向下走一步：若前缀树上不存在当前格子字符的子节点，立即剪枝返回，避免无效搜索。
# 到达节点时若 ref >= 0，将对应单词加入结果集并将 ref 重置为 -1 以去重；搜索期间用「#」原地标记已访问格子，回溯时恢复原字符。
#
# 【图示推演】
# board 首行 [o, a, a, n]，words = [「oath」, 「eat」]：
#   前缀树根孩子含 {o, e}
#   从 (0,0)='o' 出发 -> 命中树边 'o' -> 向右 (0,1)='a' -> 向下 (1,1)='t' -> 向左 ... -> 到达「oath」词尾(ref=0)
#   收集「oath」并置 ref=-1，防止另一条路径重复收集同一单词
#
# 【复杂度分析】
# 时间复杂度：O(m · n · 3^(L - 1))，m、n 为网格尺寸，L 为最长单词长度（除首步 4 向外每步至多 3 个新方向）。
# 空间复杂度：O(k · L)，k 为 words 单词总数，主要为前缀树节点占用。
# ============================================================================

class Trie:
    def __init__(self):
        self.children: list[Trie | None] = [None] * 26
        self.ref: int = -1

    def insert(self, w: str, ref: int):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.ref = ref


class Solution:
    def findWords(self, board: list[list[str]], words: list[str]) -> list[str]:
        def dfs(node: Trie, i: int, j: int):
            idx = ord(board[i][j]) - ord('a')
            # 前缀树无对应字符子节点，提前剪枝
            if node.children[idx] is None:
                return
            node = node.children[idx]
            # 命中词尾则录入结果并将 ref 设为 -1 去重
            if node.ref >= 0:
                ans.append(words[node.ref])
                node.ref = -1
            c = board[i][j]
            # 原地置「#」标记已走过，回溯完毕再恢复原字符
            board[i][j] = '#'
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n and board[x][y] != '#':
                    dfs(node, x, y)
            board[i][j] = c

        tree = Trie()
        # 将 words 中每个单词及其索引写入前缀树
        for i, w in enumerate(words):
            tree.insert(w, i)
        m, n = len(board), len(board[0])
        ans = []
        for i in range(m):
            for j in range(n):
                dfs(tree, i, j)
        return ans
