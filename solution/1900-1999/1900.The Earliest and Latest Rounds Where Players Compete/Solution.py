# ============================================================================
# 1900. 最佳运动员的比拼回合 - 方法一：记忆化搜索 + 二进制枚举
#
# 【算法思路】
# 定义状态 dfs(l, r, n) 表示当前共有 n 名运动员、两位最佳运动员位于 0-indexed 下标 l 和 r 时，两人相遇的最早和最晚回合数。若 l + r == n - 1，说明本回合两人直接对决，返回 [1, 1]。
# 否则，令 m = n / 2，用 m 位二进制掩码枚举前 m 场对决的胜负（若 n 为奇数则中间位 m 自动轮空晋级），并强制将 l、r 设为胜者、其对手设为败者。
# 按原顺序重新统计晋级人数 c 以及 l、r 在下一轮的新下标 a、b，递归求解 dfs(a, b, c) 并更新最早/最晚回合数；用三维数组 f[l][r][n]（或 @cache）记忆化结果避免重复搜索。
#
# 【图示推演】
# 示例: n = 5, firstPlayer = 1(l=0), secondPlayer = 3(r=2)
# l+r = 2 != 4 -> m=2, 枚举前2场胜负并强制 l=0, r=2 胜, 对手 4 败, 中间位 2 轮空:
#   第2场 (1 vs 3): 若 1 胜 -> 晋级 [0,1,2], 新状态 (0,2,3), 0+2==2 -> 第2回合相遇
#   第2场 (1 vs 3): 若 3 胜 -> 晋级 [0,2,3], 新状态 (0,1,3) -> 需第3回合相遇 -> 返回 [2, 3]
#
# 【复杂度分析】
# - 时间复杂度：状态数受限于 O(n^3)（n <= 28），每层枚举 2^(n/2) 种胜负组合，配合记忆化在约束范围内高效完成。
# - 空间复杂度：O(n^3)，用于三维记忆化数组 f[30][30][31]。
# ============================================================================

@cache
def dfs(l: int, r: int, n: int):
    # 若 l 与 r 互为对称位置，本回合直接比拼返回 [1, 1]
    if l + r == n - 1:
        return [1, 1]
    res = [inf, -inf]
    m = n >> 1
    # 二进制枚举本回合 m 场对决胜负，并强制 l、r 晋级
    for i in range(1 << m):
        win = [False] * n
        for j in range(m):
            if i >> j & 1:
                win[j] = True
            else:
                win[n - 1 - j] = True
        if n & 1:
            win[m] = True
        win[n - 1 - l] = win[n - 1 - r] = False
        win[l] = win[r] = True
        a = b = c = 0
        # 按原顺序统计下一轮 l、r 的新下标 a、b 与晋级人数 c
        for j in range(n):
            if j == l:
                a = c
            if j == r:
                b = c
            if win[j]:
                c += 1
        x, y = dfs(a, b, c)
        res[0] = min(res[0], x + 1)
        res[1] = max(res[1], y + 1)
    return res


class Solution:
    def earliestAndLatest(
        self, n: int, firstPlayer: int, secondPlayer: int
    ) -> list[int]:
        return dfs(firstPlayer - 1, secondPlayer - 1, n)
