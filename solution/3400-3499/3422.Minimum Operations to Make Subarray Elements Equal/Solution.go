// ============================================================================
// 3422. 将子数组元素变为相等所需的最小操作数 - 方法一：对顶有序集合（滑动窗口中位数）
//
// 【算法思路】
// 将长度为 k 的子数组所有元素变为同一个目标值，最小总操作数在目标值为中位数时取到。
// 维护两个有序集合 l（较小半）与 r（较大半）及其元素和 s1、s2，保持 0 <= |r| - |l| <= 1，则 r 的最小元素 x 即为中位数。
// 窗口达到长度 k 时，代价为 (s2 - x * |r|) + (x * |l| - s1)；随后将滑出窗口的元素 nums[i - k + 1] 从对应集合中删除。
//
// 【图示推演】
// 示例: nums = [4, -3, 2, 1, -4, 6], k = 3
//   窗口 [4,-3,2]  -> l={-3}, r={2,4}, 中位数 x=2, 代价=(6-4)+(2-(-3))=7
//   窗口 [-3,2,1]  -> l={-3}, r={1,2}, 中位数 x=1, 代价=(3-2)+(1-(-3))=5
// 最终最小操作数为 5。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素进出有序集合及平衡调整均为 O(log k)。
// 空间复杂度：O(k)，两个有序集合共存储 k 个窗口元素。
// ============================================================================

func minOperations(nums []int, k int) int64 {
	l := redblacktree.New[int, int]()
	r := redblacktree.New[int, int]()
	// 辅助函数在红黑树中增减元素计数，计数归零时删除键
	merge := func(st *redblacktree.Tree[int, int], x, v int) {
		c, _ := st.Get(x)
		if c+v == 0 {
			st.Remove(x)
		} else {
			st.Put(x, c+v)
		}
	}
	var s1, s2, sz1, sz2 int
	ans := math.MaxInt64
	for i, x := range nums {
		merge(l, x, 1)
		s1 += x
		y := l.Right().Key
		merge(l, y, -1)
		s1 -= y
		merge(r, y, 1)
		s2 += y
		sz2++
		// 维持 sz2 - sz1 <= 1，确保 r 的最小键即为当前窗口中位数
		if sz2-sz1 > 1 {
			y = r.Left().Key
			merge(r, y, -1)
			s2 -= y
			sz2--
			merge(l, y, 1)
			s1 += y
			sz1++
		}
		if j := i - k + 1; j >= 0 {
			// 利用两侧元素和 O(1) 计算到中位数的总距离，并移除滑出窗口的元素
			ans = min(ans, s2-r.Left().Key*sz2+r.Left().Key*sz1-s1)
			if _, ok := r.Get(nums[j]); ok {
				merge(r, nums[j], -1)
				s2 -= nums[j]
				sz2--
			} else {
				merge(l, nums[j], -1)
				s1 -= nums[j]
				sz1--
			}
		}
	}
	return int64(ans)
}
