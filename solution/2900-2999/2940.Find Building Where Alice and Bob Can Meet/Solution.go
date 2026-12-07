// ============================================================================
// 2940. 找到 Alice 和 Bob 可以相遇的建筑 - 方法一：离线排序 + 离散化树状数组
//
// 【算法思路】
// 将每个查询规范化为 l <= r：若 l == r 或 heights[l] < heights[r]，两人可直接于建筑 r 相遇；否则需在 r 右侧寻找满足 heights[j] > heights[l] 的最小下标 j。
// 将查询按右端点 r 降序离线排序，维护指针 j 从 n - 1 向左扫描，把所有 j > r 的建筑按离散化后的「逆序高度名次」插入维护前缀最小下标的树状数组中；随后查询严格高于 heights[l] 的最小下标即可。
//
// 【图示推演】
// 以 heights = [6, 4, 8, 5, 2, 7], queries = [[0, 1], [0, 3]] 为例：
//   按 r 降序处理查询：
//     q=[0, 3] (l=0, r=3, h[0]=6 >= h[3]=5): 先将 j=5 (h=7), j=4 (h=2) 插入树状数组
//       查询高度 > 6 的最小下标 -> 命中 j=5，ans[1] = 5
//     q=[0, 1] (l=0, r=1, h[0]=6 >= h[1]=4): 再将 j=3 (h=5), j=2 (h=8) 插入树状数组
//       查询高度 > 6 的最小下标 -> 命中 j=2，ans[0] = 2
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n + m log m)，其中 n、m 分别为建筑数与查询数。
// 空间复杂度：O(n + m)，用于存储离散化数组、树状数组及离线索引。
// ============================================================================

const inf int = 1 << 30

type BinaryIndexedTree struct {
	n int
	c []int
}

func NewBinaryIndexedTree(n int) BinaryIndexedTree {
	c := make([]int, n+1)
	for i := range c {
		c[i] = inf
	}
	return BinaryIndexedTree{n: n, c: c}
}

func (bit *BinaryIndexedTree) update(x, v int) {
	for x <= bit.n {
		bit.c[x] = min(bit.c[x], v)
		x += x & -x
	}
}

func (bit *BinaryIndexedTree) query(x int) int {
	mi := inf
	for x > 0 {
		mi = min(mi, bit.c[x])
		x -= x & -x
	}
	if mi == inf {
		return -1
	}
	return mi
}

func leftmostBuildingQueries(heights []int, queries [][]int) []int {
	n, m := len(heights), len(queries)
	for _, q := range queries {
		if q[0] > q[1] {
			q[0], q[1] = q[1], q[0]
		}
	}
	idx := make([]int, m)
	for i := range idx {
		idx[i] = i
	}
	// 将查询下标按右端点 r 从大到小离线排序
	sort.Slice(idx, func(i, j int) bool { return queries[idx[j]][1] < queries[idx[i]][1] })
	s := make([]int, n)
	copy(s, heights)
	sort.Ints(s)
	ans := make([]int, m)
	tree := NewBinaryIndexedTree(n)
	j := n - 1
	for _, i := range idx {
		l, r := queries[i][0], queries[i][1]
		for ; j > r; j-- {
			// 将建筑高度离散化并反向映射，使「高度更大」转为树状数组前缀
			k := n - sort.SearchInts(s, heights[j]) + 1
			tree.update(k, j)
		}
		// 若两人同位置或左侧建筑更矮，可直接在建筑 r 相遇
		if l == r || heights[l] < heights[r] {
			ans[i] = r
		} else {
			k := n - sort.SearchInts(s, heights[l])
			// 在树状数组中查询所有高度严格大于 heights[l] 的最左建筑下标
			ans[i] = tree.query(k)
		}
	}
	return ans
}