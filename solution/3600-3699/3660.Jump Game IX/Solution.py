# ============================================================================
# 3660. 跳跃游戏 IX - 方法一：动态规划
# 【算法思路】
# 向左只能跳到更大的数，因此从位置 i 向左最多能抬升到前缀最大值 preMax[i]；向右只能跳到更小的数，因此能否跨越 i 到达右侧取决于 preMax[i] 是否严格大于右侧后缀最小值 sufMin。
# 先预处理前缀最大值数组 preMax，再从右到左扫描维护 sufMin：若 preMax[i] > sufMin，说明 i 可先跳到 preMax[i] 再跳到右侧 sufMin 从而与 i + 1 连通，故 ans[i] = ans[i + 1]；否则无法跨越，ans[i] = preMax[i]。
# 【图示推演】
# 示例 nums = [2, 3, 1]：
#   preMax = [2, 3, 3]
#   倒序扫描：i=2: preMax[2]=3 <= inf -> ans[2]=3, sufMin=1
#            i=1: preMax[1]=3 > 1 -> ans[1]=ans[2]=3, sufMin=1
#            i=0: preMax[0]=2 > 1 -> ans[0]=ans[1]=3 -> 返回 [3, 3, 3]
# 【复杂度分析】
# 时间复杂度：O(n)，正反各扫描一次；空间复杂度：O(n)，用于存储前缀最大值数组。
# ============================================================================

class Solution:
    def maxValue(self, nums: list[int]) -> list[int]:
        n = len(nums)
        ans = [0] * n
        pre_max = [nums[0]] * n
        for i in range(1, n):
            # 预处理前缀最大值 pre_max[i]
            pre_max[i] = max(pre_max[i - 1], nums[i])
        suf_min = inf
        for i in range(n - 1, -1, -1):
            # 若 pre_max[i] > suf_min 则可连通右侧取 ans[i+1]，否则为 pre_max[i]
            ans[i] = ans[i + 1] if pre_max[i] > suf_min else pre_max[i]
            suf_min = min(suf_min, nums[i])
        return ans
