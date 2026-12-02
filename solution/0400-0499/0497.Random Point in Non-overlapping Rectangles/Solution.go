// ============================================================================
// 497. 非重叠矩形中的随机点 - 方法一：前缀和 + 二分查找
//
// 【算法思路】
// 各矩形互不重叠且边长按包含整数点数 (x2 - x1 + 1) * (y2 - y1 + 1) 计算权重，先构造整数点个数的前缀和数组 s，保证矩形被抽中的概率严格正比于其包含的整点数。
// 每次调用 pick() 时在 [1, total] 内等概率随机取整数 v，二分查找第一个前缀和大于等于 v 的矩形，再在该矩形的 [x1, x2] 与 [y1, y2] 范围内分别独立均匀随机生成坐标。
//
// 【图示推演】
// 假设矩形 0 含 4 个整点、矩形 1 含 6 个整点：
// 前缀和 s = [0, 4, 10]，总整点数 = 10
// 随机抽 v in [1, 10]：若 v in [1..4] 二分落入矩形 0；若 v in [5..10] 落入矩形 1
// 再在选中矩形的横纵整点区间内分别随机抽样 x、y 即可保证全局所有整点等概率
//
// 【复杂度分析】
// 初始化时间复杂度 O(n)，单次 pick() 时间复杂度 O(log n)，空间复杂度 O(n)。
// ============================================================================

type Solution struct {
	s     []int
	rects [][]int
}

func Constructor(rects [][]int) Solution {
	n := len(rects)
	s := make([]int, n+1)
	for i, v := range rects {
		// 计算各矩形的整数点数并构建前缀和切片 s
		s[i+1] = s[i] + (v[2]-v[0]+1)*(v[3]-v[1]+1)
	}
	return Solution{s, rects}
}

func (this *Solution) Pick() []int {
	n := len(this.rects)
	// 在 [1, s[n]] 范围内随机采样 v，再用二分定位第一个满足 s[mid] >= v 的下标
	v := 1 + rand.Intn(this.s[len(this.s)-1])
	left, right := 0, n
	for left < right {
		mid := (left + right) >> 1
		if this.s[mid] >= v {
			right = mid
		} else {
			left = mid + 1
		}
	}
	rect := this.rects[left-1]
	// 在选定矩形的整数边界内等概率采样二维点
	x, y := rect[0]+rand.Intn(rect[2]-rect[0]+1), rect[1]+rand.Intn(rect[3]-rect[1]+1)
	return []int{x, y}
}