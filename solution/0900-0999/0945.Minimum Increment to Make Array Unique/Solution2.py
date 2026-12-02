# ============================================================================
# 945. 使数组唯一的最小增量 - 方法二：计数 + 贪心
# 【算法思路】
# 最终数组中最大元素不超过 m = max(nums) + n，可用计数数组 cnt 统计每个数值的出现次数。
# 从小到大遍历每个值 i（0 到 m - 2），若 cnt[i] > 1，则保留 1 个留在 i，将多余的 diff = cnt[i] - 1 个元素全部加 1 推给 i + 1，同时将操作次数 diff 累加到答案中。
# 【图示推演】
# 例：nums = [1, 2, 2]，cnt[1]=1，cnt[2]=2
# i=1：cnt[1]=1，无需移动
# i=2：diff=cnt[2]-1=1 -> cnt[3]+=1，ans+=1
# 最终各位置最多 1 个元素，返回 ans = 1。
# 【复杂度分析】
# 时间复杂度：O(m)，其中 m = max(nums) + n。空间复杂度：O(m)。
# ============================================================================

class Solution:
    def minIncrementForUnique(self, nums: list[int]) -> int:
        # 确定遍历值域上界并统计频次
        m = max(nums) + len(nums)
        cnt = Counter(nums)
        ans = 0
        for i in range(m - 1):
            # 将多余的 diff 个 i 推给 i + 1 并累加操作数
            if (diff := cnt[i] - 1) > 0:
                cnt[i + 1] += diff
                ans += diff
        return ans
