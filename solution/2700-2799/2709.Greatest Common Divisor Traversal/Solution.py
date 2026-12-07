# ============================================================================
# 2709. 最大公约数遍历 - 方法一：质因数分解 + 并查集
#
# 【题目描述】
# 给你一个下标从 0 开始的整数数组 nums ，你可以在一些下标之间遍历。对于两个下标 i 和 j（i != j），当且仅当 gcd(nums[i], nums[j]) > 1 时，我们可以在两个下标之间通行，其中 gcd 是两个数的 最大公约数 。
#
# 你需要判断 nums 数组中 任意 两个满足 i < j 的下标 i 和 j ，是否存在若干次通行可以从 i 遍历到 j 。
#
# 如果任意满足条件的下标对都可以遍历，那么返回 true ，否则返回 false 。
#
# 示例 1：
#
# 输入：nums = [2,3,6]
# 输出：true
# 解释：这个例子中，总共有 3 个下标对：(0, 1) ，(0, 2) 和 (1, 2) 。
# 从下标 0 到下标 1 ，我们可以遍历 0 -> 2 -> 1 ，我们可以从下标 0 到 2 是因为 gcd(nums[0], nums[2]) = gcd(2, 6) = 2 > 1 ，从下标 2 到 1 是因为 gcd(nums[2], nums[1]) = gcd(6, 3) = 3 > 1 。
# 从下标 0 到下标 2 ，我们可以直接遍历，因为 gcd(nums[0], nums[2]) = gcd(2, 6) = 2 > 1 。同理，我们也可以从下标 1 到 2 因为 gcd(nums[1], nums[2]) = gcd(3, 6) = 3 > 1 。
#
# 示例 2：
#
# 输入：nums = [3,9,5]
# 输出：false
# 解释：我们没法从下标 0 到 2 ，所以返回 false 。
#
# 示例 3：
#
# 输入：nums = [4,3,12,8]
# 输出：true
# 解释：总共有 6 个下标对：(0, 1) ，(0, 2) ，(0, 3) ，(1, 2) ，(1, 3) 和 (2, 3) 。所有下标对之间都存在可行的遍历，所以返回 true 。
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - 1 <= nums[i] <= 10^5
#
# 【算法思路】
# 两个下标可通行当且仅当它们对应的数值共享至少一个质因数，因此可将连通性问题转化为并查集维护。
# 预处理值域内每个数的质因数列表；对每个下标 i，将其与 nums[i] 的每个质因数对应的虚拟节点 j + n 合并。最后检查所有下标 0..n-1 是否属于同一个连通块。
#
# 【图示推演】
# 以 nums = [2, 3, 6] (n = 3) 为例：
#   下标 0 (值2, 质因子2): union(0, 2+3=5)
#   下标 1 (值3, 质因子3): union(1, 3+3=6)
#   下标 2 (值6, 质因子2,3): union(2, 5), union(2, 6)
#   连通图: 0 -- 5(质因子2) -- 2 -- 6(质因子3) -- 1
#   下标 0, 1, 2 根节点唯一 -> 返回 true
#
# 【复杂度分析】
# 时间复杂度：预处理 O(M sqrt(M))，单次查询 O(n * omega(M) * alpha(n + M))，其中 M = max(nums)。
# 空间复杂度：O(n + M + M log log M)，质因数表与并查集空间。
# ============================================================================

class UnionFind:
    def __init__(self, n):
        self.p = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.p[x] != x:
            self.p[x] = self.find(self.p[x])
        return self.p[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb:
            return False
        if self.size[pa] > self.size[pb]:
            self.p[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.p[pa] = pb
            self.size[pb] += self.size[pa]
        return True


mx = 100010
p = defaultdict(list)
# 预处理值域内每个正整数的所有不同质因数
for x in range(1, mx + 1):
    v = x
    i = 2
    while i <= v // i:
        if v % i == 0:
            p[x].append(i)
            while v % i == 0:
                v //= i
        i += 1
    if v > 1:
        p[x].append(v)


class Solution:
    def canTraverseAllPairs(self, nums: list[int]) -> bool:
        n = len(nums)
        m = max(nums)
        uf = UnionFind(n + m + 1)
        for i, x in enumerate(nums):
            for j in p[x]:
                # 将下标 i 与其质因数虚拟节点 j + n 合并
                uf.union(i, j + n)
        # 判断所有下标是否处于同一个连通分量
        return len(set(uf.find(i) for i in range(n))) == 1
