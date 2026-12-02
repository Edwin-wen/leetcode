# ============================================================================
# 514. 自由之路 - 方法一：动态规划
#
# 【算法思路】
# 预处理 ring 中每个字母出现的所有下标列表 pos[c]。设 key 长 m、ring 长 n，定义 f[i][j] 为拼写完 key[0..i] 且指针恰好停在 ring[j] 处的最少总步数。
# 首字符从下标 0 旋转至 j 并确认，故 f[0][j] = min(j, n - j) + 1；对于 i >= 1，从上一字符的所有合法位置 k 转移：f[i][j] = min(f[i-1][k] + min(|j-k|, n - |j-k|) + 1)，答案为 f[m-1] 的最小值。
#
# 【图示推演】
# 以 ring = 「godding」(n = 7), key = 「gd」(m = 2) 为例：
# pos['g'] = [0, 6], pos['d'] = [2, 3]
# i=0 ('g'): f[0][0] = min(0, 7)+1 = 1, f[0][6] = min(6, 1)+1 = 2
# i=1 ('d'): j=2 由 k=0 转移得 1 + min(2, 5) + 1 = 4（最小），返回 4
#
# 【复杂度分析】
# 时间复杂度 O(m * n^2)，空间复杂度 O(m * n)。
# ============================================================================

class Solution:
    def findRotateSteps(self, ring: str, key: str) -> int:
        m, n = len(key), len(ring)
        pos = defaultdict(list)
        # 预处理每个字符在转盘上的全部索引列表
        for i, c in enumerate(ring):
            pos[c].append(i)
        f = [[inf] * n for _ in range(m)]
        # 初始化拼出 key[0] 停在位置 j 的最小步数
        for j in pos[key[0]]:
            f[0][j] = min(j, n - j) + 1
        for i in range(1, m):
            for j in pos[key[i]]:
                # 枚举上一字符位置 k，取顺/逆时针最短旋转步数进行 DP 转移
                for k in pos[key[i - 1]]:
                    f[i][j] = min(
                        f[i][j], f[i - 1][k] + min(abs(j - k), n - abs(j - k)) + 1
                    )
        return min(f[-1][j] for j in pos[key[-1]])
