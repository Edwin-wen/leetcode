# ============================================================================
# 953. 验证外星语词典 - 方法一：外星字母序映射校验
# 【算法思路】
# 先将外星字母表 order 映射为每个小写字母对应的秩（下标 0~25）。
# 按列（第 i 个字符位置）从左到右扫描所有单词，较短单词在该位视为 -1（最小）。若某列出现前一个单词的字符秩大于当前单词，说明逆序直接返回 false；若某列所有相邻单词均严格递增（valid 为 true），则后续列无需再比较，直接返回 true。
# 【图示推演】
# 例：words = [「word」, 「world」, 「row」]，order = 「world...」
# order 映射：w->0, o->1, r->2, l->3, d->4
# 比较 「word」 与 「world」：前 3 位相同，第 4 位 d(4) > l(3)
# 出现逆序，直接返回 false。
# 【复杂度分析】
# 时间复杂度：O(n * L)，n 为单词数、L 为单词最大长度。空间复杂度：O(1)，仅需长度为 26 的映射表。
# ============================================================================

class Solution:
    def isAlienSorted(self, words: list[str], order: str) -> bool:
        # 构建外星字母到顺序下标的字典映射
        m = {c: i for i, c in enumerate(order)}
        for i in range(20):
            prev = -1
            valid = True
            for x in words:
                # 按列比较，较短单词在越界位视为 -1
                curr = -1 if i >= len(x) else m[x[i]]
                # 若出现逆序返回 False，若整列严格递增则直接返回 True
                if prev > curr:
                    return False
                if prev == curr:
                    valid = False
                prev = curr
            if valid:
                return True
        return True
