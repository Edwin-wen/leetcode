# ============================================================================
# 1428. 至少有一个 1 的最左端列 - 方法一：二分查找
# 【算法思路】
# 矩阵每一行都只包含 0 和 1 且呈非递减排列（所有 0 在左，所有 1 在右），同时题目限制 get 调用次数不超过 1000 次（m, n <= 100，m * log2(n) <= 700）。
# 先通过 dimensions() 获取行数 m 和列数 n，初始化最左列答案 ans = n。
# 对每一行在 [0, n) 范围内进行左边界二分查找，定位该行第一个 1 所在的列下标 l，并用 ans = min(ans, l) 更新全局最左列；若最终 ans >= n 说明全矩阵无 1，返回 -1。
# 【图示推演】
# mat = [[0, 0, 1], [0, 1, 1]], m=2, n=3, 初始 ans=3
# 第 0 行 [0,0,1]: 二分得第一个 1 在列 l=2 -> ans = min(3, 2) = 2
# 第 1 行 [0,1,1]: 二分得第一个 1 在列 l=1 -> ans = min(2, 1) = 1
# ans=1 < 3 -> 返回 1
# 【复杂度分析】
# 时间复杂度：O(m log n)，对 m 行各执行一次 O(log n) 二分查找。
# 空间复杂度：O(1)，仅使用常数个辅助变量。
# ============================================================================

# """
# This is BinaryMatrix's API interface.
# You should not implement it, or speculate about its implementation
# """
# class BinaryMatrix(object):
#    def get(self, row: int, col: int) -> int:
#    def dimensions(self) -> list[]:


class Solution:
    def leftMostColumnWithOne(self, binaryMatrix: "BinaryMatrix") -> int:
        m, n = binaryMatrix.dimensions()
        ans = n
        for i in range(m):
            # 利用 bisect_left 对第 i 行按需调用 get 二分查找第一个 1
            j = bisect_left(range(n), 1, key=lambda k: binaryMatrix.get(i, k))
            # 维护所有行中 1 的最左列下标
            ans = min(ans, j)
        # 若 ans 未被更新则说明不存在 1，返回 -1
        return -1 if ans >= n else ans
