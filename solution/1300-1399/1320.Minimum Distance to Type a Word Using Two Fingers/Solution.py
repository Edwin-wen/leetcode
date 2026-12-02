# ============================================================================
# 1320. 二指输入的的最小距离 - 方法一：动态规划
# 【算法思路】
# 定义 f[i][j][k] 表示输入完 word[i] 后，左手在字母 j、右手在字母 k 时的最小总移动距离（字母映射为 0..25，坐标为 (x/6, x%6)）。
# 初始输入 word[0] 时任意一指落在 word[0]、另一指在任意位置 j 代价均为 0。转移第 i 个字母 b（上一字母为 a）时，分别考虑「继续移动刚按过 a 的手指到 b」以及「移动另一根位于 k 的手指到 b（此时刚按过 a 的手指停在 a）」两种情况。
# 【图示推演】
# 示例：word = 「CAKE」(C=2, A=0, K=10, E=4)
# i=0 (C): f[0][C][*] = 0, f[0][*][C] = 0
# i=1 (A): 左手 C->A 代价 dist(C,A)=2 -> f[1][A][K]=2
# i=2 (K): 右手初始就在 K -> f[2][A][K]=2 + dist(K,K)=2
# i=3 (E): 右手 K->E 代价 dist(K,E)=1 -> f[3][A][E]=3 => 答案 3
# 【复杂度分析】
# 时间复杂度：O(n * 26^2)，虽然内层在 j == a 时有 26 次循环，但 j == a 仅触发一次，每步实际转移为 O(26)。
# 空间复杂度：O(n * 26^2)，用于存储三维 DP 数组 f。
# ============================================================================

class Solution:
    def minimumDistance(self, word: str) -> int:
        def dist(a: int, b: int) -> int:
            x1, y1 = divmod(a, 6)
            x2, y2 = divmod(b, 6)
            # 计算 6 列键盘上两字母的曼哈顿距离
            return abs(x1 - x2) + abs(y1 - y2)

        n = len(word)
        f = [[[inf] * 26 for _ in range(26)] for _ in range(n)]
        for j in range(26):
            # 首字母零代价初始化：任一指在 word[0]，另一指任意
            f[0][ord(word[0]) - ord('A')][j] = 0
            f[0][j][ord(word[0]) - ord('A')] = 0
        for i in range(1, n):
            a, b = ord(word[i - 1]) - ord('A'), ord(word[i]) - ord('A')
            d = dist(a, b)
            for j in range(26):
                # 继续移动上一字母所在的手指从 a 到 b
                f[i][b][j] = min(f[i][b][j], f[i - 1][a][j] + d)
                f[i][j][b] = min(f[i][j][b], f[i - 1][j][a] + d)
                if j == a:
                    for k in range(26):
                        t = dist(k, b)
                        # 切换另一根手指从 k 移动到 b
                        f[i][b][j] = min(f[i][b][j], f[i - 1][k][a] + t)
                        f[i][j][b] = min(f[i][j][b], f[i - 1][a][k] + t)
        a = min(f[n - 1][ord(word[-1]) - ord('A')])
        b = min(f[n - 1][j][ord(word[-1]) - ord('A')] for j in range(26))
        return int(min(a, b))
