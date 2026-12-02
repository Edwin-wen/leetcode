// ============================================================================
// 1687. 从仓库到码头运输箱子 - 方法二：动态规划 + 单调队列优化
//
// 【算法思路】
// 将状态转移方程 f[i] = min(f[j] - cs[j]) + cs[i-1] + 2 中仅与 j 有关的项分离为 g(j) = f[j] - cs[j]。
// 用单调递增双端队列维护合法窗口（满足件数 i - j <= maxBoxes 且重量 ws[i] - ws[j] <= maxWeight）内的候选下标 j。
// 每次先弹出队首过期下标，取队首即为最优决策点完成 O(1) 转移，再维护队尾 g(j) 单调递增并入队 i。
//
// 【图示推演】
// 以 boxes = [[1,1],[2,1],[1,1]], maxBoxes = 3, maxWeight = 3 为例：
//   初始 q=[0], f[0]-cs[0]=0
//   i=1: 队首 0 -> f[1]=0+0+2=2, g(1)=2-1=1 -> q=[0,1]
//   i=2: 队首 0 -> f[2]=1+0+2=3, g(2)=3-2=1 -> 弹出 1 入队 2, q=[0,2]
//   i=3: 队首 0 -> f[3]=2+0+2=4，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队出队各一次。
// 空间复杂度：O(n)，前缀和数组、DP 数组与单调队列空间。
// ============================================================================

func boxDelivering(boxes [][]int, portsCount int, maxBoxes int, maxWeight int) int {
	n := len(boxes)
	ws := make([]int, n+1)
	cs := make([]int, n)
	for i, box := range boxes {
		p, w := box[0], box[1]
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
	q := []int{0}
	for i := 1; i <= n; i++ {
		// 队首超出件数或载重限制时出队
		for len(q) > 0 && (i-q[0] > maxBoxes || ws[i]-ws[q[0]] > maxWeight) {
			q = q[1:]
		}
		if len(q) > 0 {
			// 直接用队首最优决策点更新 f[i]
			f[i] = cs[i-1] + f[q[0]] - cs[q[0]] + 2
		}
		if i < n {
			// 保持单调队列按 f[j]-cs[j] 递增并加入下标 i
			for len(q) > 0 && f[q[len(q)-1]]-cs[q[len(q)-1]] >= f[i]-cs[i] {
				q = q[:len(q)-1]
			}
			q = append(q, i)
		}
	}
	return f[n]
}
