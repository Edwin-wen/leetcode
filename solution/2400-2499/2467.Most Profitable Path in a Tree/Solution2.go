// ============================================================================
// 2467. 树上最大得分和路径 - 方法二：两次显式栈迭代遍历
// 【题目描述】
// 一个 n 个节点的无向树，节点编号为 0 到 n - 1 ，树的根结点是 0 号节点。给你一个长度为 n - 1 的二维整数数组 edges ，其中 edges[i] = [a_i, b_i] ，表示节点 a_i 和 b_i 在树中有一条边。
//
// 在每一个节点 i 处有一扇门。同时给你一个都是偶数的数组 amount ，其中 amount[i] 表示：
//
// - 如果 amount[i] 的值是负数，那么它表示打开节点 i 处门扣除的分数。
//
// - 如果 amount[i] 的值是正数，那么它表示打开节点 i 处门加上的分数。
//
// 游戏按照如下规则进行：
//
// - 一开始，Alice 在节点 0 处，Bob 在节点 bob 处。
//
// - 每一秒钟，Alice 和 Bob 分别 移动到相邻的节点。Alice 朝着某个 叶子结点 移动，Bob 朝着节点 0 移动。
//
// - 对于他们之间路径上的 每一个 节点，Alice 和 Bob 要么打开门并扣分，要么打开门并加分。注意：
//
// - 如果门 已经打开 （被另一个人打开），不会有额外加分也不会扣分。
//
// - 如果 Alice 和 Bob 同时 到达一个节点，他们会共享这个节点的加分或者扣分。换言之，如果打开这扇门扣 c 分，那么 Alice 和 Bob 分别扣 c / 2 分。如果这扇门的加分为 c ，那么他们分别加 c / 2 分。
//
// - 如果 Alice 到达了一个叶子结点，她会停止移动。类似的，如果 Bob 到达了节点 0 ，他也会停止移动。注意这些事件互相 独立 ，不会影响另一方移动。
//
// 请你返回 Alice 朝最优叶子结点移动的 最大 净得分。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [[0,1],[1,2],[1,3],[3,4]], bob = 3, amount = [-2,4,2,-4,6]
// 输出：6
// 解释：
// 上图展示了输入给出的一棵树。游戏进行如下：
// - Alice 一开始在节点 0 处，Bob 在节点 3 处。他们分别打开所在节点的门。
// Alice 得分为 -2 。
// - Alice 和 Bob 都移动到节点 1 。
// 因为他们同时到达这个节点，他们一起打开门并平分得分。
// Alice 的得分变为 -2 + (4 / 2) = 0 。
// - Alice 移动到节点 3 。因为 Bob 已经打开了这扇门，Alice 得分不变。
// Bob 移动到节点 0 ，并停止移动。
// - Alice 移动到节点 4 并打开这个节点的门，她得分变为 0 + 6 = 6 。
// 现在，Alice 和 Bob 都不能进行任何移动了，所以游戏结束。
// Alice 无法得到更高分数。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [[0,1]], bob = 1, amount = [-7280,2350]
// 输出：-7280
// 解释：
// Alice 按照路径 0->1 移动，同时 Bob 按照路径 1->0 移动。
// 所以 Alice 只打开节点 0 处的门，她的得分为 -7280 。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - edges 表示一棵有效的树。
//
// - 1 <= bob < n
//
// - amount.length == n
//
// - amount[i] 是范围 [-10^4, 10^4] 之间的一个 偶数 。
//
// 【算法思路】
// 为避免链状树导致递归深度达到 O(n) 引发栈溢出，改用显式栈进行两次迭代遍历。
// 第一次用显式栈从根节点 0 遍历整棵树，记录每个节点的父节点 parent[j] = i；随后从 bob 沿 parent 一路回溯到 0，直接写入 Bob 的到达时间 ts[x] = t。
// 第二次用显式栈模拟 Alice 从 0 出发的前序遍历，按 t 与 ts[i] 的大小关系累加得分，遇到叶子节点（仅与父节点相连）时更新答案。
// 【图示推演】
// 阶段一: 显式栈从 0 出发构建 parent 数组
// 阶段二: 从 bob 沿 parent 链回溯至 0，写入 ts[x] = 0, 1, 2, ...
// 阶段三: 显式栈 walk 存放状态 (节点 i, 父节点 fa, 时刻 t, 得分 v)
//   弹出 (i, fa, t, v) -> 比较 t 与 ts[i] 更新 v
//   若 i 为叶子 -> ans = max(ans, v); 否则将子节点入栈
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为节点数，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n)，邻接表、父节点数组、时间数组及显式栈空间均为 O(n)。
// ============================================================================

func mostProfitablePath(edges [][]int, bob int, amount []int) int {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	parent := make([]int, n)
	for i := range parent {
		parent[i] = -1
	}
	seen := make([]bool, n)
	seen[0] = true
	stk := []int{0}
	for len(stk) > 0 {
		i := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		for _, j := range g[i] {
			if !seen[j] {
				// 迭代遍历整棵树，记录父节点关系
				seen[j] = true
				parent[j] = i
				stk = append(stk, j)
			}
		}
	}
	ts := make([]int, n)
	for i := range ts {
		ts[i] = n
	}
	// 沿 parent 链从 bob 回溯至 0，记录 Bob 到达时刻
	for x, t := bob, 0; x != -1; x, t = parent[x], t+1 {
		ts[x] = t
	}
	ans := -0x3f3f3f3f
	type frame struct{ i, fa, t, v int }
	walk := []frame{{0, -1, 0, 0}}
	for len(walk) > 0 {
		f := walk[len(walk)-1]
		walk = walk[:len(walk)-1]
		// 按到达先后顺序累加当前节点得分
		v := f.v
		if f.t == ts[f.i] {
			v += amount[f.i] >> 1
		} else if f.t < ts[f.i] {
			v += amount[f.i]
		}
		// 当前节点为叶子时更新最大得分
		if len(g[f.i]) == 1 && g[f.i][0] == f.fa {
			ans = max(ans, v)
			continue
		}
		for _, j := range g[f.i] {
			if j != f.fa {
				walk = append(walk, frame{j, f.i, f.t + 1, v})
			}
		}
	}
	return ans
}
