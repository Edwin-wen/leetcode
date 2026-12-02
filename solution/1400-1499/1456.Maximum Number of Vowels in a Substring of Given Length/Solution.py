# ============================================================================
# 1456. 定长子串中元音的最大数目 - 方法一：定长滑动窗口
# 【算法思路】
# 先统计前 k 个字符中的元音个数 cnt 作为初始窗口答案 ans。
# 随后窗口每次右移一位：加入 s[i]（若为元音则 cnt 加 1），移出 s[i - k]（若为元音则 cnt 减 1），并用 cnt 更新最大值 ans。
# 【图示推演】
# s = 「abciiidef」, k = 3
# 初始窗口 「abc」: cnt = 1, ans = 1
# 滑入 'i' 滑出 'a' -> 「bci」: cnt = 1
# 滑入 'i' 滑出 'b' -> 「cii」: cnt = 2, ans = 2
# 滑入 'i' 滑出 'c' -> 「iii」: cnt = 3, ans = 3 -> 最终返回 3
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为字符串长度。
# ============================================================================

class Solution:
    def maxVowels(self, s: str, k: int) -> int:
        vowels = set("aeiou")
        # 统计初始长度为 k 的窗口内元音字母个数
        ans = cnt = sum(c in vowels for c in s[:k])
        for i in range(k, len(s)):
            # 滑动窗口：右端入窗加 1、左端出窗减 1，维护最大值
            cnt += int(s[i] in vowels) - int(s[i - k] in vowels)
            ans = max(ans, cnt)
        return ans
