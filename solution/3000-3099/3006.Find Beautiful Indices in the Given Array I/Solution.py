# ============================================================================
# 3006. 找出数组中的美丽下标 I - 方法一：KMP 字符串匹配 + 双指针/二分查找
# 【算法思路】
# 先分别对模式串 a 和 b 构造前缀函数（LPS 数组），用 KMP 算法在线性时间内找出 a、b 在 s 中所有按升序排列的起始出现下标列表。
# 由于两份下标列表均单调递增，对每个 a 的出现位置 i，只需通过双指针推进或二分查找在 b 的下标列表中定位距离 i 不超过 k 的最近位置 j，若 |j - i| <= k 则收集 i。
# 【图示推演】
# 以 s = 「isawsquirrelnearmysquirrelhouseohmy」, a = 「my」, b = 「squirrel」, k = 15 为例：
#   1. KMP 匹配 a 得到有序下标：[16, 33]
#   2. KMP 匹配 b 得到有序下标：[4, 18]
#   3. 逐一匹配：i=16 匹配 j=4 (|16-4|=12 <= 15) 命中；i=33 匹配 j=18 (|33-18|=15 <= 15) 命中
# 最终返回美丽下标 [16, 33]。
# 【复杂度分析】
# 时间复杂度 O(n + m1 + m2)（双指针）或 O(n log n + m1 + m2)（二分），空间复杂度 O(n + m1 + m2)。
# ============================================================================

class Solution:
    def beautifulIndices(self, s: str, a: str, b: str, k: int) -> list[int]:
        # 构建模式串的 KMP 前缀函数
        def build_prefix_function(pattern):
            prefix_function = [0] * len(pattern)
            j = 0
            for i in range(1, len(pattern)):
                while j > 0 and pattern[i] != pattern[j]:
                    j = prefix_function[j - 1]
                if pattern[i] == pattern[j]:
                    j += 1
                prefix_function[i] = j
            return prefix_function

        def kmp_search(pattern, text, prefix_function):
            occurrences = []
            j = 0
            for i in range(len(text)):
                while j > 0 and text[i] != pattern[j]:
                    j = prefix_function[j - 1]
                if text[i] == pattern[j]:
                    j += 1
                if j == len(pattern):
                    occurrences.append(i - j + 1)
                    j = prefix_function[j - 1]
            return occurrences

        prefix_a = build_prefix_function(a)
        prefix_b = build_prefix_function(b)

        # 分别用 KMP 求出 a 和 b 在 s 中的有序出现位置列表
        resa = kmp_search(a, s, prefix_a)
        resb = kmp_search(b, s, prefix_b)

        res = []
        i = 0
        j = 0
        # 双指针推进 j 逼近当前 resa[i]，若距离不超过 k 则收录
        while i < len(resa):
            while j < len(resb):
                if abs(resb[j] - resa[i]) <= k:
                    res.append(resa[i])
                    break
                elif j + 1 < len(resb) and abs(resb[j + 1] - resa[i]) < abs(
                    resb[j] - resa[i]
                ):
                    j += 1
                else:
                    break
            i += 1
        return res
