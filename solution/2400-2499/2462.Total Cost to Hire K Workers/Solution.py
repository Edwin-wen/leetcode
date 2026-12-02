# ============================================================================
# 2462. 雇佣 K 位工人的总代价 - 方法一：优先队列（小根堆）
#
# 【算法思路】
# 若 candidates * 2 >= n，首尾候选区已覆盖全部工人，直接排序取最小的 k 个代价之和即可。
# 否则使用小根堆维护首尾各 candidates 名工人的 (代价, 下标)（代价相同时下标小者优先），并用双指针 l = candidates、r = n - candidates - 1 指向中间未入堆区间的左右边界。
# 进行 k 轮雇佣：每次弹出堆顶最小代价工人并累加代价；若中间仍有未入堆工人（l <= r），根据弹出工人的下标 i < l 判断其来自左侧还是右侧，从对应一侧补入一名新工人并移动指针。
#
# 【图示推演】
# 示例：costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4
# 初始左4人 [17,12,10,2] 与右4人 [2,11,20,8] 入堆，中间仅剩 l=r=4 (7)
# 第1轮: 弹出 (2, 3) (左侧) -> 补入 l=4 (7), l=5 > r=4
# 第2轮: 弹出 (2, 5) -> l>r 不再补入
# 第3轮: 弹出 (7, 4) -> 总代价 = 2 + 2 + 7 = 11
#
# 【复杂度分析】
# - 时间复杂度：O((k + candidates) log(candidates))（退化排序分支为 O(n log n)）。
# - 空间复杂度：O(candidates)，小根堆最多同时存储 2 * candidates 个元素。
# ============================================================================

class Solution:
    def totalCost(self, costs: list[int], k: int, candidates: int) -> int:
        n = len(costs)
        # 若首尾候选区重叠或覆盖全数组，直接排序取前 k 小之和
        if candidates * 2 >= n:
            return sum(sorted(costs)[:k])
        pq = []
        for i, c in enumerate(costs[:candidates]):
            heappush(pq, (c, i))
        for i in range(n - candidates, n):
            heappush(pq, (costs[i], i))
        heapify(pq)
        l, r = candidates, n - candidates - 1
        ans = 0
        # 执行 k 轮雇佣，每次弹出代价最小（同代价下标最小）的工人
        for _ in range(k):
            c, i = heappop(pq)
            ans += c
            if l > r:
                continue
            # 根据弹出下标 i < l 判断来源侧并从同侧补入新工人
            if i < l:
                heappush(pq, (costs[l], l))
                l += 1
            else:
                heappush(pq, (costs[r], r))
                r -= 1
        return ans
