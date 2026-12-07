# ============================================================================
# 3042. 统计前后缀下标对 I - 方法一：枚举
#
# 【算法思路】
# 由于数组长度 n <= 50 且单个字符串长度不超过 10，直接双重循环枚举所有满足 i < j 的下标对。
# 对每对 (words[i], words[j])，判断 words[i] 是否同时为 words[j] 的前缀和后缀，
# 若是则将计数加一。
#
# 【图示推演】
# 以 words = [「a」, 「aba」, 「ababa」, 「aa」] 为例：
#   i=0 (「a」)  vs j=1,2,3 -> 均同时为前缀和后缀 (+3)
#   i=1 (「aba」) vs j=2 (「ababa」) -> 匹配 (+1)；vs j=3 (「aa」) -> 不匹配
#   i=2 (「ababa」) vs j=3 (「aa」) -> 不匹配
# 最终返回 4。
#
# 【复杂度分析】
# 时间复杂度：O(n^2 * m)，其中 n 为数组长度，m 为字符串最大长度。
# 空间复杂度：O(1)，仅使用常数额外空间。
# ============================================================================

class Solution:
    def countPrefixSuffixPairs(self, words: list[str]) -> int:
        ans = 0
        # 枚举所有满足 i < j 的字符串对
        for i, s in enumerate(words):
            for t in words[i + 1 :]:
                # 检查 s 是否同时为 t 的前缀和后缀并累加
                ans += t.endswith(s) and t.startswith(s)
        return ans
