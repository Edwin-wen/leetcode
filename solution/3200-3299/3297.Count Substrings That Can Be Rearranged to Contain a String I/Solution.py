# ============================================================================
# 3297. 统计重新排列后包含另一个字符串的子字符串数目 I - 方法一：滑动窗口
# 【算法思路】
# 子串重排后以 word2 为前缀，等价于子串中每种字符的出现次数均不少于 word2 中对应字符的出现次数。
# 使用滑动窗口维护窗口内各字符频次 win 及尚未达标的字符种数 need：右端扩张使某字符刚达标时 need 减一；当 need == 0 时不断右移左指针 l 直至窗口不再覆盖，此时所有以 [0, l-1] 为起点、当前右端为终点的共 l 个子串均合法，累加 ans += l。
# 【图示推演】
# word1 = 「bcca」, word2 = 「abc」 (cnt={a:1, b:1, c:1}, need=3)
# r=0 ('b'): win={b:1}, need=2 -> ans += 0
# r=1 ('c'): win={b:1,c:1}, need=1 -> ans += 0
# r=2 ('c'): win={b:1,c:2}, need=1 -> ans += 0
# r=3 ('a'): win={a:1,b:1,c:2}, need=0 -> 缩左端 l=0('b') 后 need=1, l=1 -> ans += 1
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n = len(word1)，m = len(word2)，左右指针各遍历 word1 一次。
# 空间复杂度：O(|Σ|)，|Σ| = 26 为小写字母表大小。
# ============================================================================

class Solution:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        if len(word1) < len(word2):
            return 0
        cnt = Counter(word2)
        # need 记录尚未满足频次要求的不同字符种数
        need = len(cnt)
        ans = l = 0
        win = Counter()
        for c in word1:
            win[c] += 1
            # 右端字符频次刚达标时将 need 减一
            if win[c] == cnt[c]:
                need -= 1
            # 窗口覆盖 word2 时持续右移左边界直至不满足
            while need == 0:
                if win[word1[l]] == cnt[word1[l]]:
                    need += 1
                win[word1[l]] -= 1
                l += 1
            # 累加当前右端点贡献的合法子串数量 l
            ans += l
        return ans
