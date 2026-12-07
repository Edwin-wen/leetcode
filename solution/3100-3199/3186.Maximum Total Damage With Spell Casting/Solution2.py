# ============================================================================
# 3186. 施咒的最大总伤害 - 方法二：二分查找 + 动态规划
#
# 【算法思路】
# 与方法一状态定义相同，但改为自底向上的逆序迭代动态规划，避免极端情况下递归深度达到 O(n) 导致栈溢出。
# 先对 power 排序，统计频次 cnt 并二分预计算每个下标对应的下一个合法位置 nxt[i]（首个大于 power[i] + 2 的下标）。
# 从 i = n - 1 倒序递推至 0：f[i] = max(f[i + cnt[x]], x * cnt[x] + f[nxt[i]])，最终返回 f[0]。
#
# 【图示推演】
# 以 power = [1, 1, 3, 4] 为例，f 初始 [0, 0, 0, 0, 0]：
#   i=3 (4): max(f[4]=0, 4*1 + f[4]=4) -> f[3] = 4
#   i=2 (3): max(f[3]=4, 3*1 + f[4]=3) -> f[2] = 4
#   i=1 (1): max(f[3]=4, 1*2 + f[3]=6) -> f[1] = 6
#   i=0 (1): max(f[2]=4, 1*2 + f[3]=6) -> f[0] = 6
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 power 的长度。
# ============================================================================

class Solution:
    def maximumTotalDamage(self, power: list[int]) -> int:
        n = len(power)
        cnt = Counter(power)
        power.sort()
        # 二分预计算每个位置选完后的下一个合法下标
        nxt = [bisect_right(power, x + 2, lo=i + 1) for i, x in enumerate(power)]
        f = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            j = i + cnt[power[i]]
            # 不选当前值，跳过全部相同副本
            a = f[j] if j <= n else 0
            # 全选当前值并累加 f[nxt[i]]
            b = power[i] * cnt[power[i]] + f[nxt[i]]
            f[i] = max(a, b)
        return f[0]
