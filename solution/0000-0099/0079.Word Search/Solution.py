# ============================================================================
# 79. 单词搜索 - 方法一：DFS(回溯)
#
# 【算法思路】
# 遍历二维网格的每个单元格 (i, j) 作为路径起点，发起深度优先搜索 dfs(i, j, k)，表示当前位置需匹配 word[k]。
# 若当前字符不等于 word[k] 直接剪枝返回 false；若已到达末尾 k == word.length - 1 且匹配，则返回 true。
# 为防止同一路径重复使用单元格，在向四邻方向搜索 k + 1 前先将 board[i][j] 暂设为 '0' 占位，四向均失败后还原字符回溯。
#
# 【图示推演】
# 以 board = [['A','B'],['S','F']], word = 「ABF」 为例：
# 1. 起点 (0,0)='A'==word[0] -> 置为 '0'，搜四邻
# 2. 右邻 (0,1)='B'==word[1] -> 置为 '0'，搜四邻
# 3. 下邻 (1,1)='F'==word[2] (k==len-1) -> 匹配成功，逐层返回 true
#
# 【复杂度分析】
# 时间复杂度：O(m * n * 3^k)，每次除去来向至多扩展 3 个方向，k 为单词长度；空间复杂度：O(min(mn, k))（递归栈）。
# ============================================================================

class Solution:
    def exist(self, board: list[list[str]], word: str) -> bool:
        def dfs(i: int, j: int, k: int) -> bool:
            # 搜索到单词末尾字符，直接校验是否相等
            if k == len(word) - 1:
                return board[i][j] == word[k]
            if board[i][j] != word[k]:
                return False
            c = board[i][j]
            # 暂将当前格置为 '0' 标记已访问，防止路径回头
            board[i][j] = "0"
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                x, y = i + a, j + b
                ok = 0 <= x < m and 0 <= y < n and board[x][y] != "0"
                if ok and dfs(x, y, k + 1):
                    return True
            # 四向均匹配失败后还原字符，确保不影响其他分支
            board[i][j] = c
            return False

        m, n = len(board), len(board[0])
        return any(dfs(i, j, 0) for i in range(m) for j in range(n))
