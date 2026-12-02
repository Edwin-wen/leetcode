# ============================================================================
# 912. 排序数组 - 方法二：归并排序
#
# 【算法思路】
# 1. 分治思想：将当前区间 [l, r] 从中点 mid = (l + r) >> 1 拆分为左右两半，递归对 [l, mid] 和 [mid+1, r] 排序。
# 2. 合并阶段：用双指针 i、j 分别扫描两个有序子区间，按升序依次将较小元素写入临时数组 tmp，再将剩余元素补齐。
# 3. 最后将 tmp 中的有序结果写回原数组 nums[l..r]。归并排序是稳定排序且最坏时间复杂度仍为 O(n log n)。
#
# 【图示推演】
# 以 nums = [5, 2, 3, 1] 为例：
#   拆分: [5, 2, 3, 1] -> [5, 2] + [3, 1] -> [5],[2],[3],[1]
#   合并: [5]+[2]->[2,5], [3]+[1]->[1,3]
#   合并: [2,5]+[1,3] -> [1, 2, 3, 5]。
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，共 O(log n) 层，每层合并耗时 O(n)。
# - 空间复杂度：O(n)，需要长度为 n 的辅助数组 tmp。
# ============================================================================

class Solution:
    def sortArray(self, nums: list[int]) -> list[int]:
        def merge_sort(l, r):
            if l >= r:
                return
            # 折半拆分并递归排序左右两半
            mid = (l + r) >> 1
            merge_sort(l, mid)
            merge_sort(mid + 1, r)
            i, j = l, mid + 1
            tmp = []
            # 双指针合并两个有序子区间至临时列表 tmp
            while i <= mid and j <= r:
                if nums[i] <= nums[j]:
                    tmp.append(nums[i])
                    i += 1
                else:
                    tmp.append(nums[j])
                    j += 1
            if i <= mid:
                tmp.extend(nums[i : mid + 1])
            if j <= r:
                tmp.extend(nums[j : r + 1])
            # 将有序结果写回原数组 nums[l..r]
            for i in range(l, r + 1):
                nums[i] = tmp[i - l]

        merge_sort(0, len(nums) - 1)
        return nums
