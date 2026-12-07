// ============================================================================
// 3454. 分割正方形 II - 方法一：扫描线 + 线段树
//
// 【算法思路】
// 与 I 不同，重叠区域只统计一次，属于经典的矩形面积并问题。将每个正方形拆成下边 (y1, x1, x2, +1) 与上边 (y2, x1, x2, -1) 两条扫描事件并按 y 升序排序。
// 对所有 x 坐标离散化并建立线段树，每个节点维护区间被覆盖次数 cnt 与有效覆盖长度 length；无需懒标记，pushup 时若 cnt > 0 则 length 为整段实际长度，否则由左右子节点合并。
// 第一遍扫描累加相邻事件间面积 (y - y0) * tree.query() 得到总并面积 area；第二遍扫描在累计面积首次达到 target = area / 2 时，按当前覆盖长度线性插值返回 y0 + (target - area) / curLen。
//
// 【图示推演】
// 示例: squares = [[0, 0, 2], [1, 1, 1]]
// 离散化 x = [0, 1, 2], 事件按 y 排序: y=0(+[0,2]), y=1(+[1,2]), y=2(-[0,2], -[1,2])
//   [0, 1]: 覆盖长度 2, 面积增量 2
//   [1, 2]: 覆盖长度 2, 面积增量 2 -> 总并面积 4, target = 2
// 第二遍扫描在 y=1 处累计面积刚好达 2 -> 返回 1.00000。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序事件点及 2n 次线段树区间更新均为 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化坐标、事件列表与线段树节点。
// ============================================================================

type Node struct {
	l, r   int
	cnt    int
	length int
}

type SegmentTree struct {
	tr   []Node
	nums []int
}

func NewSegmentTree(nums []int) *SegmentTree {
	n := len(nums) - 1
	tr := make([]Node, n<<2)
	t := &SegmentTree{tr: tr, nums: nums}
	t.build(1, 0, n-1)
	return t
}

func (t *SegmentTree) build(u, l, r int) {
	t.tr[u].l = l
	t.tr[u].r = r
	if l != r {
		mid := (l + r) >> 1
		t.build(u<<1, l, mid)
		t.build(u<<1|1, mid+1, r)
	}
}

func (t *SegmentTree) modify(u, l, r, k int) {
	if l > r {
		return
	}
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

func (t *SegmentTree) pushup(u int) {
	// 若当前区间被完全覆盖至少一次，取实际长度；否则由左右子节点合并
	if t.tr[u].cnt > 0 {
		t.tr[u].length = t.nums[t.tr[u].r+1] - t.nums[t.tr[u].l]
	} else if t.tr[u].l == t.tr[u].r {
		t.tr[u].length = 0
	} else {
		t.tr[u].length = t.tr[u<<1].length + t.tr[u<<1|1].length
	}
}

func (t *SegmentTree) query() int {
	return t.tr[1].length
}

func separateSquares(squares [][]int) float64 {
	pos := make(map[int]bool)
	xs := make([]int, 0)
	segs := make([][]int, 0, len(squares)*2)
	for _, sq := range squares {
		x1, y1, l := sq[0], sq[1], sq[2]
		x2, y2 := x1+l, y1+l
		if !pos[x1] {
			pos[x1] = true
			xs = append(xs, x1)
		}
		if !pos[x2] {
			pos[x2] = true
			xs = append(xs, x2)
		}
		segs = append(segs, []int{y1, x1, x2, 1})
		segs = append(segs, []int{y2, x1, x2, -1})
	}
	sort.Slice(segs, func(i, j int) bool { return segs[i][0] < segs[j][0] })
	sort.Ints(xs)
	tree := NewSegmentTree(xs)
	d := make(map[int]int, len(xs))
	for i, x := range xs {
		d[x] = i
	}
	area := 0.0
	y0 := 0
	// 第一遍扫描线：累加各水平条带面积求总并面积
	for _, s := range segs {
		y, x1, x2, k := s[0], s[1], s[2], s[3]
		area += float64(y-y0) * float64(tree.query())
		tree.modify(1, d[x1], d[x2]-1, k)
		y0 = y
	}
	target := area / 2.0
	area = 0.0
	y0 = 0
	for _, s := range segs {
		y, x1, x2, k := s[0], s[1], s[2], s[3]
		curLen := tree.query()
		t := float64(y-y0) * float64(curLen)
		// 第二遍扫描线：定位跨越 target 的条带并线性插值返回精确 y
		if area+t >= target {
			return float64(y0) + (target-area)/float64(curLen)
		}
		area += t
		tree.modify(1, d[x1], d[x2]-1, k)
		y0 = y
	}
	return 0.0
}
