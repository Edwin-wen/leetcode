// ============================================================================
// 1622. 奇妙序列 - 方法一：动态开点线段树
// 【算法思路】
// append 在末尾插入新值，addAll 与 multAll 对当前前缀 [1, n] 统一做区间加和区间乘，getIndex 做单点查询，可用动态开点线段树在 [1, 10^5] 上维护。
// 每个节点维护区间和 v 以及乘法懒标记 mul、加法懒标记 add（语义为先乘 mul 再加 add）；合并新标记 (m2, a2) 时更新为 mul' = mul * m2，add' = add * m2 + a2，下传时按相同规则作用到左右子节点。
// 【图示推演】
// 以 append(2) -> addAll(3) -> append(7) -> multAll(2) 为例：
// append(2): n=1, modify(1,1, mul=1, add=2) -> [2]
// addAll(3): modify(1,1, mul=1, add=3) -> 节点 [1,1] 变为 5
// append(7): n=2, modify(2,2, mul=1, add=7) -> [5, 7]
// multAll(2): modify(1,2, mul=2, add=0) -> 标记下传后 getIndex(0)=10, getIndex(1)=14
// 【复杂度分析】
// 时间复杂度：单次操作 O(log N)，总复杂度 O(m log N)，其中 N = 10^5，m 为操作次数。
// 空间复杂度：O(m log N)，动态开点仅创建访问到的树节点。
// ============================================================================

const mod int64 = 1e9 + 7

type node struct {
	left, right *node
	l, r, mid   int
	v, add, mul int64
}

func newNode(l, r int) *node {
	return &node{l: l, r: r, mid: (l + r) >> 1, mul: 1}
}

type segmentTree struct{ root *node }

func newSegmentTree() *segmentTree {
	return &segmentTree{root: newNode(1, 100001)}
}

func (t *segmentTree) modify(l, r int, mul, add int64, o *node) {
	if l > r {
		return
	}
	if o.l >= l && o.r <= r {
		t.apply(o, mul, add)
		return
	}
	t.pushdown(o)
	if l <= o.mid {
		t.modify(l, r, mul, add, o.left)
	}
	if r > o.mid {
		t.modify(l, r, mul, add, o.right)
	}
	t.pushup(o)
}

func (t *segmentTree) query(l, r int, o *node) int64 {
	if l > r {
		return 0
	}
	if o.l >= l && o.r <= r {
		return o.v
	}
	t.pushdown(o)
	var v int64
	if l <= o.mid {
		v = (v + t.query(l, r, o.left)) % mod
	}
	if r > o.mid {
		v = (v + t.query(l, r, o.right)) % mod
	}
	return v
}

func (t *segmentTree) apply(o *node, mul, add int64) {
	// 按先乘后加规则更新区间和及复合懒标记
	o.v = (o.v*mul + int64(o.r-o.l+1)*add) % mod
	o.add = (o.add*mul + add) % mod
	o.mul = o.mul * mul % mod
}

func (t *segmentTree) pushup(o *node) {
	o.v = (o.left.v + o.right.v) % mod
}

func (t *segmentTree) pushdown(o *node) {
	if o.left == nil {
		o.left = newNode(o.l, o.mid)
	}
	if o.right == nil {
		o.right = newNode(o.mid+1, o.r)
	}
	if o.add != 0 || o.mul != 1 {
		// 动态开点后下传乘加懒标记给左右子树
		t.apply(o.left, o.mul, o.add)
		t.apply(o.right, o.mul, o.add)
		o.add, o.mul = 0, 1
	}
}

type Fancy struct {
	n    int
	tree *segmentTree
}

func Constructor() Fancy {
	return Fancy{tree: newSegmentTree()}
}

func (f *Fancy) Append(val int) {
	f.n++
	f.tree.modify(f.n, f.n, 1, int64(val), f.tree.root)
}

func (f *Fancy) AddAll(inc int) {
	f.tree.modify(1, f.n, 1, int64(inc), f.tree.root)
}

func (f *Fancy) MultAll(m int) {
	// 对当前前缀 [1, n] 应用乘法标记 m
	f.tree.modify(1, f.n, int64(m), 0, f.tree.root)
}

func (f *Fancy) GetIndex(idx int) int {
	if idx >= f.n {
		return -1
	}
	return int(f.tree.query(idx+1, idx+1, f.tree.root))
}
