# ============================================================================
# 852. 山脉数组的峰顶索引 - 方法一：二分查找
# 【算法思路】
# 山脉数组先严格递增后严格递减，且峰顶不会在两端点 0 或 n - 1，因此可在区间 [1, n - 2] 内二分查找。
# 比较 arr[mid] 与 arr[mid + 1]：若 arr[mid] > arr[mid + 1]，说明 mid 位于下坡段或就是峰顶，将右边界收缩为 right = mid；否则处于上坡段，峰顶必在右侧，令 left = mid + 1。
# 当 left 与 right 重合时，即为唯一的峰顶下标。
#
# 【图示推演】
# arr = [0, 10, 5, 2], n = 4, 初始 left = 1, right = 2
# 轮次 1: mid = (1+2)/2 = 1, arr[1]=10 > arr[2]=5 ─> 下坡/峰顶, right = 1
# 循环结束: left == right == 1, 返回峰顶下标 1
#
# 【复杂度分析】
# 时间复杂度：O(log n)，每次二分将搜索区间折半。
# 空间复杂度：O(1)，只使用常数个指针变量。
# ============================================================================

class Solution:
    def peakIndexInMountainArray(self, arr: list[int]) -> int:
        left, right = 1, len(arr) - 2
        while left < right:
            mid = (left + right) >> 1
            # arr[mid] > arr[mid + 1] 说明峰顶在 [left, mid] 内
            if arr[mid] > arr[mid + 1]:
                right = mid
            else:
                # 否则在 [mid + 1, right] 内继续查找
                left = mid + 1
        return left
