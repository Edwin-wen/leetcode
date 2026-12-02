# ============================================================================
# 2106. 摘水果 - 方法一：滑动窗口（双指针）
#
# 【算法思路】
# 1. 最优路线覆盖的位置必为一个连续区间 [l, r]（最多折返一次）。从 startPos 出发覆盖闭区间 [l, r] 所需的最小步数可统一写为：(r - l) + min(|startPos - l|, |startPos - r|)。
# 2. 固定右端点 r 时，将左端点 l 向右移动，所需最小步数单调非增，满足滑动窗口单调性。
# 3. 右指针 j 不断扩大窗口并累加水果数 s；当窗口 [fruits[i][0], fruits[j][0]] 所需最小步数超过 k 时，右移左指针 i 并减去 fruits[i][1]；每次窗口合法后更新答案最大值。
#
# 【图示推演】
# fruits = [[2,8], [6,3], [8,6]], startPos = 5, k = 4
#   j=0 (pos=2): 步数=(2-2)+min(3,3)=3 <= 4, s=8, ans=8
#   j=1 (pos=6): [2,6] 步数=4+min(3,1)=5 > 4 -> 移出 i=0 (s=3)
#                [6,6] 步数=0+1=1 <= 4, ans=8
#   j=2 (pos=8): [6,8] 步数=2+min(1,3)=3 <= 4, s=9 -> ans=9
#
# 【复杂度分析】
# 时间复杂度：O(n)，左右指针各最多遍历数组一次。
# 空间复杂度：O(1)，仅使用常数额外变量。
# ============================================================================

class Solution:
    def maxTotalFruits(self, fruits: list[list[int]], startPos: int, k: int) -> int:
        ans = i = s = 0
        for j, (pj, fj) in enumerate(fruits):
            # 右端水果加入当前窗口总和
            s += fj
            # 覆盖当前窗口的最小步数超过 k 时右移左指针 i
            while (
                i <= j
                and pj
                - fruits[i][0]
                + min(abs(startPos - fruits[i][0]), abs(startPos - fruits[j][0]))
                > k
            ):
                s -= fruits[i][1]
                i += 1
            # 更新最大可摘水果数
            ans = max(ans, s)
        return ans
