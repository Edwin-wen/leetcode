// ============================================================================
// 952. 按公因数计算最大组件大小 - 方法一：试除法分解因数 + 并查集
// 【算法思路】
// 若两两求最大公约数连边，时间复杂度为 O(n^2) 会超时。可将每个数 v 与其所有大于 1 的因数在并查集中合并，这样共享同一公因数的数字会自动连通到同一个集合中。
// 对数组中的每个数 v，用试除法枚举 i 从 2 到 sqrt(v)，若 i 整除 v，则将 v 与 i、v 与 v/i 分别合并。最后遍历 nums 统计每个数所在连通分量根节点的出现频次，最大值即为最大组件大小。
// 【图示推演】
// 例：nums = [4, 6, 15, 35]
// 4 合并 {4,2}；6 合并 {6,2,3} -> {4,6,2,3} 连通
// 15 合并 {15,3,5} -> 与 3 连通；35 合并 {35,5,7} -> 与 5 连通
// 最终 4, 6, 15, 35 均属于同一根节点，最大组件大小为 4。
// 【复杂度分析】
// 时间复杂度：O(n * sqrt(M) * alpha(M))，其中 M = max(nums)。空间复杂度：O(M)。
// ============================================================================

func largestComponentSize(nums []int) int {
	m := slices.Max(nums)
	p := make([]int, m+1)
	for i := range p {
		p[i] = i
	}
	var find func(int) int
	find = func(x int) int {
		// 路径压缩查找根节点
		if p[x] != x {
			p[x] = find(p[x])
		}
		return p[x]
	}
	union := func(a, b int) {
		pa, pb := find(a), find(b)
		if pa != pb {
			p[pa] = pb
		}
	}
	for _, v := range nums {
		i := 2
		// 试除法分解因数，将 v 与其因数 i、v/i 在并查集中合并
		for i <= v/i {
			if v%i == 0 {
				union(v, i)
				union(v, v/i)
			}
			i++
		}
	}
	cnt := make([]int, m+1)
	for _, v := range nums {
		// 统计各连通分量包含的元素个数，取最大值
		t := find(v)
		cnt[t]++
	}
	return slices.Max(cnt)
}