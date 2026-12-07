# ============================================================================
# 3213. 最小代价构造字符串 - 方法一：字符串哈希 + 动态规划 + 枚举长度
# 【算法思路】
# 设 f[i] 表示构造 target 前 i 个字符的最小代价，初始 f[0] = 0，其余为无穷大。
# 由于所有单词长度总和 L <= 5*10^4，不同的单词长度种类至多 O(sqrt(L)) 种。
# 预处理 target 的多项式前缀哈希以及「单词哈希值 -> 最小代价」映射表，DP 时对每个位置 i 仅枚举有序去重后的单词长度 j，O(1) 查询 target[i-j+1..i] 的哈希值并执行转移 f[i] = min(f[i], f[i-j] + d[hash])。
# 【图示推演】
# 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
# 去重长度集合 ss = {1, 2, 3}，初始 f[0] = 0
# i=3: 枚举 j=3, 「abc」命中 -> f[3] = f[0] + 1 = 1
# i=4: 枚举 j=1, 「d」命中 -> f[4] = f[3] + 1 = 2
# i=6: 枚举 j=2, 「ef」命中 -> f[6] = f[4] + 5 = 7
# 【复杂度分析】
# 时间复杂度 O(n * sqrt(L))，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
# ============================================================================

class Solution:
    def minimumCost(self, target: str, words: list[str], costs: list[int]) -> int:
        base, mod = 13331, 998244353
        n = len(target)
        h = [0] * (n + 1)
        p = [1] * (n + 1)
        for i, c in enumerate(target, 1):
            # 预处理 target 的前缀哈希 h 与进制幂次 p
            h[i] = (h[i - 1] * base + ord(c)) % mod
            p[i] = (p[i - 1] * base) % mod
        f = [0] + [inf] * n
        # 收集并排序所有不同的单词长度，种类不超过 O(sqrt(L))
        ss = sorted(set(map(len, words)))
        d = defaultdict(lambda: inf)
        min = lambda a, b: a if a < b else b
        for w, c in zip(words, costs):
            x = 0
            for ch in w:
                x = (x * base + ord(ch)) % mod
            d[x] = min(d[x], c)
        for i in range(1, n + 1):
            for j in ss:
                if j > i:
                    break
                # O(1) 计算 target[i-j..i) 的子串哈希并转移 f[i]
                x = (h[i] - h[i - j] * p[j]) % mod
                f[i] = min(f[i], f[i - j] + d[x])
        return f[n] if f[n] < inf else -1
