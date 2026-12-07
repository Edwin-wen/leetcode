// ============================================================================
// 2866. 美丽塔 II - 方法一：动态规划 + 单调栈
//
// 【算法思路】
// 枚举每座塔 i 作为山脉峰顶，左侧需单调非递减、右侧需单调非递增。
// 用单调栈预处理 left[i]（左侧首个严格小于或小于等于 maxHeights[i] 的下标）和 right[i]（右侧首个小于等于 maxHeights[i] 的下标）。
// 动态规划定义 f[i] 为前 i+1 座塔以 i 为峰顶的最大高度和，g[i] 为后 n-i 座塔以 i 为峰顶的最大高度和，答案为 max(f[i] + g[i] - maxHeights[i])。
//
// 【图示推演】
// 示例：maxHeights = [5, 3, 4, 1, 1]
// left  = [-1, -1,  1, -1,  3]   right = [1, 3, 3, 4, 5]
// f[0]=5, f[1]=3*2=6, f[2]=6+4=10, f[3]=1*4=4, f[4]=4+1=5
// g[4]=1, g[3]=2, g[2]=4+2=6, g[1]=3*2+2=8, g[0]=5+8=13
// f[i]+g[i]-h[i] = [13, 11, 12, 5, 5] => 最大值 13
//
// 【复杂度分析】
// - 时间复杂度 O(n)，每个元素最多入栈出栈一次，DP 线性扫描。
// - 空间复杂度 O(n)，用于存储单调栈、左右边界及 DP 数组。
// ============================================================================

func maximumSumOfHeights(maxHeights []int) (ans int64) {
	n := len(maxHeights)
	stk := []int{}
	left := make([]int, n)
	right := make([]int, n)
	for i := range left {
		left[i] = -1
		right[i] = n
	}
	for i, x := range maxHeights {
		// 维护单调递增栈，弹出严格大于当前高度的下标
		for len(stk) > 0 && maxHeights[stk[len(stk)-1]] > x {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			left[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	stk = []int{}
	for i := n - 1; i >= 0; i-- {
		x := maxHeights[i]
		// 从右向左维护单调递增栈，找右侧第一个更矮或等高位置
		for len(stk) > 0 && maxHeights[stk[len(stk)-1]] >= x {
			stk = stk[:len(stk)-1]
		}
		if len(stk) > 0 {
			right[i] = stk[len(stk)-1]
		}
		stk = append(stk, i)
	}
	f := make([]int64, n)
	g := make([]int64, n)
	for i, x := range maxHeights {
		if i > 0 && x >= maxHeights[i-1] {
			f[i] = f[i-1] + int64(x)
		} else {
			j := left[i]
			// (j, i] 区间高度均受限于 x，再加上左侧边界的 f[j]
			f[i] = int64(x) * int64(i-j)
			if j != -1 {
				f[i] += f[j]
			}
		}
	}
	for i := n - 1; i >= 0; i-- {
		x := maxHeights[i]
		if i < n-1 && x >= maxHeights[i+1] {
			g[i] = g[i+1] + int64(x)
		} else {
			j := right[i]
			// [i, j) 区间高度均受限于 x，再加上右侧边界的 g[j]
			g[i] = int64(x) * int64(j-i)
			if j != n {
				g[i] += g[j]
			}
		}
	}
	for i, x := range maxHeights {
		// 合并左右高度和并减去重复计算的峰顶高度 x
		ans = max(ans, f[i]+g[i]-int64(x))
	}
	return
}