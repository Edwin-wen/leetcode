# ============================================================================
# 3298. 统计重新排列后包含另一个字符串的子字符串数目 II - 方法一：滑动窗口
# 【算法思路】
# 本题与 3297 题意相同，但 word1 长度可达 10^6 且内存限制更紧，必须使用线性时间与 O(|Σ|) 空间的滑动窗口解法。
# 维护窗口内各字符频次 win 与未达标字符种数 need：右端扩张更新 need，当 need == 0 时尽量右移左边界 l 直至窗口不再覆盖 word2，此时 [0, l-1] 任一起点到当前右端均合法，累加 ans += l。
# 【图示推演】
# word1 = 「abcabc」, word2 = 「abc」 (need=3)
# r=2 ('c'): 覆盖 -> l 缩至 1 -> ans += 1 (「abc」)
# r=3 ('a'): 覆盖 -> l 缩至 2 -> ans += 2 (「abca」,「bca」)
# r=4 ('b'): 覆盖 -> l 缩至 3 -> ans += 3; r=5 ('c'): l 缩至 4 -> ans += 4; 总计 10
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n = len(word1)，m = len(word2)。
# 空间复杂度：O(|Σ|)，|Σ| = 26。
# ============================================================================

class Solution:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        if len(word1) < len(word2):
            return 0
        cnt = Counter(word2)
        # 初始化未满足频次要求的字符种数 need
        need = len(cnt)
        ans = l = 0
        win = Counter()
        for c in word1:
            win[c] += 1
            # 右端字符恰好达标时递减 need
            if win[c] == cnt[c]:
                need -= 1
            # 窗口覆盖 word2 时收缩左边界直至失效
            while need == 0:
                if win[word1[l]] == cnt[word1[l]]:
                    need += 1
                win[word1[l]] -= 1
                l += 1
            # 累加合法子串个数 l
            ans += l
        return ans
