// ============================================================================
// 2612. 最少翻转操作数 - 方法一：有序集合 + BFS
// 【算法思路】
// 翻转包含下标 i 的长为 k 的子数组 [l, r] 后，新位置 j = l + r - i。窗口每平移 1 格，j 变化 2，故所有可达位置具有相同奇偶性。
// 结合数组左右边界约束，从 i 一步能到达的范围为 [mi, mx]，其中 mi = max(i - k + 1, k - i - 1)，mx = min(i + k - 1, 2n - k - i - 1)。
// 用两个有序集合分别维护尚未访问的偶数和奇数下标（排除起点 p 与 banned，并插入哨兵 n），BFS 每次二分定位 mi 并顺次删除所有 <= mx 的下标，确保每个位置至多入队一次。
// 【图示推演】
// n = 4, p = 0, banned = [1, 2], k = 4：
//   初始有序集合: ts[0] = {4}, ts[1] = {3, 4} (已删 0, 1, 2)
//   BFS 出队 i=0: mi = max(-3, 3) = 3, mx = min(3, 3) = 3
//   在 ts[1] 中找到 j=3 <= 3: ans[3] = 1, 入队 3 并从 ts[1] 删除 -> 返回 [0, -1, -1, 1]
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个位置至多在有序集合中插入和删除一次。
// 空间复杂度：O(n)，用于有序集合、队列与答案数组。
// ============================================================================

func minReverseOperations(n int, p int, banned []int, k int) []int {
	ans := make([]int, n)
	// 用两棵红黑树按奇偶性维护所有未访问的合法下标
	ts := [2]*redblacktree.Tree{redblacktree.NewWithIntComparator(), redblacktree.NewWithIntComparator()}
	for i := 0; i < n; i++ {
		ts[i%2].Put(i, struct{}{})
		ans[i] = -1
	}
	ans[p] = 0
	ts[p%2].Remove(p)
	for _, i := range banned {
		ts[i%2].Remove(i)
	}
	ts[0].Put(n, struct{}{})
	ts[1].Put(n, struct{}{})
	q := []int{p}
	for len(q) > 0 {
		i := q[0]
		q = q[1:]
		// 计算一步翻转的可达区间 [mi, mx]
		mi := max(i-k+1, k-i-1)
		mx := min(i+k-1, n*2-k-i-1)
		s := ts[mi%2]
		for x, _ := s.Ceiling(mi); x.Key.(int) <= mx; x, _ = s.Ceiling(mi) {
			j := x.Key.(int)
			// 从有序集合中移除已访问节点并入队扩展
			s.Remove(j)
			ans[j] = ans[i] + 1
			q = append(q, j)
		}
	}
	return ans
}