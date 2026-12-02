# ============================================================================
# 1213. 三个有序数组的交集 - 方法二：二分查找
# 【算法思路】
# 1. 三个数组均严格递增，无需额外计数数组：直接遍历 arr1 中的每个元素 x。
# 2. 分别在 arr2 与 arr3 中二分查找 x，若均存在则将 x 加入结果数组，自然保持升序。
# 【图示推演】
# arr1=[1,2,3,4,5], arr2=[1,2,5,7,9], arr3=[1,3,4,5,8]
# x=1: 在 arr2、arr3 中均二分命中 -> 加入 1
# x=2,3,4: 至少在一侧未命中; x=5: 两侧均命中 -> 结果 [1, 5]
# 【复杂度分析】
# 时间复杂度：O(n1 * (log n2 + log n3))；空间复杂度：O(1)（不计返回结果）。
# ============================================================================

class Solution:
    def arraysIntersection(
        self, arr1: list[int], arr2: list[int], arr3: list[int]
    ) -> list[int]:
        ans = []
        for x in arr1:
            # 使用 bisect_left 在 arr2 和 arr3 中定位 x
            i = bisect_left(arr2, x)
            j = bisect_left(arr3, x)
            # 确认两数组对应位置确实等于 x 后加入答案
            if i < len(arr2) and j < len(arr3) and arr2[i] == x and arr3[j] == x:
                ans.append(x)
        return ans
