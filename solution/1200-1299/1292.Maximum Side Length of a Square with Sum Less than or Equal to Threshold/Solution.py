# ============================================================================
# 1292. 元素和小于等于阈值的正方形的最大边长 - 方法一：二维前缀和 + 二分查找
# 【算法思路】
# 矩阵元素非负，因此正方形区域的元素和随边长增大单调不减：若存在边长为 k 的合法正方形，则必存在边长小于 k 的合法正方形。
# 先预处理二维前缀和数组 s，使任意左上角为 (i, j)、边长为 k 的正方形元素和可在 O(1) 时间内由容斥公式求得。
# 随后在 [0, min(m, n)] 上二分最大可行边长：若 check(mid) 为真则令 l = mid，否则令 r = mid - 1。
# 【图示推演】
# 二维前缀和容斥计算 [i..i+k-1] x [j..j+k-1] 的区域和：
#   sum = s[i+k][j+k] - s[i][j+k] - s[i+k][j] + s[i][j]
# 二分过程（以示例 1 m=3, n=7, threshold=4 为例）：
#   初始 l=0, r=3 -> mid=2 -> 存在左上角 (0,0) 边长 2 的正方形和为 4 <= 4 -> l=2
#   下一轮 mid=3 -> 所有 3x3 正方形和均 > 4 -> r=2 -> 结束返回 2
# 【复杂度分析】
# 时间复杂度：O(mn log(min(m, n)))；空间复杂度：O(mn)，用于存储二维前缀和数组。
# ============================================================================

class Solution:
    def maxSideLength(self, mat: list[list[int]], threshold: int) -> int:
        def check(k: int) -> bool:
            for i in range(m - k + 1):
                for j in range(n - k + 1):
                    # 利用二维前缀和 O(1) 计算当前 k x k 正方形的元素和
                    v = s[i + k][j + k] - s[i][j + k] - s[i + k][j] + s[i][j]
                    if v <= threshold:
                        return True
            return False

        m, n = len(mat), len(mat[0])
        s = [[0] * (n + 1) for _ in range(m + 1)]
        for i, row in enumerate(mat, 1):
            for j, x in enumerate(row, 1):
                # 递推构建二维前缀和数组 s
                s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + x
        l, r = 0, min(m, n)
        while l < r:
            # 向上取整二分最大可行正方形边长
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l
