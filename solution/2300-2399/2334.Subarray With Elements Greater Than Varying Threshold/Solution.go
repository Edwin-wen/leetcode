// ============================================================================
// 2334. 元素值大于变化阈值的子数组 - 方法一：排序 + 并查集
// 【算法思路】
// 将所有元素按值从大到小排序后依次激活，并用带大小统计的并查集维护相邻已激活元素组成的连通段。
// 当激活下标 i（值为 v）并与左右已激活的邻居 i-1、i+1 合并后，v 恰好是其所在连通段的最小值。
// 记该连通段长度为 sz = size[find(i)]，若 v > threshold / sz（等价于 v * sz > threshold），则该段即为合法子数组，直接返回 sz。
// 【图示推演】
// nums = [1, 3, 4, 3, 1], threshold = 6
// 降序激活: (4,idx=2) -> 段[2], sz=1, 4 > 6/1? 否
//           (3,idx=1) -> 合并[1,2], sz=2, 3 > 6/2? 否
//           (3,idx=3) -> 合并[1,2,3], sz=3, 3 > 6/3=2? 是 => 返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序占主导，并查集合并近乎 O(n)。
// 空间复杂度：O(n)，并查集数组、排序数组及访问标记均为 O(n)。
// ============================================================================

func validSubarraySize(nums []int, threshold int) int {
	n := len(nums)
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	var find func(int) int
	find = func(x int) int {
		if p[x] != x {
			p[x] = find(p[x])
		}
		return p[x]
	}
	merge := func(a, b int) {
		pa, pb := find(a), find(b)
		if pa == pb {
			return
		}
		p[pa] = pb
		size[pb] += size[pa]
	}

	arr := make([][]int, n)
	for i, v := range nums {
		arr[i] = []int{v, i}
	}
	sort.Slice(arr, func(i, j int) bool {
		// 按元素值从大到小排序，保证激活时 v 为连通块最小值
		return arr[i][0] > arr[j][0]
	})
	vis := make([]bool, n)
	for _, e := range arr {
		v, i := e[0], e[1]
		if i > 0 && vis[i-1] {
			// 合并左侧已激活的相邻元素
			merge(i, i-1)
		}
		if i < n-1 && vis[i+1] {
			merge(i, i+1)
		}
		// 判断当前连通块最小值是否严格大于 threshold / 块大小
		if v > threshold/size[find(i)] {
			return size[find(i)]
		}
		vis[i] = true
	}
	return -1
}