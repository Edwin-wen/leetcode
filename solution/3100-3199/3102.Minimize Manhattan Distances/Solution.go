// ============================================================================
// 3102. 最小化曼哈顿距离 - 方法一：有序集合
//
// 【算法思路】
// 1. 两点 (x1, y1) 与 (x2, y2) 的曼哈顿距离可转化为切比雪夫距离：|x1 - x2| + |y1 - y2| = max(|(x1+y1)-(x2+y2)|, |(x1-y1)-(x2-y2)|)。
// 2. 因此点集中任意两点的最大曼哈顿距离，等于「x+y 的极差」与「x-y 的极差」两者中的较大值。
// 3. 将所有点的 x+y 和 x-y 分别加入两个有序多重集合，随后枚举移除每个点，用剩余集合的 (最大值 - 最小值) 计算当前最大距离并取最小值，再将该点插回。
//
// 【图示推演】
// 以 points = [[3,10], [5,15], [10,2], [4,4]] 为例：
// x+y 集合：{8, 12, 13, 20}；x-y 集合：{-10, -7, 0, 8}
// 移除 (10,2)（x+y=12, x-y=8）：剩余 x+y 极差 = 20-8 = 12，x-y 极差 = 0-(-10) = 10 -> 最大距离 12
// 枚举移除其余点后最大距离分别为 18、15、18，故最小值为 12。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为点的数量，每个点在有序集合中插入、删除、查极值均为 O(log n)。
// 空间复杂度：O(n)，用于存储两个有序集合。
// ============================================================================

func minimumDistance(points [][]int) int {
	st1 := redblacktree.New[int, int]()
	st2 := redblacktree.New[int, int]()
	// 用红黑树维护键值频次，频次归零时删除节点
	merge := func(st *redblacktree.Tree[int, int], x, v int) {
		c, _ := st.Get(x)
		if c+v == 0 {
			st.Remove(x)
		} else {
			st.Put(x, c+v)
		}
	}
	for _, p := range points {
		x, y := p[0], p[1]
		merge(st1, x+y, 1)
		merge(st2, x-y, 1)
	}
	ans := math.MaxInt
	for _, p := range points {
		x, y := p[0], p[1]
		// 临时移除当前点的 x+y 与 x-y
		merge(st1, x+y, -1)
		merge(st2, x-y, -1)
		// 取剩余集合中 x+y 极差与 x-y 极差的较大值更新答案
		ans = min(ans, max(st1.Right().Key-st1.Left().Key, st2.Right().Key-st2.Left().Key))
		merge(st1, x+y, 1)
		merge(st2, x-y, 1)
	}
	return ans
}