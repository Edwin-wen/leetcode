// ============================================================================
// 1998. 数组的最大公因数排序 - 方法一：埃氏筛质因数分解 + 并查集
// 【算法思路】
// 若两个数最大公因数大于 1，则它们共享至少一个质因子，可通过交换连通；由传递性，所有共享质因子链条的数同属一个可任意重排的连通块。
// 先用埃氏筛预处理 2..max(nums) 中每个数的所有质因子，再使用并查集将数组中的每个数与其各个质因子合并。
// 最后将原数组排序得到目标数组 s，逐位检查：若 s[i] != nums[i] 且两者不在同一连通块，则无法排序，返回 false。
// 【图示推演】
// 以 nums = [7, 21, 3] 为例，排序目标 s = [3, 7, 21]：
//   质因子：f[7]=[7], f[21]=[3,7], f[3]=[3]
//   并查集合并：7─7, 21─3, 21─7, 3─3  ==>  连通块 {3, 7, 21}
//   逐位校验：i=0(7↔3 同块), i=1(21↔7 同块), i=2(3↔21 同块) ==> true
// 【复杂度分析】
// 时间复杂度：O(M log log M + n log n + n log M * α(M))，其中 M = max(nums)，n = nums.length。
// 空间复杂度：O(M log log M + n)。
// ============================================================================

var p []int

func gcdSort(nums []int) bool {
	n := 100010
	p = make([]int, n)
	for i := 0; i < n; i++ {
		// 初始化并查集，每个节点的父节点指向自身
		p[i] = i
	}
	mx := 0
	for _, num := range nums {
		mx = max(mx, num)
	}
	f := make([][]int, mx+1)
	for i := 2; i <= mx; i++ {
		if len(f[i]) > 0 {
			continue
		}
		for j := i; j <= mx; j += i {
			// 埃氏筛预处理：为每个数 j 记录其质因子 i
			f[j] = append(f[j], i)
		}
	}
	for _, i := range nums {
		for _, j := range f[i] {
			// 将数值 i 与其各个质因子 j 在并查集中合并
			p[find(i)] = find(j)
		}
	}
	s := make([]int, len(nums))
	for i, num := range nums {
		s[i] = num
	}
	sort.Ints(s)
	for i, num := range nums {
		// 校验排序后每个位置的目标值与原值是否连通
		if s[i] != num && find(s[i]) != find(num) {
			return false
		}
	}
	return true
}

func find(x int) int {
	if p[x] != x {
		// 路径压缩查找根节点
		p[x] = find(p[x])
	}
	return p[x]
}