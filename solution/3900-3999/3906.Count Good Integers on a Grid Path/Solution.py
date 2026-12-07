# ============================================================================
# 3906. 统计网格路径中好整数的数目 - 方法一：数位 DP
# 【算法思路】
# 根据 directions 模拟在 4x4 网格中的行走路径，将路径经过的 7 个格子标记到长度为 16 的布尔数组 key 中（行优先下标 row*4+col）。
# 利用前缀差分将 [l, r] 计数转化为 calc(r) - calc(l - 1)，对补齐前导零的 16 位数字串做数位 DP：dfs(pos, last, lim) 记录当前位、上一个关键格数字及是否贴上界，关键格下界为 last，非关键格下界为 0。
# 【图示推演】
# 以 directions = 「DDDRRR」 为例，4x4 网格下标：
#  0  1  2  3   -> 路径格子下标：0 -> 4 -> 8 -> 12 -> 13 -> 14 -> 15
#  4  5  6  7   -> key[0,4,8,12,13,14,15] = true，其余为 false
#  8  9 10 11   -> 填位时若 key[pos]=true 则数字 >= last 且更新 last
# 12 13 14 15   -> 最终答案 = calc(r) - calc(l - 1)
# 【复杂度分析】
# 时间复杂度：O(D * 10^2)，其中 D = 16 为固定位数，状态数 16*10，每状态最多枚举 10 个数字。
# 空间复杂度：O(D * 10)，用于记忆化数组 f。
# ============================================================================

class Solution:
    def countGoodIntegersOnPath(self, l: int, r: int, directions: str) -> int:
        key = [False] * 16
        row, col = 0, 0
        key[0] = True
        # 按 directions 标记路径上的 7 个关键格位置
        for c in directions:
            if c == "D":
                row += 1
            else:
                col += 1
            key[row * 4 + col] = True

        s = ""

        @cache
        def dfs(pos, last, lim):
            if pos == 16:
                return 1

            res = 0
            # 关键格需保证非递减（下界为 last），非关键格从 0 开始
            start = last if key[pos] else 0
            end = int(s[pos]) if lim else 9

            for i in range(start, end + 1):
                # 递归下一位，仅关键格更新 last，并传递贴上界标记
                res += dfs(pos + 1, i if key[pos] else last, lim and (i == end))

            return res

        def calc(x):
            nonlocal s
            if x < 0:
                return 0
            # 将整数左侧补零至 16 位并清空缓存后启动数位 DP
            s = str(x).zfill(16)
            dfs.cache_clear()
            return dfs(0, 0, True)

        # 利用前缀差分计算区间 [l, r] 内的好整数个数
        return calc(r) - calc(l - 1)
