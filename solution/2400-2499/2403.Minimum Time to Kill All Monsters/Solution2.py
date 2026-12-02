# ============================================================================
# 2403. 杀死所有怪物的最短时间 - 方法二：状态压缩 + 动态规划
# 【算法思路】
# 改为自底向上递推：令二进制掩码 mask 的第 i 位为 1 表示第 i 只怪物「已被击败」，f[mask] 表示达到已击败集合 mask 所需的最少天数，初始 f[0] = 0。
# 按 mask 从 1 到 2^n - 1 枚举，击败 mask 中最后一只怪物 i 前已击败 popcount(mask) - 1 只怪物，因此当时的每日法力增速恰好为 gain = popcount(mask)，由前驱 f[mask ^ (1 << i)] + ceil(power[i] / gain) 转移。
# 【图示推演】
# 以 power = [3, 1, 4] 为例（位为 1 表示已击败）：
#   f[000] = 0
#   f[010] (gain=1): f[000] + ceil(1/1) = 1
#   f[110] (gain=2): f[010] + ceil(4/2) = 1 + 2 = 3
#   f[111] (gain=3): f[110] + ceil(3/3) = 3 + 1 = 4
# 【复杂度分析】
# 时间复杂度：O(2^n * n)，枚举 2^n 个掩码，每个掩码枚举 n 个前驱。
# 空间复杂度：O(2^n)，用于存储 DP 数组 f。
# ============================================================================

class Solution:
    def minimumTime(self, power: list[int]) -> int:
        n = len(power)
        f = [inf] * (1 << n)
        f[0] = 0
        for mask in range(1, 1 << n):
            # 击败最后一只怪物时的每日法力增速恰为 mask.bit_count()
            gain = mask.bit_count()
            for i, x in enumerate(power):
                if mask >> i & 1:
                    # 由前驱状态 mask ^ (1 << i) 转移并取最小天数
                    f[mask] = min(f[mask], f[mask ^ (1 << i)] + (x + gain - 1) // gain)
        return f[-1]
