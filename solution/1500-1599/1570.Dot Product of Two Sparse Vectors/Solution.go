// ============================================================================
// 1570. 两个稀疏向量的点积 - 方法一：哈希表
// 【算法思路】
// 1. 稀疏向量中绝大多数元素为 0，构造时仅将非零元素以「下标 -> 值」存入哈希表 d。
// 2. 计算点积时，比较两个哈希表的大小，总是遍历非零项更少的表 a，查询表 b 中是否存在相同下标。
// 3. 若存在则将两值乘积累加到结果中，跳过所有至少一侧为 0 的位置。
// 【图示推演】
// 以 nums1 = [1, 0, 0, 2, 3], nums2 = [0, 3, 0, 4, 0] 为例：
//   v1.d = {0:1, 3:2, 4:3} (len=3), v2.d = {1:3, 3:4} (len=2)
//   遍历较短的 v2.d：下标 1 不在 v1.d；下标 3 命中 -> ans += 4 * 2 = 8
//   返回点积 8
// 【复杂度分析】
// 时间复杂度：构造 O(n)，点积 O(min(L1, L2))；空间复杂度：O(L)，其中 L 为非零元素个数。
// ============================================================================

type SparseVector struct {
	d map[int]int
}

func Constructor(nums []int) SparseVector {
	d := map[int]int{}
	for i, x := range nums {
		// 过滤零元素，仅将非零项存入哈希表
		if x != 0 {
			d[i] = x
		}
	}
	return SparseVector{d}
}

// Return the dotProduct of two sparse vectors
func (this *SparseVector) dotProduct(vec SparseVector) (ans int) {
	a, b := this.d, vec.d
	// 交换使 a 为较短的哈希表
	if len(a) > len(b) {
		a, b = b, a
	}
	for i, x := range a {
		// 若另一向量同下标也非零则累加乘积
		if y, has := b[i]; has {
			ans += x * y
		}
	}
	return
}

/**
 * Your SparseVector object will be instantiated and called as such:
 * v1 := Constructor(nums1);
 * v2 := Constructor(nums2);
 * ans := v1.dotProduct(v2);
 */