// ============================================================================
// 373. 查找和最小的 K 对数字 - 方法一：多路归并（最小堆）
//
// 【题目描述】
// 给定两个以 非递减顺序排列 的整数数组 nums1 和 nums2 , 以及一个整数 k 。
//
// 定义一对值 (u,v)，其中第一个元素来自 nums1，第二个元素来自 nums2 。
//
// 请找到和最小的 k 个数对 (u_1,v_1), (u_2,v_2) ... (u_k,v_k) 。
//
// 示例 1:
//
// 输入: nums1 = [1,7,11], nums2 = [2,4,6], k = 3
// 输出: [[1,2],[1,4],[1,6]]
// 解释: 返回序列中的前 3 对数：
// [1,2],[1,4],[1,6],[7,2],[7,4],[11,2],[7,6],[11,4],[11,6]
//
// 示例 2:
//
// 输入: nums1 = [1,1,2], nums2 = [1,2,3], k = 2
// 输出: [[1,1],[1,1]]
// 解释: 返回序列中的前 2 对数：
// [1,1],[1,1],[1,2],[2,1],[1,2],[2,2],[1,3],[1,3],[2,3]
//
// 提示:
//
// - 1 <= nums1.length, nums2.length <= 10^5
//
// - -10^9 <= nums1[i], nums2[i] <= 10^9
//
// - nums1 和 nums2 均为 升序排列
//
// - 1 <= k <= 10^4
//
// - k <= nums1.length * nums2.length
//
// 【算法思路】
// 由于 nums1 和 nums2 均按非递减顺序排列，固定第一个下标 i 时，数对 (nums1[i], nums2[j]) 的和随 j 单调递增。
// 这相当于有 m 个已排好序的有序列表，第 i 个列表由 (nums1[i], nums2[0]), (nums1[i], nums2[1]), ... 构成，
// 只需执行类似「合并 k 个有序链表」的多路归并过程，找出前 k 个最小的数对。
// 具体做法：先将前 min(k, len(nums1)) 行的首元素下标对 (i, 0) 放入最小堆（按 nums1[i] + nums2[j] 排序）；
// 每次从堆顶弹出和最小的数对 (i, j) 收入结果，若 j + 1 < len(nums2)，再将同行下一个候选 (i, j + 1) 入堆，重复至多 k 次。
//
// 【图示推演】
// 示例 nums1 = [1, 7, 11], nums2 = [2, 4, 6], k = 3：
//   初始最小堆：[(1+2, i=0, j=0), (7+2, i=1, j=0), (11+2, i=2, j=0)]
//   1) 弹出 (0, 0) -> 输出 [1, 2]，压入 (0, 1)（和 1+4=5）
//   2) 弹出 (0, 1) -> 输出 [1, 4]，压入 (0, 2)（和 1+6=7）
//   3) 弹出 (0, 2) -> 输出 [1, 6]，j+1==3 越界不压入 -> 已得 3 对，结束。
//
// 【复杂度分析】
// 时间复杂度：O(k log(min(k, m)))，堆大小不超过 min(k, m)，最多弹出和压入 k 次；空间复杂度：O(min(k, m))，用于优先队列。
//
// 【语言实现说明】
// nums1 本身升序排列，因此初始直接顺序追加 {i, 0} 后切片天然满足小顶堆性质，无需再调用 heap.Init。
// ============================================================================

func kSmallestPairs(nums1, nums2 []int, k int) (ans [][]int) {
	m, n := len(nums1), len(nums2)
	h := hp{nil, nums1, nums2}
	// 将前 min(k, m) 行的首元素压入切片（因 nums1 升序，天然满足小顶堆序）
	for i := 0; i < k && i < m; i++ {
		h.data = append(h.data, pair{i, 0})
	}
	for h.Len() > 0 && len(ans) < k {
		// 每次弹出和最小的下标对并加入答案
		p := heap.Pop(&h).(pair)
		i, j := p.i, p.j
		ans = append(ans, []int{nums1[i], nums2[j]})
		// 若同一行还有下一列元素，则将其入堆参与后续竞争
		if j+1 < n {
			heap.Push(&h, pair{i, j + 1})
		}
	}
	return
}

type pair struct{ i, j int }
type hp struct {
	data         []pair
	nums1, nums2 []int
}

func (h hp) Len() int { return len(h.data) }
func (h hp) Less(i, j int) bool {
	a, b := h.data[i], h.data[j]
	return h.nums1[a.i]+h.nums2[a.j] < h.nums1[b.i]+h.nums2[b.j]
}
func (h hp) Swap(i, j int) { h.data[i], h.data[j] = h.data[j], h.data[i] }
func (h *hp) Push(v any)   { h.data = append(h.data, v.(pair)) }
func (h *hp) Pop() any     { a := h.data; v := a[len(a)-1]; h.data = a[:len(a)-1]; return v }