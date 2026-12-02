// ============================================================================
// 2440. 创建价值相同的连通块 - 方法二：枚举 + 显式栈
//
// 【算法思路】
// 与方法一相同，从大到小枚举总权和 s 的因子 k（目标单块权和 t = s / k）。为避免树退化为链时递归过深导致栈溢出，改用显式栈模拟后序遍历。
// 栈中存储三元组 (i, fa, state)：state == 0 表示首次进入，先将 (i, fa, 1) 压回栈底再压入所有子节点；state == 1 表示子节点均已算完，累加点权与子节点剩余和 sz[j]。若 x > t 直接返回 false，若 x == t 则置 sz[i] = 0 表示切开。
//
// 【图示推演】
// 显式栈后序状态流转 (节点 i, 父节点 fa):
//   弹出 (i, fa, 0) -> 压入 (i, fa, 1), 再压入所有子节点 (j, i, 0)
//   弹出 (i, fa, 1) -> x = nums[i] + sum(sz[j])
//     ├─ x > t  -> 失败返回 false
//     ├─ x == t -> sz[i] = 0 (切断与父节点的边)
//     └─ x < t  -> sz[i] = x (留给父节点合并)
//
// 【复杂度分析】
// - 时间复杂度：O(n * d(s))，其中 d(s) 为 s 的因子个数（O(sqrt(s))）。
// - 空间复杂度：O(n)，显式栈、邻接表与 sz 数组均占用 O(n) 空间。
// ============================================================================

func componentValue(nums []int, edges [][]int) int {
	s, mx := 0, slices.Max(nums)
	for _, x := range nums {
		s += x
	}
	n := len(nums)
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	check := func(t int) bool {
		sz := make([]int, n)
		stk := [][3]int{{0, -1, 0}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			i, fa, state := cur[0], cur[1], cur[2]
			if state == 0 {
				// 模拟后序遍历：先压回离开状态 state=1，再遍历压入子节点
				stk = append(stk, [3]int{i, fa, 1})
				for _, j := range g[i] {
					if j != fa {
						stk = append(stk, [3]int{j, i, 0})
					}
				}
			} else {
				x := nums[i]
				for _, j := range g[i] {
					if j != fa {
						x += sz[j]
					}
				}
				// 子树剩余和超过目标值 t，划分失败
				if x > t {
					return false
				}
				if x == t {
					sz[i] = 0
				} else {
					sz[i] = x
				}
			}
		}
		return sz[0] == 0
	}
	// 倒序枚举合法块数 k，首次通过校验即返回 k - 1
	for k := min(n, s/mx); k > 1; k-- {
		if s%k == 0 && check(s/k) {
			return k - 1
		}
	}
	return 0
}
