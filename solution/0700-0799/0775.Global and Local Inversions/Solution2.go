// ============================================================================
// 775. 全局倒置与局部倒置 - 方法二：树状数组
//
// 【算法思路】
// 分别实时统计局部倒置与全局倒置的数量差 cnt = 局部倒置数 - 全局倒置数，由于局部倒置一定是全局倒置，一旦 cnt < 0 就可立即判定全局倒置更多并返回 false。
// 遍历 nums[i] 时：若 i < n - 1 且 nums[i] > nums[i+1]，局部倒置加 1；同时利用值域树状数组查询前 i 个元素中 <= nums[i] 的个数 tree.query(nums[i])，则左侧大于 nums[i] 的个数为 i - tree.query(nums[i])（即以 i 为右端点的全局倒置数），从 cnt 中减去。
// 随后在树状数组位置 nums[i] + 1 处执行单点加 1；遍历结束后若 cnt == 0 则返回 true。
//
// 【图示推演】
// 示例：nums = [1, 2, 0]
// i=0, v=1: 无局部增加, 左侧>1有0个 -> cnt=0, 更新 BIT[2]+=1
// i=1, v=2: 2>0 局部+1 -> cnt=1; 左侧>2有0个 -> cnt=1, 更新 BIT[3]+=1
// i=2, v=0: 左侧<=0有0个, 左侧>0有 2-0=2个 -> cnt=1-2=-1 < 0 -> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，每次查询和更新树状数组耗时 O(log n)。
// - 空间复杂度：O(n)，树状数组长度为 n + 1。
// ============================================================================

func isIdealPermutation(nums []int) bool {
	n := len(nums)
	tree := newBinaryIndexedTree(n)
	cnt := 0
	for i, v := range nums {
		// 若相邻逆序则局部倒置计数 +1
		if i < n-1 && v > nums[i+1] {
			cnt++
		}
		// 用树状数组求左侧大于 v 的元素个数，从差值 cnt 中扣除
		cnt -= (i - tree.query(v))
		// 因为局部倒置必为全局倒置，cnt 一旦小于 0 即可提前终止
		if cnt < 0 {
			break
		}
		tree.update(v+1, 1)
	}
	return cnt == 0
}

type BinaryIndexedTree struct {
	n int
	c []int
}

func newBinaryIndexedTree(n int) BinaryIndexedTree {
	c := make([]int, n+1)
	return BinaryIndexedTree{n, c}
}

// 树状数组 update 与 query 模板（1-based 下标）
func (this BinaryIndexedTree) update(x, delta int) {
	for x <= this.n {
		this.c[x] += delta
		x += x & -x
	}
}

func (this BinaryIndexedTree) query(x int) int {
	s := 0
	for x > 0 {
		s += this.c[x]
		x -= x & -x
	}
	return s
}