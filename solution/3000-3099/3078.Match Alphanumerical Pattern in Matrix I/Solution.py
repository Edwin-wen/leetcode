# ============================================================================
# 3078. 矩阵中的字母数字模式匹配 I - 方法一：枚举
#
# 【算法思路】
# 1. 按行优先、列次之的顺序枚举子矩阵左上角 (i, j)（0 <= i <= m-r, 0 <= j <= n-c），首次匹配成功即返回行号、列号最小的答案。
# 2. 对每个 (i, j)，使用两张映射表 d1（字母 -> 数字）和 d2（数字 -> 字母）校验字母与数字之间是否构成严格的双射。
# 3. 若 pattern[a][b] 是数字字符，直接校验是否等于 board[i+a][j+b]；若是小写字母，校验双向映射无冲突后记录映射关系。
#
# 【图示推演】
# 以 board = [[1,2,2],[2,2,3],[2,3,3]], pattern = [「ab」, 「bb」] 为例：
# 枚举左上角 (0, 0)，对应子矩阵 [[1, 2], [2, 2]]：
# (0,0): 'a' -> 1, 1 -> 'a'；(0,1): 'b' -> 2, 2 -> 'b'
# (1,0): 'b' 已映射 2 == 2；(1,1): 'b' 已映射 2 == 2 -> 全部匹配，返回 [0, 0]。
#
# 【复杂度分析】
# 时间复杂度：O(mnrc)，其中 m、n 为 board 行列数，r、c 为 pattern 行列数。
# 空间复杂度：O(|Σ|)，|Σ| <= 36 为字符与数字映射表大小。
# ============================================================================

class Solution:
    def findPattern(self, board: list[list[int]], pattern: list[str]) -> list[int]:
        def check(i: int, j: int) -> bool:
            # d1/d2 分别维护字母到数字、数字到字母的双射字典
            d1 = {}
            d2 = {}
            for a in range(r):
                for b in range(c):
                    x, y = i + a, j + b
                    # 模式格为数字时直接判断是否与棋盘格相等
                    if pattern[a][b].isdigit():
                        if int(pattern[a][b]) != board[x][y]:
                            return False
                    else:
                        # 模式格为字母时校验双向映射无冲突
                        if pattern[a][b] in d1 and d1[pattern[a][b]] != board[x][y]:
                            return False
                        if board[x][y] in d2 and d2[board[x][y]] != pattern[a][b]:
                            return False
                        d1[pattern[a][b]] = board[x][y]
                        d2[board[x][y]] = pattern[a][b]
            return True

        m, n = len(board), len(board[0])
        r, c = len(pattern), len(pattern[0])
        for i in range(m - r + 1):
            for j in range(n - c + 1):
                if check(i, j):
                    return [i, j]
        return [-1, -1]
