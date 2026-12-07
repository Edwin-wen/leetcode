# ============================================================================
# 3763. 带阈值约束的最大总和 - 方法一：贪心 + 排序
#
# 【算法思路】
# 每一步 step 只能从未使用的下标中选择 threshold[i] <= step 的元素，且选完后 step 自增 1；为使总和最大，贪心策略是在每一步从当前所有已解锁的候选中取出最大值。
# 先将下标数组 idx 按 threshold[i] 升序排列，再维护一个有序集合或最大堆存储所有满足 threshold[idx[i]] <= step 的 nums[idx[i]]。
# 随着 step 从 1 递增，不断把新解锁的元素加入容器并弹出最大值累加到答案；一旦容器为空说明无法继续，直接结束循环。
#
# 【图示推演】
# 以 nums = [1, 10, 4, 2, 1, 6], threshold = [5, 1, 5, 5, 2, 2] 为例：
# 按阈值排序后的 (threshold, nums): (1,10), (2,1), (2,6), (5,1), (5,4), (5,2)
# step=1: 解锁 {10}       -> 取最大 10, ans=10, 剩余 {}
# step=2: 解锁 {1, 6}     -> 取最大 6,  ans=16, 剩余 {1}
# step=3: 无新解锁        -> 取最大 1,  ans=17, 剩余 {}
# step=4: 下一个阈值 5>4, 容器为空 -> 结束，返回 17。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序与每个元素入队/出队一次均需 O(n log n)。
# 空间复杂度：O(n)，用于存储下标数组与有序集合/优先队列。
# ============================================================================

class Solution:
    def maxSum(self, nums: list[int], threshold: list[int]) -> int:
        n = len(nums)
        # 将下标按对应阈值升序排列
        idx = sorted(range(n), key=lambda i: threshold[i])
        sl = SortedList()
        step = 1
        ans = i = 0
        while True:
            # 将所有阈值不超过当前步数的元素加入有序列表
            while i < n and threshold[idx[i]] <= step:
                sl.add(nums[idx[i]])
                i += 1
            if not sl:
                break
            # 弹出并累加当前已解锁元素中的最大值
            ans += sl.pop()
            step += 1
        return ans
