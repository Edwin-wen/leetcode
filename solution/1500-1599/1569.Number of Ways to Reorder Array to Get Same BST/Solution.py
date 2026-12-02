# ============================================================================
# 1569. 将子数组重新排列得到同一个二叉搜索树的方案数 - 方法一：组合计数 + 递归
# 【算法思路】
# 1. 同一棵 BST 的根节点必须是序列首元素 nums[0]，其余元素按小于、大于 nums[0] 分为左子树序列 left（长 m）和右子树序列 right（长 n）。
# 2. 只要左右子树各自内部保持能建出相同子树的顺序，两者的相对位置可以任意交错，共有 C(m+n, m) 种交错方式。
# 3. 因此递推式为 dfs(nums) = C(m+n, m) * dfs(left) * dfs(right) (mod 10^9+7)，预处理杨辉三角组合数表，最终结果减 1 去掉原序列本身。
# 【图示推演】
# 以 nums = [3, 4, 5, 1, 2] 为例：
#   根 = 3 -> left = [1, 2] (m=2), right = [4, 5] (n=2)
#   dfs([1, 2]) = 1, dfs([4, 5]) = 1
#   dfs(nums) = C(4, 2) * 1 * 1 = 6，减去原序列本身得 6 - 1 = 5
# 【复杂度分析】
# 时间复杂度：O(n^2)，空间复杂度：O(n^2)，其中 n 为数组长度。
# ============================================================================

class Solution:
    def numOfWays(self, nums: list[int]) -> int:
        def dfs(nums):
            if len(nums) < 2:
                return 1
            # 根据首元素根节点划分左右子树序列
            left = [x for x in nums if x < nums[0]]
            right = [x for x in nums if x > nums[0]]
            m, n = len(left), len(right)
            a, b = dfs(left), dfs(right)
            # 乘以左右子树交错组合数 C[m+n][m] 并取模
            return (((c[m + n][m] * a) % mod) * b) % mod

        n = len(nums)
        mod = 10**9 + 7
        c = [[0] * n for _ in range(n)]
        c[0][0] = 1
        for i in range(1, n):
            c[i][0] = 1
            for j in range(1, i + 1):
                # 预处理杨辉三角组合数表
                c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % mod
        return (dfs(nums) - 1 + mod) % mod
