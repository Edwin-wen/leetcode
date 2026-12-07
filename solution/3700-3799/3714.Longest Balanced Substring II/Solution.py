# ============================================================================
# 3714. 最长的平衡子串 II - 方法一：枚举 + 前缀和 + 哈希表
#
# 【算法思路】
# 1. 字符串仅含 'a'、'b'、'c' 三种字符，平衡子串按包含的字符种类数可分为三种情况，分别求解取最大值。
# 2. 仅含 1 种字符（calc1）：双指针求最长连续相同字符段。仅含 2 种字符（calc2）：枚举允许的字符对 (a, b)，在不含第三种字符的连续段内，用前缀差 d = cnt[a] - cnt[b] 配合哈希表记录首次出现位置，相同 d 之间即为平衡子串。
# 3. 包含 3 种字符（calc3）：用二维前缀差 (cnt[a] - cnt[b], cnt[b] - cnt[c]) 配合哈希表记录首次出现位置，相同二维差值之间三种字符增量相等，即为平衡子串。
#
# 【图示推演】
# 示例: s = 「abbac」
#   calc1(单字符): 「bb」 -> 长度 2
#   calc2(双字符 'a','b'): 连续段 「abba」, d 变化: 0(-1)->1(0)->0(1)->-1(2)->0(3)
#     d=0 在 3 与 -1 处相同 -> 长度 3 - (-1) = 4
#   calc3(三字符): (a-b, b-c) 无更长匹配 -> 最终返回 max(2, 4, 3) = 4
#
# 【复杂度分析】
# 时间复杂度：O(n)，calc1、三次 calc2 与 calc3 各线性扫描一次字符串。
# 空间复杂度：O(n)，哈希表最多存储 O(n) 个前缀差状态。
# ============================================================================

class Solution:
    def longestBalanced(self, s: str) -> int:
        # 情况 1：统计仅包含单一字符的最长连续子串
        def calc1(s: str) -> int:
            res = 0
            i, n = 0, len(s)
            while i < n:
                j = i + 1
                while j < n and s[j] == s[i]:
                    j += 1
                res = max(res, j - i)
                i = j
            return res

        # 情况 2：在仅含字符 a、b 的连续段内，用前缀差 + 哈希表求最长平衡子串
        def calc2(s: str, a: str, b: str) -> int:
            res = 0
            i, n = 0, len(s)
            while i < n:
                while i < n and s[i] not in (a, b):
                    i += 1
                pos = {0: i - 1}
                d = 0
                while i < n and s[i] in (a, b):
                    d += 1 if s[i] == a else -1
                    if d in pos:
                        res = max(res, i - pos[d])
                    else:
                        pos[d] = i
                    i += 1
            return res

        # 情况 3：用二维前缀差 (cnt[a]-cnt[b], cnt[b]-cnt[c]) 求含三种字符的最长平衡子串
        def calc3(s: str) -> int:
            pos = {(0, 0): -1}
            cnt = Counter()
            res = 0
            for i, c in enumerate(s):
                cnt[c] += 1
                k = (cnt["a"] - cnt["b"], cnt["b"] - cnt["c"])
                if k in pos:
                    res = max(res, i - pos[k])
                else:
                    pos[k] = i
            return res

        x = calc1(s)
        y = max(calc2(s, "a", "b"), calc2(s, "b", "c"), calc2(s, "a", "c"))
        z = calc3(s)
        return max(x, y, z)
