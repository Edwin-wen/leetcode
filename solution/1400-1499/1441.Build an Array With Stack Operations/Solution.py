# ============================================================================
# 1441. 用栈操作构建数组 - 方法一：模拟
# 【算法思路】
# 整数流严格按 1, 2, ..., n 递增，且 target 也严格递增。用 cur 表示下一个从流中读入的整数（初始为 1）。
# 遍历 target 中的每个目标值 x：对所有满足 cur < x 的缺失数字，必须先 Push 再 Pop；遇到 cur == x 时只需 Push 保留，然后 cur 加 1。
# 【图示推演】
# target = [1, 3], n = 3, 初始 cur = 1
# x = 1: cur == 1 -> Push 1, cur = 2
# x = 3: cur = 2 < 3 -> Push 2, Pop 2, cur = 3
#        cur == 3 -> Push 3, cur = 4 -> 结束，返回 [「Push」,「Push」,「Pop」,「Push」]
# 【复杂度分析】
# 时间复杂度 O(target[-1]) <= O(n)，空间复杂度 O(1)（不计返回值空间）。
# ============================================================================

class Solution:
    def buildArray(self, target: list[int], n: int) -> list[str]:
        ans = []
        cur = 1
        for x in target:
            # 跳过不在 target 中的数字：Push 后立刻 Pop
            while cur < x:
                ans.extend(["Push", "Pop"])
                cur += 1
            # 将目标数字 x 压栈保留
            ans.append("Push")
            cur += 1
        return ans
