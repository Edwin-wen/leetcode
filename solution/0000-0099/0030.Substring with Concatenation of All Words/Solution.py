# ============================================================================
# 30. 串联所有单词的子串 - 方法一：哈希表 + 滑动窗口
#
# 【算法思路】
# 设 words 共有 n 个单词且每个长度均为 k，串联子串总长固定为 n * k。
# 由于每次只能整词移动步长 k，所有窗口起点按模 k 分成互不干扰的 k 组（余数 i = 0..k-1）。
# 对每组从 l = r = i 开始滑动窗口：右端每次读入一个长为 k 的词 t；若 t 不在目标频次表 cnt 中则整窗清零重置；若某词窗口计数超出目标频次，则不断右移左边界 l 弹出多余单词；当窗口宽度恰好为 n * k 时记录起点 l。
#
# 【图示推演】
# s = 「barfoothefoobarman」, words = [「foo」,「bar」] (n=2, k=3, cnt={foo:1, bar:1})
#   余数 i = 0 (按步长 3 切词: bar | foo | the | foo | bar | man):
#   r=0..3 「bar」: cnt1={bar:1}
#   r=3..6 「foo」: cnt1={bar:1, foo:1}, 窗宽 r-l=6 == n*k -> 记录 l=0
#   r=6..9 「the」: 不在 cnt 中 -> 清空 cnt1, l 跳至 r=9
#   r=9..15 「foo」「bar」: 依次入窗, 窗宽再次达 6 -> 记录 l=9
#
# 【复杂度分析】
# 时间复杂度：O(m * k)，共有 k 组滑动窗口，每组扫描 O(m ╱ k) 个单词，每次单词哈希操作均摊 O(k)。
# 空间复杂度：O(n * k)，哈希表最多存放 words 中的 n 个长度为 k 的单词。
# ============================================================================

class Solution:
    def findSubstring(self, s: str, words: list[str]) -> list[int]:
        # 使用 Counter 统计 words 中各单词所需次数
        cnt = Counter(words)
        m, n = len(s), len(words)
        k = len(words[0])
        ans = []
        # 按偏移量 i 划分 k 个对齐分组分别滑动窗口
        for i in range(k):
            l = r = i
            cnt1 = Counter()
            while r + k <= m:
                t = s[r : r + k]
                r += k
                # 遇非法词立即清空窗口并把左指针跳到 r
                if cnt[t] == 0:
                    l = r
                    cnt1.clear()
                    continue
                cnt1[t] += 1
                # 若新加入的词 t 超过目标次数，收缩左边界直至次数合规
                while cnt1[t] > cnt[t]:
                    rem = s[l : l + k]
                    l += k
                    cnt1[rem] -= 1
                # 窗口宽度恰好容纳 n 个单词且无词超标，收集左端点 l
                if r - l == n * k:
                    ans.append(l)
        return ans
