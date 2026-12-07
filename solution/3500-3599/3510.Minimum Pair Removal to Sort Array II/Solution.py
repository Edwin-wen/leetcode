# ============================================================================
# 3510. 移除最小数对使数组有序 II - 方法一：有序集合
# 【算法思路】
# 当 n <= 10^5 时不能每轮线性扫描。维护两个有序集合和一个逆序计数器：sl 按 (相邻和 s, 左下标 i) 排序以 O(log n) 取出最小且最左的相邻对；idx 维护当前所有存活下标以 O(log n) 定位前驱 h 与后继 j、k；inv 统计当前相邻逆序对（arr[u] > arr[v]）的数量，inv == 0 即有序。
# 每次弹出 sl 最小元素 (s, i) 并定位其存活右邻居 j：先扣除 (i, j) 原本可能贡献的逆序数；若 i 有左邻居 h，则先从 sl 移除旧对 (arr[h]+arr[i], h) 并更新逆序变化，再插入新对 (arr[h]+s, h)。
# 同理，若 j 有右邻居 k，则从 sl 移除旧对 (arr[j]+arr[k], j) 并更新逆序变化，再插入新对 (s+arr[k], i)；最后令 arr[i] = s 并从 idx 中删除 j，重复直到 inv == 0。
# 【图示推演】
# 以 nums = [5, 2, 3, 1] 为例：
#   初始：idx={0,1,2,3}, inv=2 (5>2, 3>1), sl={(4,2), (5,1), (7,0)}
#   第 1 轮：弹出 (4,2)，j=3 -> 3>1 故 inv=1；左邻 h=1(值2)：删 (5,1) 插 (6,1)；
#            arr[2]=4, 删 idx 中 3 -> idx={0,1,2}, sl={(6,1), (7,0)}, inv=1
#   第 2 轮：弹出 (6,1)，j=2 -> 2<4 inv 不变；左邻 h=0(值5)：5>2 减 inv=0，5<6 不加；
#            inv == 0 停止，返回 2。
# 【复杂度分析】
# 时间复杂度：O(n log n)，最多合并 n - 1 次，每次在有序集合中进行常数次增删与前驱后继查询。
# 空间复杂度：O(n)，用于存储两个有序集合 sl、idx 及数组 arr。
# ============================================================================

class Solution:
    def minimumPairRemoval(self, nums: list[int]) -> int:
        n = len(nums)
        # SortedList sl 维护 (相邻和, 左下标)，idx 维护存活下标列表
        sl = SortedList()
        idx = SortedList(range(n))
        inv = 0
        for i in range(n - 1):
            sl.add((nums[i] + nums[i + 1], i))
            if nums[i] > nums[i + 1]:
                inv += 1
        ans = 0
        while inv:
            ans += 1
            # 取出最小相邻对 (s, i) 并定位右邻居 j，更新 (i, j) 的逆序计数
            s, i = sl.pop(0)
            pos = idx.index(i)
            j = idx[pos + 1]
            if nums[i] > nums[j]:
                inv -= 1
            # 同步更新左邻居 h 与右邻居 k 的相邻对和逆序数 inv，最后移除 j
            if pos > 0:
                h = idx[pos - 1]
                if nums[h] > nums[i]:
                    inv -= 1
                sl.remove((nums[h] + nums[i], h))
                if nums[h] > s:
                    inv += 1
                sl.add((nums[h] + s, h))
            if pos + 2 < len(idx):
                k = idx[pos + 2]
                if nums[j] > nums[k]:
                    inv -= 1
                sl.remove((nums[j] + nums[k], j))
                if s > nums[k]:
                    inv += 1
                sl.add((s + nums[k], i))

            nums[i] = s
            idx.remove(j)
        return ans
