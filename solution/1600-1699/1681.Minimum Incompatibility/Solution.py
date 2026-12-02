# ============================================================================
# 1681. 最小不兼容性 - 方法一：预处理 + 状态压缩 + 动态规划
#
# 【算法思路】
# 每个子集大小固定为 m = n / k，n <= 16 适合状态压缩 DP。
# 先预处理所有恰好包含 m 个元素且元素互不相同的子集掩码 i，记录其不兼容性 g[i] = max - min。
# 设 f[i] 表示已划分元素集合为 i 时的最小不兼容性和；枚举未选且值互不重复的候选集合 mask，遍历其子集 j 若 g[j] 有效则转移 f[i | j] = min(f[i | j], f[i] + g[j])。
#
# 【图示推演】
# 以 nums = [1, 2, 1, 4], k = 2 (m = 2) 为例：
#   合法子集 g：0011(1,2)->1, 1001(1,4)->3, 0110(2,1)->1, 1100(1,4)->3, 1010(2,4)->2
#   f[0000] = 0 -> 枚举子集转移得 f[0011]=1, f[1001]=3 等
#   由 f[0011]=1 加上补集 1100(g=3) -> f[1111] = min(..., 1+3) = 4
#
# 【复杂度分析】
# 时间复杂度：O(3^n)，枚举状态及其补集的子集总计 O(3^n)。
# 空间复杂度：O(2^n)，状态数组 f 与预处理数组 g 均为 2^n。
# ============================================================================

class Solution:
    def minimumIncompatibility(self, nums: list[int], k: int) -> int:
        n = len(nums)
        m = n // k
        g = [-1] * (1 << n)
        for i in range(1, 1 << n):
            # 仅预处理大小为 m 且元素互异的子集
            if i.bit_count() != m:
                continue
            s = set()
            mi, mx = 20, 0
            for j, x in enumerate(nums):
                if i >> j & 1:
                    if x in s:
                        break
                    s.add(x)
                    mi = min(mi, x)
                    mx = max(mx, x)
            if len(s) == m:
                # 记录合法子集的最大最小差值
                g[i] = mx - mi
        f = [inf] * (1 << n)
        f[0] = 0
        for i in range(1 << n):
            if f[i] == inf:
                continue
            s = set()
            mask = 0
            for j, x in enumerate(nums):
                # 收集未选且值互异的元素下标形成 mask
                if (i >> j & 1) == 0 and x not in s:
                    s.add(x)
                    mask |= 1 << j
            if len(s) < m:
                continue
            j = mask
            # 枚举 mask 的子集 j 更新状态 f[i | j]
            while j:
                if g[j] != -1:
                    f[i | j] = min(f[i | j], f[i] + g[j])
                j = (j - 1) & mask
        return f[-1] if f[-1] != inf else -1
