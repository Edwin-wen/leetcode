# ============================================================================
# 4028. 得到旋转回文字符串的最少操作次数 II - 方法一：FFT
# 【算法思路】
# 左旋 k 次后，回文配对 (i, n-1-i) 在原串中的下标之和模 n 恒等于 c = (2k + n - 1) % n，一对字母的递增代价为环上较短弧长 min(d, 26-d)。
# 将代价函数在 Z/26Z 上做离散傅里叶变换展开：对每个频率 t，把字符映射为相位 e^(2*pi*i*t*x/26)，通过 FFT 圆周卷积一次性求出所有下标和 c 对应的配对总代价。
# 利用代价函数的偶对称性仅需计算 t = 0..13 共 14 个频率，卷积结果除以 52（每对计两次且含 DFT 因子 26）后四舍五入，再枚举 k 取 k + d 的最小值。
# 【图示推演】
# 示例 s = 「abc」(n=3)：
#   k=0 -> c = (0+2)%3 = 2，原串配对 (0,2)='a','c' -> 弧长 2，总代价 0+2 = 2
#   k=1 -> c = (2+2)%3 = 1，原串配对 (0,1)='a','b' -> 弧长 1，总代价 1+1 = 2
#   k=2 -> c = (4+2)%3 = 0，原串配对 (1,2)='b','c' -> 弧长 1，总代价 2+1 = 3
#   FFT 一次性算出所有 c 的配对总弧长 dp[c]/52，取 min(k + d) = 2
# 【复杂度分析】
# 时间复杂度：O(n log n)，固定 14 个频率，每次执行长度为 2^k (>= 2n) 的 FFT。
# 空间复杂度：O(n)，用于存储 FFT 复数数组与代价数组 dp。
# ============================================================================

import numpy as np


class Solution:
    def minOperations(self, s: str) -> int:
        n = len(s)

        size = 1
        while size < 2 * n:
            size <<= 1

        nums = np.array([ord(c) - ord('a') for c in s], dtype=np.int64)

        cost = np.zeros(26)

        # 预计算字母环较短弧长代价函数的 26 点 DFT 系数
        for t in range(26):
            for z in range(26):
                cost[t] += min(z, 26 - z) * math.cos(2 * math.pi * t * z / 26)

        dp = np.zeros(n)

        # 利用偶函数共轭对称性，仅对 t = 0..13 做 FFT 圆周卷积
        for t in range(14):
            theta = 2 * math.pi * t / 26

            a = np.exp(1j * theta * nums)
            a = np.pad(a, (0, size - n))

            b = np.conj(a)

            fa = np.fft.fft(a)
            fb = np.fft.fft(b)

            conv = np.fft.ifft(fa * fb).real

            mult = 1 if t == 0 or t == 13 else 2

            # 将线性卷积前后两半折叠为模 n 的圆周卷积并按频率权重累加
            dp += mult * cost[t] * (conv[:n] + conv[n : 2 * n])

        ans = inf

        for k in range(n):
            # 枚举左旋次数 k，对应下标和 c 的递增代价为 round(dp[c] / 52)
            c = (2 * k + n - 1) % n
            d = round(dp[c] / 52)

            ans = min(ans, k + d)

        return ans
