# ============================================================================
# 2209. 用地毯覆盖后的最少白色砖块 - 方法二：动态规划
# 【算法思路】
# 将记忆化搜索改写为自底向上的动态规划，避免长连续黑砖导致的递归栈溢出。定义 f[i][j] 表示从下标 i 起、剩余 j 条地毯时最少露出的白砖数，边界 f[n][j] = 0。
# 按 i 从 n - 1 递减到 0、j 从 0 递增到 numCarpets 填表：黑砖复制 f[i + 1][j]；无地毯时取前缀和差 s[n] - s[i]；白砖取 min(1 + f[i + 1][j], f[i + carpetLen][j - 1])（越界时视作 0），最终返回 f[0][numCarpets]。
# 【图示推演】
# 以 floor = 「11111」, numCarpets = 2, carpetLen = 3 为例：
# f[5][*] = 0；倒序填表：
# i=4..2, j=1: 铺一条长 3 地毯可越界全覆盖 -> f[2][1] = 0
# i=0, j=2: 铺一条地毯跳到 i=3，f[0][2] = min(1+f[1][2], f[3][1]) = 0
# 【复杂度分析】
# 时间复杂度：O(n * m)，其中 n 为 floor 长度，m 为 numCarpets。
# 空间复杂度：O(n * m)，用于存储二维 DP 表。
# ============================================================================

class Solution:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:
        n = len(floor)
        s = [0] * (n + 1)
        for i, c in enumerate(floor):
            # 预处理白砖前缀和数组 s
            s[i + 1] = s[i] + int(c == "1")
        f = [[0] * (numCarpets + 1) for _ in range(n + 1)]
        for i in range(n - 1, -1, -1):
            for j in range(numCarpets + 1):
                if floor[i] == "0":
                    # 黑砖无需覆盖，直接继承 f[i + 1][j]
                    f[i][j] = f[i + 1][j]
                elif j == 0:
                    f[i][j] = s[n] - s[i]
                else:
                    cover = f[i + carpetLen][j - 1] if i + carpetLen <= n else 0
                    # 白砖在露出 (+1) 与铺地毯跳过 carpetLen 格间取最小值
                    f[i][j] = min(1 + f[i + 1][j], cover)
        return f[0][numCarpets]
