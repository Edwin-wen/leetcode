# ============================================================================
# 3376. 破解锁的最少时间 I - 方法一：状态压缩 + 记忆化搜索
# 【算法思路】
# 锁的数量 n <= 8，可用长度为 n 的二进制掩码 i 表示已打开的锁集合。当前能量增长因子 x 仅取决于已开锁数量 cnt = popcount(i)，即 x = 1 + cnt * K。
# 定义 dfs(i) 为在已开锁集合为 i 时打开剩余所有锁的最少时间：枚举每一把未开的锁 j，打开它需要 ceil(strength[j] / x) 分钟，转移为 min(dfs(i | (1 << j)) + (strength[j] + x - 1) / x)，全开时返回 0。
# 【图示推演】
# 示例: strength = [3, 4, 1], K = 1
# 状态 000 (x=1) -> 选锁 2(需1): 耗时 ceil(1/1)=1 -> 状态 100 (x=2)
# 状态 100 (x=2) -> 选锁 1(需4): 耗时 ceil(4/2)=2 -> 状态 110 (x=3)
# 状态 110 (x=3) -> 选锁 0(需3): 耗时 ceil(3/3)=1 -> 状态 111 (终止)
# 总最少时间 = 1 + 2 + 1 = 4
# 【复杂度分析】
# 时间复杂度：O(n * 2^n)，共 2^n 个状态，每个状态枚举 n 个转移。空间复杂度：O(2^n)。
# ============================================================================

class Solution:
    def findMinimumTime(self, strength: list[int], K: int) -> int:
        @cache
        def dfs(i: int) -> int:
            if i == (1 << len(strength)) - 1:
                return 0
            cnt = i.bit_count()
            # 根据已开锁数量计算当前能量增长因子 x
            x = 1 + cnt * K
            ans = inf
            for j, s in enumerate(strength):
                if i >> j & 1 ^ 1:
                    # 枚举未开的锁 j，累加 ceil(s / x) 并递归求最优解
                    ans = min(ans, dfs(i | 1 << j) + (s + x - 1) // x)
            return ans

        return dfs(0)
