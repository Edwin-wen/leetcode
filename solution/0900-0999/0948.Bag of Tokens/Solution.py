# ============================================================================
# 948. 令牌放置 - 方法一：贪心 + 排序 + 双指针
# 【算法思路】
# 为了获得最大分数，应尽可能用最小的能量换取分数（朝上翻最小令牌），在能量不足且当前分数大于 0 时，用 1 分换取最大的能量（朝下翻最大令牌）。
# 先将 tokens 升序排序，用左指针 i 指向最小令牌、右指针 j 指向最大令牌。若 power >= tokens[i] 则买分并更新历史最大分数 ans；否则若 score > 0 则卖分换取 tokens[j] 的能量；否则无法继续操作，直接退出循环。
# 【图示推演】
# 例：tokens = [100, 200, 300, 400]，power = 200
# i=0(100) <= 200：买分 -> power=100, score=1, ans=1, i=1
# i=1(200) > 100 且 score>0：卖分换 j=3(400) -> power=500, score=0, j=2
# i=1(200) <= 500：买分 -> power=300, score=1, ans=1, i=2
# i=2(300) <= 300：买分 -> power=0, score=2, ans=2, i=3 -> 结束返回 2。
# 【复杂度分析】
# 时间复杂度：O(n log n)，瓶颈在于排序。空间复杂度：O(log n)，为排序栈空间。
# ============================================================================

class Solution:
    def bagOfTokensScore(self, tokens: list[int], power: int) -> int:
        # 升序排序，便于双指针贪心
        tokens.sort()
        ans = score = 0
        i, j = 0, len(tokens) - 1
        while i <= j:
            if power >= tokens[i]:
                # 能量足够则朝上翻最小令牌得分，并更新答案峰值
                power -= tokens[i]
                score, i = score + 1, i + 1
                ans = max(ans, score)
            elif score:
                # 能量不足但有分数则朝下翻最大令牌补充能量
                power += tokens[j]
                score, j = score - 1, j - 1
            else:
                break
        return ans
