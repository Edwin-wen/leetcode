# ============================================================================
# 2653. 滑动子数组的美丽值 - 方法二：双优先队列（大小根堆） + 延迟删除
# 【算法思路】
# 只将窗口中的负数放入对偶堆 MedianFinder 中：大根堆 small 维护当前最小的至多 x 个负数，小根堆 large 维护其余负数。
# 借助延迟删除哈希表 delayed 与逻辑大小 smallSize/largeSize 处理滑出窗口的负数，并通过 prune 惰性清理堆顶已删除元素，通过 rebalance 维持 smallSize == min(总负数个数, x)。
# 每次查询时，若 smallSize == x 则 small 堆顶即为第 x 小的负数，否则返回 0。
# 【图示推演】
# nums = [1, -1, -3, -2, 3], k = 3, x = 2：
#   初始窗口 [1, -1, -3]: 仅插入负数 -> small=[-1, -3], large=[] -> smallSize=2 -> top=-1
#   滑入 -2 滑出 1: 插入 -2 -> small=[-2, -3], large=[-1] -> top=-2
#   滑入 3 滑出 -1: 标记 delayed[-1]=1 并清理 -> small=[-2, -3] -> top=-2
# 【复杂度分析】
# 时间复杂度：O(n log k)，每个元素至多入堆出堆常数次。
# 空间复杂度：O(k)，双堆与延迟删除表最多保存窗口内元素。
# ============================================================================

class MedianFinder:
    def __init__(self, x: int):
        self.x = x
        self.small = []
        self.large = []
        self.delayed = defaultdict(int)
        self.small_size = 0
        self.large_size = 0

    def add_num(self, num: int):
        # small 存相反数充当大根堆，维护窗口中最小的 x 个负数
        if self.small_size < self.x or num <= -self.small[0]:
            heappush(self.small, -num)
            self.small_size += 1
        else:
            heappush(self.large, num)
            self.large_size += 1
        self.rebalance()

    def find(self) -> float:
        return -self.small[0] if self.small_size == self.x else 0

    def remove_num(self, num: int):
        self.delayed[num] += 1
        if num <= -self.small[0]:
            self.small_size -= 1
            if num == -self.small[0]:
                self.prune(self.small)
        else:
            self.large_size -= 1
            if num == self.large[0]:
                self.prune(self.large)
        self.rebalance()

    def prune(self, pq: list[int]):
        sign = -1 if pq is self.small else 1
        # 惰性弹出堆顶已标记延迟删除的元素
        while pq and sign * pq[0] in self.delayed:
            self.delayed[sign * pq[0]] -= 1
            if self.delayed[sign * pq[0]] == 0:
                self.delayed.pop(sign * pq[0])
            heappop(pq)

    def rebalance(self):
        # 重平衡两堆大小，保持 small_size 尽量等于 x
        if self.small_size > self.x:
            heappush(self.large, -heappop(self.small))
            self.small_size -= 1
            self.large_size += 1
            self.prune(self.small)
        elif self.small_size < self.x and self.large_size > 0:
            heappush(self.small, -heappop(self.large))
            self.large_size -= 1
            self.small_size += 1
            self.prune(self.large)


class Solution:
    def getSubarrayBeauty(self, nums: list[int], k: int, x: int) -> list[int]:
        finder = MedianFinder(x)
        for i in range(k):
            if nums[i] < 0:
                finder.add_num(nums[i])
        ans = [finder.find()]
        for i in range(k, len(nums)):
            if nums[i] < 0:
                finder.add_num(nums[i])
            if nums[i - k] < 0:
                finder.remove_num(nums[i - k])
            ans.append(finder.find())
        return ans
