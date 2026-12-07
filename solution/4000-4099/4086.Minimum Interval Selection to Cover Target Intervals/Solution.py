# ============================================================================
# 4086. 覆盖目标区间的最少区间 - 方法一：排序 + 贪心
# 【算法思路】
# 将可用区间与目标区间均按左端点升序排序，维护当前已覆盖到的最右端点 cur 和可用区间扫描指针 i。
# 依次处理目标区间 [l, r]：只要 cur < r，当前下一个必须被覆盖的点为 uncover = max(l, cur)；在所有左端点 <= uncover 的可用区间中贪心选取右端点最大者 nxt 推进 cur，若 nxt < uncover 或 nxt == cur 则无法覆盖返回 -1。
# 【图示推演】
# available = [[1,4],[1,7],[3,9],[5,10],[10,15]], target = [[1,3],[2,5],[7,8],[10,13]...]
# 目标 [1,3]: uncover=1 -> 左端<=1 的最大右端 nxt=7, cur=7, ans=1 (同时覆盖 [2,5])
# 目标 [7,8]: uncover=7 -> 左端<=7 的最大右端 nxt=10, cur=10, ans=2
# 目标 [10,15]: uncover=10 -> 左端<=10 的最大右端 nxt=15, cur=15, ans=3
# 【复杂度分析】
# 时间复杂度：O(n log n + m log m)，排序后双指针线性扫描，n、m 分别为两类区间数量。
# 空间复杂度：O(log n + log m)，为排序所需的栈空间。
# ============================================================================

class Solution:
    def minSelection(
        self, availableIntervals: list[list[int]], targetIntervals: list[list[int]]
    ) -> int:
        # 按左端点升序排序可用区间与目标区间
        availableIntervals.sort(key=lambda x: x[0])
        targetIntervals.sort(key=lambda x: x[0])
        ans = cur = 0
        i = 0
        for l, r in targetIntervals:
            while cur < r:
                # 确定下一个必须被覆盖的点 uncover
                uncover = max(l, cur)
                nxt = cur
                while (
                    i < len(availableIntervals) and availableIntervals[i][0] <= uncover
                ):
                    # 在左端点不超过 uncover 的区间中贪心取最大右端点
                    nxt = max(nxt, availableIntervals[i][1])
                    i += 1
                if nxt < uncover or nxt == cur:
                    return -1
                cur = nxt
                ans += 1
        return ans
