// ============================================================================
// 2049. 统计最高分的节点数目 - 方法二：显式栈
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出。使用显式栈模拟后序遍历可彻底避免递归深度限制。
// 栈中状态为 (i, fa, state)：首次弹出 state=0 时压入离开标记 (i, fa, 1) 及所有子节点 (j, i, 0)；再次弹出 state=1 时所有子节点子树大小 sz[j] 已就绪，据此累乘计算 score 与 sz[i] 并更新最高分计数。
// 【图示推演】
// 示例：parents = [-1, 2, 0]（链 0 -> 2 -> 1，n = 3）
//   出栈顺序（后序离开态 state=1）：1 -> 2 -> 0
//   离开 1：sz[1]=1, 上方块 3-1=2 -> score=2 (mx=2, ans=1)
//   离开 2：sz[2]=2, 孩子 1(1), 上方块 3-2=1 -> score=1
//   离开 0：sz[0]=3, 孩子 2(2) -> score=2 (mx=2, ans=2)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次。
// 空间复杂度：O(n)，用于存储邻接表、子树大小数组与显式栈。
// ============================================================================

func countHighestScoreNodes(parents []int) (ans int) {
	n := len(parents)
	g := make([][]int, n)
	for i := 1; i < n; i++ {
		g[parents[i]] = append(g[parents[i]], i)
	}
	mx := 0
	sz := make([]int, n)
	stk := [][3]int{{0, -1, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		i, fa, state := cur[0], cur[1], cur[2]
		if state == 0 {
			// 先入栈离开标记 state=1，再入栈孩子节点以实现后序遍历
			stk = append(stk, [3]int{i, fa, 1})
			for _, j := range g[i] {
				if j != fa {
					stk = append(stk, [3]int{j, i, 0})
				}
			}
		} else {
			cnt, score := 1, 1
			for _, j := range g[i] {
				if j != fa {
					// 离开当前节点时汇总所有孩子子树大小 sz[j] 并累乘分数
					t := sz[j]
					cnt += t
					score *= t
				}
			}
			// 乘上上方剩余连通块大小 n - cnt 并维护最高分计数
			if n-cnt > 0 {
				score *= n - cnt
			}
			if mx < score {
				mx = score
				ans = 1
			} else if mx == score {
				ans++
			}
			sz[i] = cnt
		}
	}
	return
}
