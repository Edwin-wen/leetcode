// ============================================================================
// 2858. 可以到达每一个节点的最少边反转次数 - 方法二：换根 DP + 显式栈
//
// 【算法思路】
// 与方法一数学模型完全一致：将有向边 x -> y 建为 (x -> y, +1) 与 (y -> x, -1)。
// 为避免树退化为链（n <= 10^5）时递归 DFS 栈溢出，两次遍历均改用显式栈 stk 迭代实现：
// 第一次迭代计算以 0 为根的逆边总数 ans[0]；第二次迭代按换根公式 ans[j] = ans[i] + k 推出所有节点的答案。
//
// 【图示推演】
// 以 n = 4, edges = [[2,0], [2,1], [1,3]] 为例：
//   栈1 (求 ans[0]): (0,-1) -> (2,0)[k=-1, ans[0]=1] -> (1,2)[k=+1] -> (3,1)[k=+1]
//   栈2 (换根): ans[0]=1 -> ans[2]=0 -> ans[1]=1 -> ans[3]=2
//   最终返回 [1, 1, 0, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次显式栈遍历均为线性时间。
// 空间复杂度：O(n)，用于存储邻接表与显式栈。
// ============================================================================

func minEdgeReversals(n int, edges [][]int) []int {
	g := make([][][2]int, n)
	for _, e := range edges {
		x, y := e[0], e[1]
		// 建双向带权边：正向 +1，反向 -1
		g[x] = append(g[x], [2]int{y, 1})
		g[y] = append(g[y], [2]int{x, -1})
	}
	ans := make([]int, n)
	stk := [][2]int{{0, -1}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, fa := cur[0], cur[1]
		for _, ne := range g[i] {
			j, k := ne[0], ne[1]
			if j != fa {
				// 第一次显式栈遍历统计根 0 的逆边总数 ans[0]
				if k < 0 {
					ans[0]++
				}
				stk = append(stk, [2]int{j, i})
			}
		}
	}
	stk = append(stk, [2]int{0, -1})
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, fa := cur[0], cur[1]
		for _, ne := range g[i] {
			j, k := ne[0], ne[1]
			if j != fa {
				// 第二次显式栈换根遍历，按 ans[j] = ans[i] + k 递推
				ans[j] = ans[i] + k
				stk = append(stk, [2]int{j, i})
			}
		}
	}
	return ans
}
