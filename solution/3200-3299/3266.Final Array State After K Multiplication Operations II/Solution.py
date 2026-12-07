# ============================================================================
# 3266. K 次乘运算后的最终数组 II - 方法一：优先队列（小根堆）+ 模拟
# 【算法思路】
# 特判 multiplier == 1 时直接返回原数组。否则设 m = max(nums)，先用小根堆模拟操作直到 k 耗尽或堆顶元素 >= m（此阶段所有值不超过 m * multiplier <= 10^15，不溢出 64 位整数）。
# 当所有元素均 >= m 后，每次将最小元素乘以 multiplier 都会使其成为新的最大元素，因此剩余 k 次操作将严格按当前有序顺序循环分配：前 k % n 个最小元素各乘 k / n + 1 次，其余各乘 k / n 次，使用快速幂取模即可。
# 【图示推演】
# 以 nums = [2, 1, 3], k = 5, multiplier = 2 为例，m = 3：
# 阶段一（模拟至全 >= 3）：1->2 (k=4), 2->4 (k=3), 2->4 (k=2)，此时堆有序为 [(3,2), (4,0), (4,1)]
# 阶段二（剩余 k=2, n=3）：k//n = 0, k%n = 2
# 前 2 个元素 (3,2) 与 (4,0) 各多乘 1 次得 6 与 8，第 3 个 (4,1) 乘 0 次得 4。
# 【复杂度分析】
# 时间复杂度 O(n log n log M + n log k)，空间复杂度 O(n)，其中 M = max(nums)。
# ============================================================================

class Solution:
    def getFinalState(self, nums: list[int], k: int, multiplier: int) -> list[int]:
        if multiplier == 1:
            return nums
        pq = [(x, i) for i, x in enumerate(nums)]
        heapify(pq)
        m = max(nums)
        # 模拟小根堆操作直到所有元素不小于 m 或 k 耗尽
        while k and pq[0][0] < m:
            x, i = heappop(pq)
            heappush(pq, (x * multiplier, i))
            k -= 1
        n = len(nums)
        mod = 10**9 + 7
        # 将堆中剩余元素排序，确定剩余 k 次操作的循环分配顺序
        pq.sort()
        for i, (x, j) in enumerate(pq):
            # 前 k % n 个元素乘 k // n + 1 次，其余乘 k // n 次并取模
            nums[j] = x * pow(multiplier, k // n + int(i < k % n), mod) % mod
        return nums
