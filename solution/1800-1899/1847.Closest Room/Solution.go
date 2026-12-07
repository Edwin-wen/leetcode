// ============================================================================
// 1847. 最近的房间 - 方法一：离线查询 + 有序集合 + 二分查找
//
// 【题目描述】
// 一个酒店里有 n 个房间，这些房间用二维整数数组 rooms 表示，其中 rooms[i] = [roomId_i, size_i] 表示有一个房间号为 roomId_i 的房间且它的面积为 size_i 。每一个房间号 roomId_i 保证是 独一无二 的。
//
// 同时给你 k 个查询，用二维数组 queries 表示，其中 queries[j] = [preferred_j, minSize_j] 。第 j 个查询的答案是满足如下条件的房间 id ：
//
// - 房间的面积 至少 为 minSize_j ，且
//
// - abs(id - preferred_j) 的值 最小 ，其中 abs(x) 是 x 的绝对值。
//
// 如果差的绝对值有 相等 的，选择 最小 的 id 。如果 没有满足条件的房间 ，答案为 -1 。
//
// 请你返回长度为 k 的数组 answer ，其中 answer[j] 为第 j 个查询的结果。
//
// 示例 1：
//
// 输入：rooms = [[2,2],[1,2],[3,2]], queries = [[3,1],[3,3],[5,2]]
// 输出：[3,-1,3]
// 解释：查询的答案如下：
// 查询 [3,1] ：房间 3 的面积为 2 ，大于等于 1 ，且号码是最接近 3 的，为 abs(3 - 3) = 0 ，所以答案为 3 。
// 查询 [3,3] ：没有房间的面积至少为 3 ，所以答案为 -1 。
// 查询 [5,2] ：房间 3 的面积为 2 ，大于等于 2 ，且号码是最接近 5 的，为 abs(3 - 5) = 2 ，所以答案为 3 。
//
// 示例 2：
//
// 输入：rooms = [[1,4],[2,3],[3,5],[4,1],[5,2]], queries = [[2,3],[2,4],[2,5]]
// 输出：[2,1,3]
// 解释：查询的答案如下：
// 查询 [2,3] ：房间 2 的面积为 3 ，大于等于 3 ，且号码是最接近的，为 abs(2 - 2) = 0 ，所以答案为 2 。
// 查询 [2,4] ：房间 1 和 3 的面积都至少为 4 ，答案为 1 因为它房间编号更小。
// 查询 [2,5] ：房间 3 是唯一面积大于等于 5 的，所以答案为 3 。
//
// 提示：
//
// - n == rooms.length
//
// - 1
//
// - k == queries.length
//
// - 1
//
// - 1
//
// - 1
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