// ============================================================================
// 1847. 最近的房间 - 方法一：离线查询 + 有序集合 + 二分查找
//
// 【算法思路】
// 1. 各查询相互独立，将房间按面积 size 升序排序，同时将查询下标按 minSize 升序排序，实现离线处理。
// 2. 初始将所有房间编号放入有序集合（如 multiset / TreeMap / SortedList）中。
// 3. 按 minSize 从小到大处理每个查询：用指针 i 将所有面积 < minSize 的房间从有序集合中永久移除；随后在剩余房间编号中二分查找 prefer 的左右最近邻（>= prefer 与 <= prefer），比较距离取更近者（距离相等取编号更小者）。
//
// 【图示推演】
// 以 rooms = [[2,2],[1,2],[3,2]], queries = [[3,1],[3,3],[5,2]] 为例：
//   查询按 minSize 排序：[3,1](idx 0), [5,2](idx 2), [3,3](idx 1)；初始集合 s = {1, 2, 3}
//   处理 [3,1]：无房间面积 < 1，s={1,2,3}，最近 3 -> ans[0]=3
//   处理 [5,2]：无房间面积 < 2，s={1,2,3}，最近 3 -> ans[2]=3
//   处理 [3,3]：移除面积 2 的房间 1,2,3，s 为空 -> ans[1]=-1，返回 [3,-1,3]
//
// 【复杂度分析】
// - 时间复杂度：O((n + k) log n + k log k)，排序及每个房间至多入集合和出集合各一次，每次查询二分 O(log n)。
// - 空间复杂度：O(n + k)，有序集合与查询索引数组。
// ============================================================================

func closestRoom(rooms [][]int, queries [][]int) []int {
	n, k := len(rooms), len(queries)
	// 房间按面积升序排序
	sort.Slice(rooms, func(i, j int) bool { return rooms[i][1] < rooms[j][1] })
	idx := make([]int, k)
	ans := make([]int, k)
	for i := range idx {
		idx[i] = i
		ans[i] = -1
	}
	// 查询下标按 minSize 升序排序
	sort.Slice(idx, func(i, j int) bool { return queries[idx[i]][1] < queries[idx[j]][1] })
	rbt := redblacktree.NewWithIntComparator()
	merge := func(rbt *redblacktree.Tree, key, value int) {
		if v, ok := rbt.Get(key); ok {
			nxt := v.(int) + value
			if nxt == 0 {
				rbt.Remove(key)
			} else {
				rbt.Put(key, nxt)
			}
		} else {
			rbt.Put(key, value)
		}
	}
	for _, room := range rooms {
		merge(rbt, room[0], 1)
	}
	i := 0

	for _, j := range idx {
		prefer, minSize := queries[j][0], queries[j][1]
		// 从红黑树中删除面积不满足当前 minSize 的房间
		for i < n && rooms[i][1] < minSize {
			merge(rbt, rooms[i][0], -1)
			i++
		}
		if i == n {
			break
		}
		// 分别查找 >= prefer 的上界和 <= prefer 的下界
		c, _ := rbt.Ceiling(prefer)
		f, _ := rbt.Floor(prefer)
		if c != nil {
			ans[j] = c.Key.(int)
		}
		// 距离相等时优先选择编号更小的下界房间
		if f != nil && (ans[j] == -1 || ans[j]-prefer >= prefer-f.Key.(int)) {
			ans[j] = f.Key.(int)
		}
	}
	return ans
}