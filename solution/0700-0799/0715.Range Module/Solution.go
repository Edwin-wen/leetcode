// ============================================================================
// 715. Range 模块 - 方法一：动态开点线段树
//
// 【题目描述】
// Range模块是跟踪数字范围的模块。设计一个数据结构来跟踪表示为 半开区间 的范围并查询它们。
//
// 半开区间 [left, right) 表示所有 left <= x < right 的实数 x 。
//
// 实现 RangeModule 类:
//
// - RangeModule() 初始化数据结构的对象。
//
// - void addRange(int left, int right) 添加 半开区间 [left, right)，跟踪该区间中的每个实数。添加与当前跟踪的数字部分重叠的区间时，应当添加在区间 [left, right) 中尚未跟踪的任何数字到该区间中。
//
// - boolean queryRange(int left, int right) 只有在当前正在跟踪区间 [left, right) 中的每一个实数时，才返回 true ，否则返回 false 。
//
// - void removeRange(int left, int right) 停止跟踪 半开区间 [left, right) 中当前正在跟踪的每个实数。
//
// 示例 1：
//
// 输入
// ["RangeModule", "addRange", "removeRange", "queryRange", "queryRange", "queryRange"]
// [[], [10, 20], [14, 16], [10, 14], [13, 15], [16, 17]]
// 输出
// [null, null, null, true, false, true]
//
// 解释
// RangeModule rangeModule = new RangeModule();
// rangeModule.addRange(10, 20);
// rangeModule.removeRange(14, 16);
// rangeModule.queryRange(10, 14); 返回 true （区间 [10, 14) 中的每个数都正在被跟踪）
// rangeModule.queryRange(13, 15); 返回 false（未跟踪区间 [13, 15) 中像 14, 14.03, 14.17 这样的数字）
// rangeModule.queryRange(16, 17); 返回 true （尽管执行了删除操作，区间 [16, 17) 中的数字 16 仍然会被跟踪）
//
// 提示：
//
// - 1 <= left < right <= 10^9
//
// - 在单个测试用例中，对 addRange 、 queryRange 和 removeRange 的调用总数不超过 10^4 次
//
// 【算法思路】
// 题目中区间端点范围为 [1, 10^9]，直接开静态数组无法容纳；而且每个操作针对实数半开区间 [left, right)。由于所有端点均为整数，对于实数半开区间 [left, right) 上的连续整数点覆盖问题，恰好等价于维护离散整数闭区间 [left, right - 1] 是否被完全覆盖。
// 使用「动态开点线段树 + 懒标记」维护区间覆盖状态：
// - 节点布尔值 v 表示该节点对应整段区间是否「全部」处于跟踪状态（父节点 v = left.v && right.v）；
// - 懒标记 add 取值 1（整段覆盖）、-1（整段清空）或 0（无待下传标记）；
// - addRange / removeRange 分别调用 modify(left, right - 1, 1 / -1) 区间赋值并向上 pushup；
// - queryRange 调用 query(left, right - 1)，命中整段直接返回 node.v，否则下传懒标记并将左右子区间查询结果按逻辑与（&&）合并。
//
// 【图示推演】
// 示例：addRange(10, 20) -> removeRange(14, 16) -> queryRange(10, 14) -> queryRange(13, 15)
// 转为整数闭区间操作：
// 1) modify(10, 19, +1): [10, 19] 置为 true
// 2) modify(14, 15, -1): [10, 13]=true, [14, 15]=false, [16, 19]=true
// 3) query(10, 13): 全部覆盖 -> true
// 4) query(13, 14): 13 为 true 且 14 为 false -> true && false = false
//
// 【复杂度分析】
// - 时间复杂度：每次 addRange、queryRange、removeRange 耗时均为 O(log C)，其中 C = 10^9 为值域上界。
// - 空间复杂度：O(m log C)，其中 m 为操作次数，每次操作最多动态开出 O(log C) 个新节点。
// ============================================================================

const N int = 1e9

type node struct {
	lch   *node
	rch   *node
	added bool
	lazy  int
}

type segmentTree struct {
	root *node
}

func newSegmentTree() *segmentTree {
	return &segmentTree{
		root: new(node),
	}
}

func (t *segmentTree) update(n *node, l, r, i, j, x int) {
	// 节点区间完全落入修改范围时直接更新覆盖标志与懒标记
	if l >= i && r <= j {
		n.added = x == 1
		n.lazy = x
		return
	}
	t.pushdown(n)
	m := int(uint(l+r) >> 1)
	if i <= m {
		t.update(n.lch, l, m, i, j, x)
	}
	if j > m {
		t.update(n.rch, m+1, r, i, j, x)
	}
	t.pushup(n)
}

func (t *segmentTree) query(n *node, l, r, i, j int) bool {
	// 节点完全包含于查询区间时返回该段是否全被覆盖
	if l >= i && r <= j {
		return n.added
	}
	t.pushdown(n)
	v := true
	m := int(uint(l+r) >> 1)
	if i <= m {
		v = v && t.query(n.lch, l, m, i, j)
	}
	if j > m {
		v = v && t.query(n.rch, m+1, r, i, j)
	}
	return v
}

func (t *segmentTree) pushup(n *node) {
	// 父区间完全覆盖等价于左右子区间同时完全覆盖
	n.added = n.lch.added && n.rch.added
}

func (t *segmentTree) pushdown(n *node) {
	// 动态开点按需创建子节点并下传区间置位/清空懒标记
	if n.lch == nil {
		n.lch = new(node)
	}
	if n.rch == nil {
		n.rch = new(node)
	}
	if n.lazy != 0 {
		n.lch.added = n.lazy == 1
		n.rch.added = n.lazy == 1
		n.lch.lazy = n.lazy
		n.rch.lazy = n.lazy
		n.lazy = 0
	}
}

type RangeModule struct {
	t *segmentTree
}

func Constructor() RangeModule {
	return RangeModule{
		t: newSegmentTree(),
	}
}

func (this *RangeModule) AddRange(left int, right int) {
	// 半开区间 [left, right) 映射为闭区间 [left, right-1]
	this.t.update(this.t.root, 1, N, left, right-1, 1)
}

func (this *RangeModule) QueryRange(left int, right int) bool {
	return this.t.query(this.t.root, 1, N, left, right-1)
}

func (this *RangeModule) RemoveRange(left int, right int) {
	this.t.update(this.t.root, 1, N, left, right-1, -1)
}

/**
 * Your RangeModule object will be instantiated and called as such:
 * obj := Constructor();
 * obj.AddRange(left,right);
 * param_2 := obj.QueryRange(left,right);
 * obj.RemoveRange(left,right);
 */