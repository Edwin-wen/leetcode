// ============================================================================
// 699. 掉落的方块 - 方法一：动态开点线段树（区间覆盖 + 区间最大值）
//
// 【题目描述】
// 在二维平面上的 x 轴上，放置着一些方块。
//
// 给你一个二维整数数组 positions ，其中 positions[i] = [left_i, sideLength_i] 表示：第 i 个方块边长为 sideLength_i ，其左侧边与 x 轴上坐标点 left_i 对齐。
//
// 每个方块都从一个比目前所有的落地方块更高的高度掉落而下。方块沿 y 轴负方向下落，直到着陆到 另一个正方形的顶边 或者是 x 轴上 。一个方块仅仅是擦过另一个方块的左侧边或右侧边不算着陆。一旦着陆，它就会固定在原地，无法移动。
//
// 在每个方块掉落后，你必须记录目前所有已经落稳的 方块堆叠的最高高度 。
//
// 返回一个整数数组 ans ，其中 ans[i] 表示在第 i 块方块掉落后堆叠的最高高度。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：positions = [[1,2],[2,3],[6,1]]
// 输出：[2,5,5]
// 解释：
// 第 1 个方块掉落后，最高的堆叠由方块 1 组成，堆叠的最高高度为 2 。
// 第 2 个方块掉落后，最高的堆叠由方块 1 和 2 组成，堆叠的最高高度为 5 。
// 第 3 个方块掉落后，最高的堆叠仍然由方块 1 和 2 组成，堆叠的最高高度为 5 。
// 因此，返回 [2, 5, 5] 作为答案。
//
// 示例 2：
//
// 输入：positions = [[100,100],[200,100]]
// 输出：[100,100]
// 解释：
// 第 1 个方块掉落后，最高的堆叠由方块 1 组成，堆叠的最高高度为 100 。
// 第 2 个方块掉落后，最高的堆叠可以由方块 1 组成也可以由方块 2 组成，堆叠的最高高度为 100 。
// 因此，返回 [100, 100] 作为答案。
// 注意，方块 2 擦过方块 1 的右侧边，但不会算作在方块 1 上着陆。
//
// 提示：
//
// - 1 <= positions.length <= 1000
//
// - 1 <= left_i <= 10^8
//
// - 1 <= sideLength_i <= 10^6
//
// 【算法思路】
// 方块 [l, w] 占据水平闭区间 [l, l + w - 1]（注意右端点减 1：题目规定仅擦过侧边不算着陆，因此 [1, 2] 与 [3, 4] 相邻但不重叠）。
// 由于坐标范围可达 10^8 + 10^6（约 10^9），无法直接建立静态线段树数组，因此采用「动态开点线段树 + 懒标记」维护区间最大高度。
// 每当方块 [l, w] 下落时：
// 1) 查询区间 [l, r]（r = l + w - 1）内的当前最高高度，加上自身边长 w 得到该方块落稳后的顶面高度 h；
// 2) 用 h 更新全局最大高度 mx 并记入答案；
// 3) 将区间 [l, r] 整体区间赋值为 h（通过懒标记 add 延迟下传）。
//
// 【图示推演】
// 示例：positions = [[1, 2], [2, 3], [6, 1]]
// 1) 方块 [1, 2] -> 闭区间 [1, 2]：查询 [1, 2]=0 -> h=2 -> 更新 [1, 2]=2, mx=2
// 2) 方块 [2, 3] -> 闭区间 [2, 4]：查询 [2, 4]=2 -> h=2+3=5 -> 更新 [2, 4]=5, mx=5
// 3) 方块 [6, 1] -> 闭区间 [6, 6]：查询 [6, 6]=0 -> h=1 -> 更新 [6, 6]=1, mx=5
// 结果返回：[2, 5, 5]
//
// 【复杂度分析】
// - 时间复杂度：O(n log C)，其中 n 为方块数量，C = 10^9 为值域上界，每次查询与覆盖各需 O(log C) 时间。
// - 空间复杂度：O(n log C)，每次操作至多动态创建 O(log C) 个线段树节点。
// ============================================================================

type node struct {
	left      *node
	right     *node
	l, mid, r int
	v, add    int
}

func newNode(l, r int) *node {
	return &node{
		l:   l,
		r:   r,
		mid: (l + r) >> 1,
	}
}

type segmentTree struct {
	root *node
}

func newSegmentTree() *segmentTree {
	return &segmentTree{
		root: newNode(1, 1e9),
	}
}

func (t *segmentTree) modify(l, r, v int, n *node) {
	if l > r {
		return
	}
	// 完全包含于目标修改区间时直接更新当前高度并设置懒标记
	if n.l >= l && n.r <= r {
		n.v = v
		n.add = v
		return
	}
	// 部分重叠时先下传标记再递归左右子树，最后 pushup 合并最值
	t.pushdown(n)
	if l <= n.mid {
		t.modify(l, r, v, n.left)
	}
	if r > n.mid {
		t.modify(l, r, v, n.right)
	}
	t.pushup(n)
}

func (t *segmentTree) query(l, r int, n *node) int {
	if l > r {
		return 0
	}
	if n.l >= l && n.r <= r {
		return n.v
	}
	// 不能整段返回时先 pushdown 确保子节点高度有效，再取左右最大
	t.pushdown(n)
	v := 0
	if l <= n.mid {
		v = max(v, t.query(l, r, n.left))
	}
	if r > n.mid {
		v = max(v, t.query(l, r, n.right))
	}
	return v
}

func (t *segmentTree) pushup(n *node) {
	n.v = max(n.left.v, n.right.v)
}

func (t *segmentTree) pushdown(n *node) {
	if n.left == nil {
		n.left = newNode(n.l, n.mid)
	}
	if n.right == nil {
		n.right = newNode(n.mid+1, n.r)
	// 动态开点：访问前若左或右子节点为空则即时创建
	}
	if n.add != 0 {
		n.left.add = n.add
		n.right.add = n.add
		n.left.v = n.add
		n.right.v = n.add
		n.add = 0
	}
}

func fallingSquares(positions [][]int) []int {
	ans := make([]int, len(positions))
	t := newSegmentTree()
	mx := 0
	for i, p := range positions {
		// 将边长区间转换为闭区间 [l, l+w-1] 以排除擦边相切情况
		l, w, r := p[0], p[1], p[0]+p[1]-1
		h := t.query(l, r, t.root) + w
		mx = max(mx, h)
		ans[i] = mx
		t.modify(l, r, h, t.root)
	}
	return ans
}