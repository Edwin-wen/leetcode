// ============================================================================
// 1007. 行相等的最少多米诺旋转 - 方法一：贪心
// 【算法思路】
// 若最终能让某一行全部等于同一个值 x，则第一张骨牌必须能提供 x，因此 x 只能是 tops[0] 或 bottoms[0]。
// 定义 f(x) 计算将某一行全变为 x 的最少旋转次数：遍历所有骨牌，若存在某列上下均不等于 x 则无解（返回 n + 1）；否则分别统计上下行已等于 x 的数量 cnt1、cnt2，最少旋转次数为 n - max(cnt1, cnt2)。取 min(f(tops[0]), f(bottoms[0])) 即可。
// 【图示推演】
// 示例：tops = [2, 1, 2, 4, 2, 2], bottoms = [5, 2, 6, 2, 3, 2]
//   f(tops[0]=2): 每列均含 2，cnt1=4, cnt2=3 -> 6 - max(4, 3) = 2
//   f(bottoms[0]=5): 第 1 列 (1, 2) 不含 5 -> 返回无解 (7)
//   最终答案 min(2, 7) = 2
// 【复杂度分析】
// 时间复杂度：O(n)，最多扫描数组两遍。空间复杂度：O(1)。
// ============================================================================

func minDominoRotations(tops []int, bottoms []int) int {
	n := len(tops)
	f := func(x int) int {
		cnt1, cnt2 := 0, 0
		for i, a := range tops {
			b := bottoms[i]
			// 某列上下均不为 x 时直接返回无解标记 n+1
			if a != x && b != x {
				return n + 1
			}
			if a == x {
				cnt1++
			}
			if b == x {
				cnt2++
			}
		}
		// 最少旋转次数为总长度减去上下行中 x 的最大出现次数
		return n - max(cnt1, cnt2)
	}
	// 仅需尝试 tops[0] 和 bottoms[0] 两个候选值
	ans := min(f(tops[0]), f(bottoms[0]))
	if ans > n {
		return -1
	}
	return ans
}