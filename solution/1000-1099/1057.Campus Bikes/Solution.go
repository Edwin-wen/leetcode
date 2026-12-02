// ============================================================================
// 1057. 校园自行车分配 - 方法一：全对枚举 + 三元组排序
//
// 【算法思路】
// 题目要求优先分配曼哈顿距离最小的人车对；距离相同时选工人编号更小者；再相同时选自行车编号更小者。
// 枚举全部 n * m 个工人与自行车的组合，构造三元组 (dist, i, j) 并按字典序升序排列，然后依次扫描并用两个布尔数组保证每人、每车最多只被分配一次。
//
// 【图示推演】
// workers = [[0,0],[2,1]], bikes = [[1,2],[3,3]]
// 枚举全部距离三元组 (dist, worker, bike)：
//   (2, 1, 0), (3, 0, 0), (3, 1, 1), (6, 0, 1)  (排序后)
// 依次分配: (2,1,0)->工人1配车0; (3,0,0)车0已用跳过; (3,1,1)人1已配跳过; (6,0,1)->工人0配车1
// 最终返回 ans = [1, 0]
//
// 【复杂度分析】
// 时间复杂度：O(nm log(nm))，排序全部人车对占主导；空间复杂度：O(nm)。
// ============================================================================

func assignBikes(workers [][]int, bikes [][]int) []int {
	n, m := len(workers), len(bikes)
	type tuple struct{ d, i, j int }
	arr := make([]tuple, n*m)
	for i, k := 0, 0; i < n; i++ {
		for j := 0; j < m; j++ {
			// 计算每对工人和自行车的曼哈顿距离
			d := abs(workers[i][0]-bikes[j][0]) + abs(workers[i][1]-bikes[j][1])
			arr[k] = tuple{d, i, j}
			k++
		}
	}
	// 按距离、工人下标、自行车下标的优先级升序排序
	sort.Slice(arr, func(i, j int) bool {
		if arr[i].d != arr[j].d {
			return arr[i].d < arr[j].d
		}
		if arr[i].i != arr[j].i {
			return arr[i].i < arr[j].i
		}
		return arr[i].j < arr[j].j
	})
	vis1, vis2 := make([]bool, n), make([]bool, m)
	ans := make([]int, n)
	for _, e := range arr {
		i, j := e.i, e.j
		// 按序贪心匹配尚未被占用的工人与自行车
		if !vis1[i] && !vis2[j] {
			vis1[i], vis2[j] = true, true
			ans[i] = j
		}
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}