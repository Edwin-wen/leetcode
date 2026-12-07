# ============================================================================
# 2851. 字符串转换 - 方法一：Z 函数 + 矩阵快速幂
#
# 【题目描述】
# 给你两个长度都为 n 的字符串 s 和 t 。你可以对字符串 s 执行以下操作：
#
# - 将 s 长度为 l （0 < l < n）的 后缀字符串 删除，并将它添加在 s 的开头。
#
# 比方说，s = 'abcd' ，那么一次操作中，你可以删除后缀 'cd' ，并将它添加到 s 的开头，得到 s = 'cdab' 。
#
# 给你一个整数 k ，请你返回 恰好 k 次操作将 s 变为 t 的方案数。
#
# 由于答案可能很大，返回答案对 10^9 + 7 取余 后的结果。
#
# 示例 1：
#
# 输入：s = "abcd", t = "cdab", k = 2
# 输出：2
# 解释：
# 第一种方案：
# 第一次操作，选择 index = 3 开始的后缀，得到 s = "dabc" 。
# 第二次操作，选择 index = 3 开始的后缀，得到 s = "cdab" 。
#
# 第二种方案：
# 第一次操作，选择 index = 1 开始的后缀，得到 s = "bcda" 。
# 第二次操作，选择 index = 1 开始的后缀，得到 s = "cdab" 。
#
# 示例 2：
#
# 输入：s = "ababab", t = "ababab", k = 1
# 输出：2
# 解释：
# 第一种方案：
# 选择 index = 2 开始的后缀，得到 s = "ababab" 。
#
# 第二种方案：
# 选择 index = 4 开始的后缀，得到 s = "ababab" 。
#
# 提示：
#
# - 2 <= s.length <= 5 * 10^5
#
# - 1 <= k <= 10^15
#
# - s.length == t.length
#
# - s 和 t 都只包含小写英文字母。
#
# 【算法思路】
# 每次将后缀移到开头等价于循环右移，每个旋转结果可由偏移量 idx ∈ [0, n-1] 表示。
# 构造 s + t + t 并计算 Z 函数：对 i ∈ [n, 2n)，若 z[i] >= n，说明旋转偏移 i - n 对应的字符串等于 t。
# 按偏移是否为 0 将状态分为两类：dp[0]（回到原串）和 dp[1]（任一特定非零旋转）。
# 转移方程：dp'[0] = (n-1)*dp[1]，dp'[1] = dp[0] + (n-2)*dp[1]，用 2×2 矩阵快速幂在 O(log k) 内求第 k 步方案数，再按匹配位置累加。
#
# 【图示推演】
# 以 s = 「abcd」, t = 「cdab」, k = 2 为例 (n = 4)：
#   转移矩阵 M = [[0, 1], [3, 2]]，M^2 = [[3, 2], [6, 7]] -> dp = [3, 2]
#   s + t + t = 「abcdcdabcdab」，在 [4, 8) 中仅 i=6 满足 z[6] >= 4 (偏移 2 != 0)
#   累加 dp[1] = 2 => 返回 2
#
# 【复杂度分析】
# 时间复杂度：O(n + log k)，Z 函数线性扫描 O(n)，2×2 矩阵快速幂 O(log k)。
# 空间复杂度：O(n)，用于存储拼接字符串与 Z 数组。
# ============================================================================

"""
DP, Z-algorithm, Fast mod.
Approach
How to represent a string?
Each operation is just a rotation. Each result string can be represented by an integer from 0 to n - 1. Namely, it's just the new index of s[0].
How to find the integer(s) that can represent string t?
Create a new string s + t + t (length = 3 * n).
Use Z-algorithm (or KMP), for each n <= index < 2 * n, calculate the maximum prefix length that each substring starts from index can match, if the length >= n, then (index - n) is a valid integer representation.
How to get the result?
It's a very obvious DP.
If we use an integer to represent a string, we only need to consider the transition from zero to non-zero and from non-zero to zero. In other words, all the non-zero strings should have the same result.
So let dp[t][i = 0/1] be the number of ways to get the zero/nonzero string
after excatly t steps.
Then
dp[t][0] = dp[t - 1][1] * (n - 1).
All the non zero strings can make it.
dp[t][1] = dp[t - 1][0] + dp[t - 1] * (n - 2).
For a particular non zero string, all the other non zero strings and zero string can make it.
We have dp[0][0] = 1 and dp[0][1] = 0
Use matrix multiplication.
How to calculate dp[k][x = 0, 1] faster?
Use matrix multiplication
vector (dp[t - 1][0], dp[t - 1][1])
multiplies matrix
[0 1]
[n - 1 n - 2]
== vector (dp[t][0], dp[t - 1][1]).
So we just need to calculate the kth power of the matrix which can be done by fast power algorith.
Complexity
Time complexity:
O(n + logk)
Space complexity:
O(n)
"""


class Solution:
    M: int = 1000000007

    def add(self, x: int, y: int) -> int:
        x += y
        if x >= self.M:
            x -= self.M
        return x

    def mul(self, x: int, y: int) -> int:
        return int(x * y % self.M)

    # 计算 Z 函数数组，线性定位所有与 t 匹配的循环移位
    def getZ(self, s: str) -> list[int]:
        n = len(s)
        z = [0] * n
        left = right = 0
        for i in range(1, n):
            if i <= right and z[i - left] <= right - i:
                z[i] = z[i - left]
            else:
                z_i = max(0, right - i + 1)
                while i + z_i < n and s[i + z_i] == s[z_i]:
                    z_i += 1
                z[i] = z_i
            if i + z[i] - 1 > right:
                left = i
                right = i + z[i] - 1
        return z

    def matrixMultiply(self, a: list[list[int]], b: list[list[int]]) -> list[list[int]]:
        m = len(a)
        n = len(a[0])
        p = len(b[0])
        r = [[0] * p for _ in range(m)]
        for i in range(m):
            for j in range(p):
                for k in range(n):
                    r[i][j] = self.add(r[i][j], self.mul(a[i][k], b[k][j]))
        return r

    # 矩阵快速幂，O(log k) 计算 k 步转移矩阵
    def matrixPower(self, a: list[list[int]], y: int) -> list[list[int]]:
        n = len(a)
        r = [[0] * n for _ in range(n)]
        for i in range(n):
            r[i][i] = 1
        x = [a[i][:] for i in range(n)]
        while y > 0:
            if y & 1:
                r = self.matrixMultiply(r, x)
            x = self.matrixMultiply(x, x)
            y >>= 1
        return r

    def numberOfWays(self, s: str, t: str, k: int) -> int:
        n = len(s)
        # 求 k 步后回到原串(dp[0])与任一非零旋转(dp[1])的方案数
        dp = self.matrixPower([[0, 1], [n - 1, n - 2]], k)[0]
        s += t + t
        z = self.getZ(s)
        m = n + n
        result = 0
        for i in range(n, m):
            # 遍历 [n, 2n) 中所有匹配位置并累加对应方案数
            if z[i] >= n:
                result = self.add(result, dp[0] if i - n == 0 else dp[1])
        return result
