# ============================================================================
# 859. 亲密字符串 - 方法一：字符统计与差异计数
# 【算法思路】
# 两字符串长度必须相同且各字母出现频次完全一致，否则无论怎样交换 s 中的字符都无法变成 goal。
# 在频次相等的前提下统计对应下标字符不同的位置个数 diff：
# 1）若 diff == 2，交换这两处字符即可使两串完全相等；2）若 diff == 0，只有当字符串中存在至少一个出现次数大于 1 的字母时，才可交换两个相同字符保持串不变。
#
# 【图示推演】
# 示例 A: s = 「ab」, goal = 「ba」 ─> 频次相同, diff = 2 ─> 交换 0,1 得 「ba」 ─> true
# 示例 B: s = 「ab」, goal = 「ab」 ─> 频次相同, diff = 0, 最大频次=1 ─> 无法交换 ─> false
# 示例 C: s = 「aa」, goal = 「aa」 ─> 频次相同, diff = 0, 「a」 频次=2>1 ─> true
#
# 【复杂度分析】
# 时间复杂度：O(n + C)，n 为字符串长度，C = 26 为字符集大小。
# 空间复杂度：O(C)，用于记录两个字符串的字母频次数组。
# ============================================================================

class Solution:
    def buddyStrings(self, s: str, goal: str) -> bool:
        m, n = len(s), len(goal)
        if m != n:
            return False
        # Counter 对比两字符串字符频次是否完全一致
        cnt1, cnt2 = Counter(s), Counter(goal)
        if cnt1 != cnt2:
            return False
        diff = sum(s[i] != goal[i] for i in range(n))
        # 差异位为 2，或无差异且存在出现次数大于 1 的字符时返回 True
        return diff == 2 or (diff == 0 and any(v > 1 for v in cnt1.values()))
