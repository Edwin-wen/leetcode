# ============================================================================
# 3302. 字典序最小的合法序列 - 方法一：贪心 + 双指针
# 【算法思路】
# 要使选出的下标序列字典序最小，应从左到右尽可能早地选出下标。关键在于当前字符失配时，能否消耗唯一的修改机会。
# 先从右向左双指针预处理后缀数组 suf[i]，表示 word1[i..] 最多能匹配到的 word2 后缀起始下标（即 word2[suf[i]..] 是 word1[i..] 的子序列）。再从左向右扫描 word1：若 word1[i] == word2[j] 则直接选中；否则若尚未修改且 suf[i+1] <= j+1，说明修改当前位后剩余后缀仍能完全匹配，立即消耗修改机会并选中 i。
# 【图示推演】
# word1 = 「bacdc」, word2 = 「abc」 (m=5, n=3)
# 从右往左求 suf: suf[5]=3, suf[4]=2('c'), suf[3]=2, suf[2]=2, suf[1]=2, suf[0]=2
# 从左往右贪心: i=0('b'!=a): suf[1]=2 > 1 不能改; i=1('a'==a): 选 1, j=1
#   i=2('c'!=b): 未改且 suf[3]=2 <= 2 -> 改并选 2, changed=true, j=2
#   i=4('c'==c): 选 4, j=3 == n -> 返回 [1, 2, 4]
# 【复杂度分析】
# 时间复杂度：O(m + n)，其中 m = len(word1)，n = len(word2)，正反各遍历一次。
# 空间复杂度：O(m)（或 O(n)），用于存储后缀匹配信息。
# ============================================================================

class Solution:
    def validSequence(self, word1: str, word2: str) -> list[int]:
        m, n = len(word1), len(word2)
        suf = [0] * (m + 1)
        suf[m] = n
        j = n - 1
        # 从右向左预处理 suf[i]，表示 word2[suf[i]:] 是 word1[i:] 的子序列
        for i in range(m - 1, -1, -1):
            if j >= 0 and word1[i] == word2[j]:
                j -= 1
            suf[i] = j + 1

        ans = []
        changed = False
        j = 0
        for i, c in enumerate(word1):
            # 当前字符匹配，或尚未修改且右侧后缀足够匹配剩余部分时选中 i
            if c == word2[j] or (not changed and suf[i + 1] <= j + 1):
                if c != word2[j]:
                    changed = True
                ans.append(i)
                j += 1
                # 匹配完 word2 全部字符即返回答案
                if j == n:
                    return ans
        return []
