# ============================================================================
# 1960. 两个回文子字符串长度的最大乘积 - 方法一：Manacher 算法 + 前后缀最大值
#
# 【算法思路】
# 1. 题目要求找两个不重叠的奇数长度回文子串使其长度乘积最大，可枚举分割点 i，求 s[0..i-1] 中最长奇回文与 s[i..n-1] 中最长奇回文的乘积最大值。
# 2. 使用 Manacher 算法在 O(n) 时间内求出以每个位置 i 为中心的最长奇回文半径 hlen[i]（对应长度 2*hlen[i] + 1）。
# 3. 利用回文端点更新 prefix[i + hlen[i]] 和 suffix[i - hlen[i]]，再通过向内收缩（每次长度减 2）补全以每个位置为右/左端点的最长回文长度。
# 4. 最后分别做前缀最大值与后缀最大值，枚举分割点 i 计算 prefix[i-1] * suffix[i] 取最大。
#
# 【图示推演】
# 示例：s = 「ababbb」
#   Manacher 半径 hlen: [0, 1, 1, 0, 1, 0] -> 长度: [1, 3, 3, 1, 3, 1]
#   prefix (前 i 位最长奇回文): [1, 1, 3, 3, 3, 3]
#   suffix (后 i 位最长奇回文): [3, 3, 3, 3, 1, 1]
#   在分割点 i=3 处：prefix[2] * suffix[3] = 3 * 3 = 9
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为字符串 s 的长度，Manacher 算法与前后缀递推均为线性时间。
# 空间复杂度：O(n)，用于存储回文半径及前后缀最大值数组。
# ============================================================================

class Solution:
    def maxProduct(self, s: str) -> int:
        n = len(s)
        hlen = [0] * n
        center = right = 0

        for i in range(n):
            if i < right:
                # Manacher 算法：利用对称位置镜像值初始化回文半径
                hlen[i] = min(right - i, hlen[2 * center - i])
            while (
                0 <= i - 1 - hlen[i]
                and i + 1 + hlen[i] < len(s)
                and s[i - 1 - hlen[i]] == s[i + 1 + hlen[i]]
            ):
                hlen[i] += 1
            if right < i + hlen[i]:
                center, right = i, i + hlen[i]

        prefix = [0] * n
        suffix = [0] * n

        for i in range(n):
            # 记录以各位置为右/左端点的最长奇回文长度
            prefix[i + hlen[i]] = max(prefix[i + hlen[i]], 2 * hlen[i] + 1)
            suffix[i - hlen[i]] = max(suffix[i - hlen[i]], 2 * hlen[i] + 1)

        for i in range(1, n):
            # 回文向内收缩一层长度减 2，补全每个端点的最长奇回文
            prefix[~i] = max(prefix[~i], prefix[~i + 1] - 2)
            suffix[i] = max(suffix[i], suffix[i - 1] - 2)

        for i in range(1, n):
            # 递推前缀最大值与后缀最大值
            prefix[i] = max(prefix[i - 1], prefix[i])
            suffix[~i] = max(suffix[~i], suffix[~i + 1])

        # 枚举分割点，返回左右不重叠奇回文长度的最大乘积
        return max(prefix[i - 1] * suffix[i] for i in range(1, n))
