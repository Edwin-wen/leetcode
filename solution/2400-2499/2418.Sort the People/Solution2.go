// ============================================================================
// 2418. 按身高排序 - 方法二：二元组绑定排序
// 【算法思路】
// 将每个人的身高与下标（或姓名）打包为二元组，按身高降序对二元组列表排序。
// 最后按排序后的顺序提取对应姓名组成结果数组返回。
// 【图示推演】
// 以 names = [「Mary」, 「John」, 「Emma」], heights = [180, 165, 170] 为例：
//   打包二元组：[(180, 「Mary」), (165, 「John」), (170, 「Emma」)]
//   按身高降序：[(180, 「Mary」), (170, 「Emma」), (165, 「John」)]
//   提取姓名：[「Mary」, 「Emma」, 「John」]
// 【复杂度分析】
// 时间复杂度：O(n log n)，二元组排序耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储二元组数组。
// ============================================================================

func sortPeople(names []string, heights []int) []string {
	n := len(names)
	arr := make([][2]int, n)
	for i, h := range heights {
		arr[i] = [2]int{h, i}
	}
	// 将 (身高, 下标) 二元组按身高降序排序
	sort.Slice(arr, func(i, j int) bool { return arr[i][0] > arr[j][0] })
	ans := make([]string, n)
	for i, x := range arr {
		// 按排序结果回填姓名数组
		ans[i] = names[x[1]]
	}
	return ans
}