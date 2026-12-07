# ============================================================================
# 3109. 查找排列的下标 - 方法一：树状数组（康托展开）
# 【算法思路】
# 排列的字典序下标等价于严格小于当前排列的排列总数。按位从左到右统计贡献：第 i 位若选择比 perm[i] 更小且尚未出现过的数字，后续 n - i - 1 位可任意排列，共有 (n - i - 1)! 种方案。
# 预处理阶乘数组 f[k] = k! mod (10^9 + 7)，并用树状数组维护已遍历过的数字集合。
# 遍历到 perm[i] 时，小于 perm[i] 且未使用的数字个数为 cnt = perm[i] - 1 - query(perm[i])，将 cnt * f[n - i - 1] 累加至答案，并将 perm[i] 加入树状数组。
# 【图示推演】
# 示例：perm = [3, 1, 2]，n = 3，阶乘 f = [1, 1, 2]
# i = 0, x = 3：已用集合 {}，cnt = 3 - 1 - 0 = 2 -> ans += 2 * f[2] = 4，标记 3
# i = 1, x = 1：已用集合 {3}，cnt = 1 - 1 - 0 = 0 -> ans += 0 * f[1] = 0，标记 1
# i = 2, x = 2：已用集合 {1,3}，cnt = 2 - 1 - 1 = 0 -> ans += 0 * f[0] = 0，标记 2
# 最终返回 ans = 4（对应 [1,2,3],[1,3,2],[2,1,3],[2,3,1] 共 4 个更小排列）
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为排列长度，每个元素执行一次树状数组查询与单点更新。
# 空间复杂度：O(n)，用于存储阶乘数组与树状数组。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, delta: int) -> None:
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def getPermutationIndex(self, perm: list[int]) -> int:
        mod = 10**9 + 7
        ans, n = 0, len(perm)
        tree = BinaryIndexedTree(n + 1)
        f = [1] * n
        for i in range(1, n):
            # 预处理阶乘数组 f[i] = i! mod (10^9 + 7)
            f[i] = f[i - 1] * i % mod
        for i, x in enumerate(perm):
            # 统计比 x 小且尚未出现的数字个数
            cnt = x - 1 - tree.query(x)
            # 累加该位选更小数时后续全排列的贡献
            ans += cnt * f[n - i - 1] % mod
            # 在树状数组中标记 x 已使用
            tree.update(x, 1)
        return ans % mod
