# ============================================================================
# 3013. 将数组分成最小总代价的子数组 II - 方法一：滑动窗口 + 双有序集合
# 【算法思路】
# 第一个子数组的首元素固定为 nums[0]，其余 k - 1 个子数组的首元素必须全部落在长度为 dist + 1 的连续滑动窗口内，问题转化为求所有长度为 dist + 1 的窗口中最小的 k - 1 个元素之和的最小值。
# 维护两个有序集合 l 与 r：l 保存当前窗口中最小的 k - 1 个元素及其总和 s（含 nums[0]），r 保存窗口内其余元素；窗口右移时删除滑出元素、插入新元素，再通过 l2r / r2l 平衡 l 的大小恰为 k - 1。
# 【图示推演】
# 以 nums = [1, 3, 2, 6, 4, 2], k = 3 (需再选 2 个), dist = 3 (窗口大小 4) 为例：
#   初始窗口 [3, 2, 6, 4]：l = {2, 3}, r = {4, 6}, s = 1 + 2 + 3 = 6
#   右移加入 2、移除 3 -> 窗口 [2, 6, 4, 2]：l = {2, 2}, r = {4, 6}, s = 1 + 2 + 2 = 5
# 所有窗口最小代价 ans = 5。
# 【复杂度分析】
# 时间复杂度 O(n log(dist))，每个元素进出有序集合常数次；空间复杂度 O(dist)。
# ============================================================================

class Solution:
    def minimumCost(self, nums: list[int], k: int, dist: int) -> int:
        def l2r():
            nonlocal s
            x = l.pop()
            s -= x
            r.add(x)

        def r2l():
            nonlocal s
            x = r.pop(0)
            l.add(x)
            s += x

        k -= 1
        s = sum(nums[: dist + 2])
        l = SortedList(nums[1 : dist + 2])
        r = SortedList()
        # 保持有序列表 l 仅保留当前窗口最小的 k 个元素
        while len(l) > k:
            l2r()
        ans = s
        for i in range(dist + 2, len(nums)):
            x = nums[i - dist - 1]
            # 从对应有序列表中移除滑出窗口的左端元素
            if x in l:
                l.remove(x)
                s -= x
            else:
                r.remove(x)
            y = nums[i]
            # 插入新元素并通过 l2r / r2l 维持 l 的大小为 k
            if y < l[-1]:
                l.add(y)
                s += y
            else:
                r.add(y)
            while len(l) < k:
                r2l()
            while len(l) > k:
                l2r()
            ans = min(ans, s)
        return ans
