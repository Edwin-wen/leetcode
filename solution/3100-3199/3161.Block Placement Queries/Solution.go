// ============================================================================
// 3161. 物块放置查询 - 方法一：离线倒序 + 树状数组 + 有序集合
//
// 【题目描述】
// 有一条无限长的数轴，原点在 0 处，沿着 x 轴 正 方向无限延伸。
//
// 给你一个二维数组 queries ，它包含两种操作：
//
// - 操作类型 1 ：queries[i] = [1, x] 。在距离原点 x 处建一个障碍物。数据保证当操作执行的时候，位置 x 处 没有 任何障碍物。
//
// - 操作类型 2 ：queries[i] = [2, x, sz] 。判断在数轴范围 [0, x] 内是否可以放置一个长度为 sz 的物块，这个物块需要 完全 放置在范围 [0, x] 内。如果物块与任何障碍物有重合，那么这个物块 不能 被放置，但物块可以与障碍物刚好接触。注意，你只是进行查询，并 不是 真的放置这个物块。每个查询都是相互独立的。
//
// 请你返回一个 boolean 数组results ，如果第 i 个操作类型 2 的操作你可以放置物块，那么 results[i] 为 true ，否则为 false 。
//
// 示例 1：
//
// 输入：queries = [[1,2],[2,3,3],[2,3,1],[2,2,2]]
//
// 输出：[false,true,true]
//
// 解释：
//
// [图示见题面]
//
// 查询 0 ，在 x = 2 处放置一个障碍物。在 x = 3 之前任何大小不超过 2 的物块都可以被放置。
//
// 示例 2：
//
// 输入：queries = [[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]
//
// 输出：[true,true,false]
//
// 解释：
//
// [图示见题面]
//
// - 查询 0 在 x = 7 处放置一个障碍物。在 x = 7 之前任何大小不超过 7 的物块都可以被放置。
//
// - 查询 2 在 x = 2 处放置一个障碍物。现在，在 x = 7 之前任何大小不超过 5 的物块可以被放置，x = 2 之前任何大小不超过 2 的物块可以被放置。
//
// 提示：
//
// - 1 <= queries.length <= 15 * 10^4
//
// - 2 <= queries[i].length <= 3
//
// - 1 <= queries[i][0] <= 2
//
// - 1 <= x, sz <= min(5 * 10^4, 3 * queries.length)
//
// - 输入保证操作 1 中，x 处不会有障碍物。
//
// - 输入保证至少有一个操作类型 2 。
//
// 【算法思路】
// 障碍物只会增加，直接正序维护区间分裂较复杂；将所有查询离线倒序处理，就把「添加障碍物」转化为「删除障碍物」，相邻空隙只会单调变大。
// 先将所有障碍物及哨兵 0、m+1 放入有序集合，并用树状数组维护前缀最大空隙（在每个障碍物 x2 处记录其左侧空隙 x2 - x1）。
// 倒序遍历：遇到类型 1 删除 x 并更新后继 nxt 处的空隙为 nxt - pre；遇到类型 2 找到 <= x 的最大障碍物 pre，若前缀最大空隙 query(pre) >= sz 或尾部空隙 x - pre >= sz 则可放置。
//
// 【图示推演】
// 以 queries = [[1,2], [2,3,3], [2,3,1], [2,2,2]] 为例（m = 3）：
//   初始全部障碍集合: {0, 2, 4}，树状数组记录空隙: c[2]=2, c[4]=2
//   倒序 [2,2,2]: pre=2, query(2)=2 >= 2 -> true
//   倒序 [2,3,1]: pre=2, query(2)=2 >= 1 -> true
//   倒序 [2,3,3]: pre=2, query(2)=2 < 3 且 3-2=1 < 3 -> false
//   倒序 [1,2]:   删除 2，更新 c[4] = 4 - 0 = 4；反转答案得 [false, true, true]。
//
// 【复杂度分析】
// 时间复杂度：O(q log m)，其中 q 为查询数，m 为最大坐标，有序集合与树状数组操作均为对数级。
// 空间复杂度：O(m + q)，用于存储树状数组、有序集合及结果数组。
// ============================================================================

func getResults(queries [][]int) []bool {
	m := 0
	for _, q := range queries {
		m = max(m, q[1])
	}
	st := redblacktree.New[int, struct{}]()
	st.Put(0, struct{}{})
	st.Put(m+1, struct{}{})
	for _, q := range queries {
		if q[0] == 1 {
			st.Put(q[1], struct{}{})
		}
	}
	tree := newBinaryIndexedTree(m + 1)
	it := st.Iterator()
	it.Next()
	pre := it.Key()
	for it.Next() {
		x := it.Key()
		// 按有序集合顺序将所有相邻障碍物的间距写入树状数组
		tree.update(x, x-pre)
		pre = x
	}
	ans := []bool{}
	for i := len(queries) - 1; i >= 0; i-- {
		q := queries[i]
		x := q[1]
		if q[0] == 1 {
			nxt, _ := st.Ceiling(x + 1)
			p, _ := st.Floor(x - 1)
			st.Remove(x)
			// 倒序移除障碍物 x 后，将后继 nxt 的空隙更新为 nxt - pre
			tree.update(nxt.Key, nxt.Key-p.Key)
		} else {
			node, _ := st.Floor(x)
			p := node.Key
			// 判断不超过 x 的完整空隙最大值或尾部空隙 x - p 是否 >= sz
			ans = append(ans, tree.query(p) >= q[2] || x-p >= q[2])
		}
	}
	slices.Reverse(ans)
	return ans
}

type binaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) *binaryIndexedTree {
	return &binaryIndexedTree{n: n, c: make([]int, n+1)}
}

func (t *binaryIndexedTree) update(x, v int) {
	for x <= t.n {
		t.c[x] = max(t.c[x], v)
		x += x & -x
	}
}

func (t *binaryIndexedTree) query(x int) int {
	mx := 0
	for x > 0 {
		mx = max(mx, t.c[x])
		x -= x & -x
	}
	return mx
}
