# ============================================================================
# 4093. 至多 K 次数字重排后的最大和 - 方法一：贪心
# 【算法思路】
# 对每个元素 nums[i]，将其十进制各位数字从大到小重新排列即可得到单次操作能达到的最大值 t[i]，增量 t[i] - nums[i] 非负且各元素之间互不影响。
# 将所有下标按增量 t[i] - nums[i] 降序排序，贪心选择前 k 个下标替换为 t[i]，其余下标保留原值并求和。
# 【图示推演】
# 以 nums = [102, 90, 14], k = 2 为例：
# 重排最大值 t = [210, 90, 41]，增量 diff = [108, 0, 27]
# 按增量降序排序下标：[0 (diff=108), 2 (diff=27), 1 (diff=0)]
# 前 k=2 个取重排值：210 + 41 + 90 = 341
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个数位重排为常数时间。
# 空间复杂度：O(n)，用于存储重排后的数组 t 和下标数组 ids。
# ============================================================================

class Solution:
    def maximizeSum(self, nums: list[int], k: int) -> int:
        def f(x: int) -> int:
            cnt = [0] * 10
            while x:
                x, v = divmod(x, 10)
                cnt[v] += 1
            y = 0
            # 从 9 到 0 依次拼接数字得到最大重排结果
            for i in range(9, -1, -1):
                for _ in range(cnt[i]):
                    y = y * 10 + i
            return y

        n = len(nums)
        t = [f(x) for x in nums]
        ids = list(range(n))
        # 按重排增量 t[i] - nums[i] 降序排序下标
        ids.sort(key=lambda i: t[i] - nums[i], reverse=True)
        # 前 k 个取重排值、其余取原值并求和
        return sum(t[ids[i]] if i < k else nums[ids[i]] for i in range(n))
