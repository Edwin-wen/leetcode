// ============================================================================
// 1428. 至少有一个 1 的最左端列 - 方法一：二分查找
// 【算法思路】
// 矩阵每一行都只包含 0 和 1 且呈非递减排列（所有 0 在左，所有 1 在右），同时题目限制 get 调用次数不超过 1000 次（m, n <= 100，m * log2(n) <= 700）。
// 先通过 dimensions() 获取行数 m 和列数 n，初始化最左列答案 ans = n。
// 对每一行在 [0, n) 范围内进行左边界二分查找，定位该行第一个 1 所在的列下标 l，并用 ans = min(ans, l) 更新全局最左列；若最终 ans >= n 说明全矩阵无 1，返回 -1。
// 【图示推演】
// mat = [[0, 0, 1], [0, 1, 1]], m=2, n=3, 初始 ans=3
// 第 0 行 [0,0,1]: 二分得第一个 1 在列 l=2 -> ans = min(3, 2) = 2
// 第 1 行 [0,1,1]: 二分得第一个 1 在列 l=1 -> ans = min(2, 1) = 1
// ans=1 < 3 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(m log n)，对 m 行各执行一次 O(log n) 二分查找。
// 空间复杂度：O(1)，仅使用常数个辅助变量。
// ============================================================================

/**
 * // This is the BinaryMatrix's API interface.
 * // You should not implement it, or speculate about its implementation
 * type BinaryMatrix struct {
 *     Get func(int, int) int
 *     Dimensions func() []int
 * }
 */

func leftMostColumnWithOne(binaryMatrix BinaryMatrix) int {
	e := binaryMatrix.Dimensions()
	m, n := e[0], e[1]
	ans := n
	for i := 0; i < m; i++ {
		l, r := 0, n
		for l < r {
			// 二分查找第 i 行第一个为 1 的列下标
			mid := (l + r) >> 1
			if binaryMatrix.Get(i, mid) == 1 {
				r = mid
			} else {
				l = mid + 1
			}
		}
		// 维护所有行中最左端 1 的列号
		ans = min(ans, l)
	}
	// ans >= n 表示矩阵中不存在 1，返回 -1
	if ans >= n {
		return -1
	}
	return ans
}