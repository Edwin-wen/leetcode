// ============================================================================
// 850. 矩形面积 II - 方法一：离散化 + 线段树 + 扫描线
// 【题目描述】
// 给你一个轴对齐的二维数组 rectangles 。 对于 rectangle[i] = [x1, y1, x2, y2]，其中 (x_i1, y_i1) 是该矩形 左下角 的坐标， (x_i2, y_i2) 是该矩形 右上角 的坐标。
//
// 计算平面中所有 rectangles 所覆盖的 总面积 。任何被两个或多个矩形覆盖的区域应只计算 一次 。
//
// 返回 总面积 。因为答案可能太大，返回 10^9 + 7 的 模 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：rectangles = [[0,0,2,2],[1,0,2,3],[1,0,3,1]]
// 输出：6
// 解释：如图所示，三个矩形覆盖了总面积为 6 的区域。
// 从(1,1)到(2,2)，绿色矩形和红色矩形重叠。
// 从(1,0)到(2,3)，三个矩形都重叠。
//
// 示例 2：
//
// 输入：rectangles = [[0,0,1000000000,1000000000]]
// 输出：49
// 解释：答案是 10^18 对 (10^9 + 7) 取模的结果， 即 49 。
//
// 提示：
//
// - 1 <= rectangles.length <= 200
//
// - rectanges[i].length = 4
//
// - 0 <= x_i1, y_i1, x_i2, y_i2 <= 10^9
//
// - x_i1 <= x_i2
//
// - y_i1 <= y_i2
//
// - 所有矩阵面积不为 0。
//
// 【算法思路】
// 将每个矩形拆分为左边界入边事件 (x1, y1, y2, +1) 和右边界出边事件 (x2, y1, y2, -1)，按 x 坐标升序扫描。
// 对所有纵坐标 y 去重排序完成离散化，将相邻 y 值构成的基本区间映射为线段树叶子节点，节点维护覆盖次数 cnt 与有效覆盖长度 length。
// 由于同一矩形的 +1 与 -1 事件成对匹配同一区间，修改时无需懒标记下传；每次扫描到新 x 时，用前一竖条内被覆盖的 y 总长度乘以 Δx 累加面积。
//
// 【图示推演】
// rectangles = [[0,0,2,2], [1,0,2,3], [1,0,3,1]]
// 离散 y 坐标: [0, 1, 2, 3] ─> 3 段基本区间 [0,1], [1,2], [2,3]
// x=0 (入 [0,2]): len = 2
// x=1 (入 [0,3],[0,1]): 加上 Δx=1 ─> 面积 += 2*1=2; len 更新为 3
// x=2 (出 [0,2],[0,3]): 加上 Δx=1 ─> 面积 += 3*1=3; len 更新为 1
// x=3 (出 [0,1]): 加上 Δx=1 ─> 面积 += 1*1=1; 总面积 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，共 2n 条扫描线事件，每次线段树区间更新耗时 O(log n)。
// 空间复杂度：O(n)，用于存储事件、离散化数组及线段树节点。
// ============================================================================

func rectangleArea(rectangles [][]int) int {
	var mod int = 1e9 + 7
	segs := [][]int{}
	alls := map[int]bool{}
	for _, e := range rectangles {
		x1, y1, x2, y2 := e[0], e[1], e[2], e[3]
		segs = append(segs, []int{x1, y1, y2, 1})
		segs = append(segs, []int{x2, y1, y2, -1})
		alls[y1] = true
		alls[y2] = true
	}
	nums := []int{}
	for v := range alls {
		nums = append(nums, v)
	}
	sort.Ints(nums)
	sort.Slice(segs, func(i, j int) bool { return segs[i][0] < segs[j][0] })
	m := map[int]int{}
	for i, v := range nums {
		m[v] = i
	}
	tree := newSegmentTree(nums)
	ans := 0
	for i, e := range segs {
		x, y1, y2, k := e[0], e[1], e[2], e[3]
		// 按相邻扫描线的横坐标差乘以当前树根维护的覆盖总长累加面积
		if i > 0 {
			ans += tree.query() * (x - segs[i-1][0])
			ans %= mod
		}
		// 对离散化后的区间 [m[y1], m[y2]-1] 增减覆盖次数 k
		tree.modify(1, m[y1], m[y2]-1, k)
	}
	return ans
}

type node struct {
	l      int
	r      int
	cnt    int
	length int
}

type segmentTree struct {
	tr   []*node
	nums []int
}

func newSegmentTree(nums []int) *segmentTree {
	n := len(nums) - 1
	tr := make([]*node, n<<2)
	for i := range tr {
		tr[i] = &node{}
	}
	t := &segmentTree{tr, nums}
	t.build(1, 0, n-1)
	return t
}

func (t *segmentTree) build(u, l, r int) {
	t.tr[u].l, t.tr[u].r = l, r
	if l == r {
		return
	}
	mid := (l + r) >> 1
	t.build(u<<1, l, mid)
	t.build(u<<1|1, mid+1, r)
}

// 线段树区间修改，无需懒标记即可直接维护覆盖计数
func (t *segmentTree) modify(u, l, r, k int) {
	if t.tr[u].l >= l && t.tr[u].r <= r {
		t.tr[u].cnt += k
	} else {
		mid := (t.tr[u].l + t.tr[u].r) >> 1
		if l <= mid {
			t.modify(u<<1, l, r, k)
		}
		if r > mid {
			t.modify(u<<1|1, l, r, k)
		}
	}
	t.pushup(u)
}

func (t *segmentTree) query() int {
	return t.tr[1].length
}

// 当 cnt > 0 时当前区间全部被覆盖，直接按离散化坐标差计算 length
func (t *segmentTree) pushup(u int) {
	if t.tr[u].cnt > 0 {
		t.tr[u].length = t.nums[t.tr[u].r+1] - t.nums[t.tr[u].l]
	} else if t.tr[u].l == t.tr[u].r {
		t.tr[u].length = 0
	} else {
		t.tr[u].length = t.tr[u<<1].length + t.tr[u<<1|1].length
	}
}