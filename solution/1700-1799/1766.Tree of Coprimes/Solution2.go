// ============================================================================
// 1766. 互质树 - 方法二：预处理 + 枚举 + 显式栈
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此使用显式栈模拟先序遍历与回溯。
// 预处理 1..50 的互质表 f，显式栈帧保存 (当前节点 i, 父节点 fa, 深度 depth, 下一个邻接点下标 k)。
// 首次访问 (k == 0) 时查询各互质值栈顶的最大深度祖先记录 ans[i]；每次向孩子推进前将 (i, depth) 压入 stks[nums[i]]，返回时弹出。
//
// 【图示推演】
// 以链 0(val=2) - 1(val=3) - 2(val=3) 为例：
//   帧 (0,-1,0,0): k=0 算 ans[0]=-1 -> 压 stks[2]=(0,0)，推帧 (1,0,1,0)
//   帧 (1,0,1,0):  k=0 查 stks[2] 得 ans[1]=0 -> 压 stks[3]=(1,1)，推帧 (2,1,2,0)
//   帧 (2,1,2,0):  k=0 查 stks[2] 得 ans[2]=0 -> 无未访孩子，弹帧
//   回到帧 1: k>0 弹出 stks[3] 中 (1,1)，完成回溯
//
// 【复杂度分析】
// 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
// 空间复杂度：O(n + M^2)，显式栈深度最坏为 O(n)。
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
			// 预处理 [1, 50] 内所有互质数对
			if gcd(i, j) == 1 {
				f[i] = append(f[i], j)
			}
		}
	}
	ans := make([]int, n)
	type frame struct{ i, fa, depth, k int }
	stk := []frame{{0, -1, 0, 0}}
	for len(stk) > 0 {
		cur := &stk[len(stk)-1]
		i, fa, depth, k := cur.i, cur.fa, cur.depth, cur.k
		// 首次访问节点 i 时，从互质值栈顶中选取深度最大的祖先
		if k == 0 {
			t, mx := -1, -1
			for _, v := range f[nums[i]] {
				s := stks[v]
				if len(s) > 0 && s[len(s)-1].second > mx {
					t, mx = s[len(s)-1].first, s[len(s)-1].second
				}
			}
			ans[i] = t
		} else {
			jprev := g[i][k-1]
			if jprev != fa {
				// 上一个子树遍历完毕，弹出 stks[nums[i]] 栈顶完成回溯
				stks[nums[i]] = stks[nums[i]][:len(stks[nums[i]])-1]
			}
		}
		for k < len(g[i]) && g[i][k] == fa {
			k++
		}
		if k == len(g[i]) {
			stk = stk[:len(stk)-1]
			continue
		}
		j := g[i][k]
		cur.k = k + 1
		// 进入下一个孩子节点前压入当前节点信息并推入新帧
		stks[nums[i]] = append(stks[nums[i]], pair{i, depth})
		stk = append(stk, frame{j, i, depth + 1, 0})
	}
	return ans
}

func gcd(a, b int) int {
	if b == 0 {
		return a
	}
	return gcd(b, a%b)
}
