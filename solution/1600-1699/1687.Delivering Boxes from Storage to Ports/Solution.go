// ============================================================================
// 1687. 从仓库到码头运输箱子 - 方法一：动态规划
//
// 【算法思路】
// 设 f[i] 表示运送完前 i 个箱子并返回仓库的最少行程数，ws[i] 为前 i 个箱子的重量前缀和，cs[i] 为前 i+1 个箱子中相邻码头不同的次数前缀和。
// 若最后一趟运送第 j+1 到第 i 个箱子，往返仓库需 2 趟，码头间切换需 cs[i-1] - cs[j] 趟。
// 枚举合法分界点 j ∈ [max(0, i-maxBoxes), i-1] 且满足 ws[i] - ws[j] <= maxWeight，转移 f[i] = min(f[i], f[j] + cs[i-1] - cs[j] + 2)。
//
// 【图示推演】
// 以 boxes = [[1,1],[2,1],[1,1]], maxBoxes = 3, maxWeight = 3 为例：
//   ws = [0, 1, 2, 3]，cs = [0, 1, 2]
//   f[0]=0 -> f[1]=f[0]+0-0+2=2 -> f[2]=min(f[0]+1+2, f[1]+0+2)=3
//   f[3]=min(f[0]+2+2, f[1]+1+2, f[2]+0+2) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n * maxBoxes)，最坏 O(n^2)，仅作朴素 DP 基线。
// 空间复杂度：O(n)，前缀和与 DP 数组空间。
// ============================================================================

func boxDelivering(boxes [][]int, portsCount int, maxBoxes int, maxWeight int) int {
	n := len(boxes)
	ws := make([]int, n+1)
	cs := make([]int, n)
	for i, box := range boxes {
		p, w := box[0], box[1]
		// 累加重量前缀和 ws 与码头切换前缀和 cs
		ws[i+1] = ws[i] + w
		if i < n-1 {
			t := 0
			if p != boxes[i+1][0] {
				t++
			}
			cs[i+1] = cs[i] + t
		}
	}
	f := make([]int, n+1)
	for i := 1; i <= n; i++ {
		f[i] = 1 << 30
		// 枚举合法分界点 j 并校验总重量不超过 maxWeight
		for j := max(0, i-maxBoxes); j < i; j++ {
			if ws[i]-ws[j] <= maxWeight {
				// 更新运送前 i 个箱子的最少行程数
				f[i] = min(f[i], f[j]+cs[i-1]-cs[j]+2)
			}
		}
	}
	return f[n]
}
