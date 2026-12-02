// ============================================================================
// 1766. 互质树 - 方法一：预处理 + 枚举 + 栈 + 回溯
//
// 【算法思路】
// 节点值域 nums[i] 仅在 [1, 50] 范围内，因此可预先枚举 1..50 之间所有互质数对，存入表 f[x]。
// 从根节点 0 开始 DFS 遍历树，为每个数值 v ∈ [1, 50] 维护一个栈 stks[v]，记录当前根到节点路径上值为 v 的祖先 (节点编号, 深度)。
// 访问节点 i 时，遍历所有与 nums[i] 互质的值 v，取各非空栈顶中深度最大的祖先作为 ans[i]；进入子树前压栈，回溯时弹栈。
//
// 【图示推演】
// 以 nums = [2, 3, 3, 2], edges = [[0,1],[1,2],[1,3]] 为例：
//   访问 0(val=2, dep=0): 无祖先 -> ans[0]=-1；压栈 stks[2]=[(0,0)]
//   访问 1(val=3, dep=1): 互质值 2 栈顶 (0,0) -> ans[1]=0；压栈 stks[3]=[(1,1)]
//   访问 2(val=3, dep=2): 互质值 2 栈顶 (0,0) -> ans[2]=0
//   访问 3(val=2, dep=2): 互质值 3 栈顶 (1,1) -> ans[3]=1
//   最终 ans = [-1, 0, 0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
// 空间复杂度：O(n + M^2)，用于存储邻接表、互质表及递归与路径栈。
// ============================================================================

func getCoprimes(nums []int, edges [][]int) []int {
	n := len(nums)
	g := make([][]int, n)
	f := [51][]int{}
	type pair struct{ first, second int }
	stks := [51][]pair{}
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}
	for i := 1; i < 51; i++ {
		for j := 1; j < 51; j++ {
			// 预处理 [1, 50] 范围内的所有互质数对
			if gcd(i, j) == 1 {
				f[i] = append(f[i], j)
			}
		}
	}
	ans := make([]int, n)
	var dfs func(i, fa, depth int)
	dfs = func(i, fa, depth int) {
		t, k := -1, -1
		for _, v := range f[nums[i]] {
			stk := stks[v]
			// 在所有与 nums[i] 互质的值栈顶中，挑选深度最大的最近祖先
			if len(stk) > 0 && stk[len(stk)-1].second > k {
				t, k = stk[len(stk)-1].first, stk[len(stk)-1].second
			}
		}
		ans[i] = t
		for _, j := range g[i] {
			if j != fa {
				// 向下递归前压入当前节点，回溯后弹出以维护根到当前节点的路径
				stks[nums[i]] = append(stks[nums[i]], pair{i, depth})
				dfs(j, i, depth+1)
				stks[nums[i]] = stks[nums[i]][:len(stks[nums[i]])-1]
			}
		}
	}
	dfs(0, -1, 0)
	return ans
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}
