# ============================================================================
# 1349. 参加考试的最大学生数 - 方法一：状态压缩 + 记忆化搜索
# 【算法思路】
# 由于列数 n <= 8，可将每一行可用座位压缩为一个 n 位二进制掩码 ss[i]（第 j 位为 1 表示 seats[i][j] == '.'）。
# 定义记忆化搜索 dfs(seat, i) 表示第 i 行当前可用掩码为 seat 时，从第 i 行到末尾最多能坐的学生数：枚举所有与 seat 相容且无左右相邻（(mask & (mask << 1)) == 0）的坐法 mask，再从下一行 ss[i+1] 中屏蔽斜前方位置（~(mask >> 1) 与 ~(mask << 1)）后递归。
# 【图示推演】
# 示例: seats 3x6 -> ss = [010010, 100001, 010010]
# 第 0 行 seat=010010: 选 mask=010010 (cnt=2)
# 屏蔽斜前方后第 1 行 nxt = 100001 & ~100100 & ~001001 = 000000 -> 第 1 行只能坐 0 人
# 第 2 行 seat=010010: 选 mask=010010 (cnt=2) -> 总人数 2 + 0 + 2 = 4
# 【复杂度分析】
# 时间复杂度：O(m * 4^n)，状态数为 O(m * 2^n)，每个状态枚举 2^n 种掩码。
# 空间复杂度：O(m * 2^n)，记忆化数组 f 与递归栈空间。
# ============================================================================

class Solution:
    def maxStudents(self, seats: list[list[str]]) -> int:
        def f(seat: list[str]) -> int:
            mask = 0
            for i, c in enumerate(seat):
                if c == '.':
                    # 将每行可用座位转换为二进制掩码
                    mask |= 1 << i
            return mask

        @cache
        def dfs(seat: int, i: int) -> int:
            ans = 0
            for mask in range(1 << n):
                # 确保选座方案在可用座位内且无左右相邻
                if (seat | mask) != seat or (mask & (mask << 1)):
                    continue
                cnt = mask.bit_count()
                if i == len(ss) - 1:
                    ans = max(ans, cnt)
                else:
                    nxt = ss[i + 1]
                    # 从下一行掩码中排除当前行斜前方相邻位置并递归
                    nxt &= ~(mask << 1)
                    nxt &= ~(mask >> 1)
                    ans = max(ans, cnt + dfs(nxt, i + 1))
            return ans

        n = len(seats[0])
        ss = [f(s) for s in seats]
        return dfs(ss[0], 0)
