// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法三：滑动窗口 + 双单调队列
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 limit。
//
// 请你返回 最长非空子数组 的长度，要求该 子数组 中 任意两个元素 之间的差的 绝对值 都 小于或等于 limit。
//
// 示例 1：
//
// 输入： nums = [8,2,4,7], limit = 4
//
// 输出： 2
//
// 解释：
//
// 检查所有子数组，计算每个子数组中任意两个元素之间的最大绝对差：
//
// [8] 的最大绝对差为 |8-8| = 0 <= 4。
//
// [8,2] 的最大绝对差为 |8-2| = 6 > 4。
//
// [8,2,4] 的最大绝对差为 |8-2| = 6 > 4。
//
// [8,2,4,7] 的最大绝对差为 |8-2| = 6 > 4。
//
// [2] 的最大绝对差为 |2-2| = 0 <= 4。
//
// [2,4] 的最大绝对差为 |4-2| = 2 <= 4。
//
// [2,4,7] 的最大绝对差为 |7-2| = 5 > 4。注意，元素对 (2, 7) 并不相邻，但仍然需要进行比较。
//
// [4] 的最大绝对差为 |4-4| = 0 <= 4。
//
// [4,7] 的最大绝对差为 |7-4| = 3 <= 4。
//
// [7] 的最大绝对差为 |7-7| = 0 <= 4。
//
// 因此，最长子数组的长度为 2。
//
// 示例 2：
//
// 输入： nums = [10,1,2,4,7,2], limit = 5
//
// 输出： 4
//
// 解释：
//
// 子数组 [2,4,7,2] 满足条件，因为其中任意两个元素之间的绝对差都不超过 5，最大绝对差为 |7-2| = 5。
//
// 该子数组无法向左扩展，因为 [1,2,4,7,2] 包含元素对 (1, 7)，其绝对差为 |7-1| = 6 > 5。因此，最长子数组的长度为 4。
//
// 示例 3：
//
// 输入： nums = [4,2,2,2,4,4,2,2], limit = 0
//
// 输出： 3
//
// 解释：
//
// 由于 limit = 0，子数组中任意两个元素都必须相等，因此只有由相同元素连续组成的子数组才满足条件。
//
// 满足条件的最长子数组为 [2,2,2]，长度为 3。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 0 <= limit <= 10^9
//
// 【算法思路】
// 用单调递减队列 maxq 维护窗口最大值下标，单调递增队列 minq 维护窗口最小值下标。
// 右指针 r 每次右移一步并将 r 入队；若当前窗口极差超过 limit，则左指针 l 右移一步并弹出已滑出窗口的队首。窗口长度只增不减，最终 n - l 即为最长合法长度。
// 【图示推演】
// nums = [8, 2, 4, 7], limit = 4, 初始 l = 0
// r=0(8): maxq=[0], minq=[0], 差 0 <= 4
// r=1(2): maxq=[0,1], minq=[1], 差 8-2=6 > 4 -> l=1, 弹出 maxq 队首 0
// r=2(4): maxq=[2], minq=[1,2], 差 4-2=2 <= 4
// r=3(7): maxq=[3], minq=[1,2,3], 差 7-2=5 > 4 -> l=2, 弹出 minq 队首 1 -> 返回 4 - 2 = 2
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，每个元素至多入队出队各一次。
// ============================================================================

func longestSubarray(nums []int, limit int) int {
	var maxq, minq Deque
	n := len(nums)
	l := 0
	for r, x := range nums {
		// 维护单调递减队列 maxq 与单调递增队列 minq
		for !maxq.Empty() && nums[maxq.Back()] < x {
			maxq.PopBack()
		}
		for !minq.Empty() && nums[minq.Back()] > x {
			minq.PopBack()
		}
		maxq.PushBack(r)
		minq.PushBack(r)

		// 极差超过 limit 时左边界右移一位并弹出滑出窗口的队首
		if nums[maxq.Front()]-nums[minq.Front()] > limit {
			l++
			if maxq.Front() < l {
				maxq.PopFront()
			}
			if minq.Front() < l {
				minq.PopFront()
			}
		}
	}
	// 窗口长度非递减，n - l 即为最长合法子数组长度
	return n - l
}

type Deque struct{ l, r []int }

func (q Deque) Empty() bool {
	return len(q.l) == 0 && len(q.r) == 0
}

func (q Deque) Size() int {
	return len(q.l) + len(q.r)
}

func (q *Deque) PushFront(v int) {
	q.l = append(q.l, v)
}

func (q *Deque) PushBack(v int) {
	q.r = append(q.r, v)
}

func (q *Deque) PopFront() (v int) {
	if len(q.l) > 0 {
		q.l, v = q.l[:len(q.l)-1], q.l[len(q.l)-1]
	} else {
		v, q.r = q.r[0], q.r[1:]
	}
	return
}

func (q *Deque) PopBack() (v int) {
	if len(q.r) > 0 {
		q.r, v = q.r[:len(q.r)-1], q.r[len(q.r)-1]
	} else {
		v, q.l = q.l[0], q.l[1:]
	}
	return
}

func (q Deque) Front() int {
	if len(q.l) > 0 {
		return q.l[len(q.l)-1]
	}
	return q.r[0]
}

func (q Deque) Back() int {
	if len(q.r) > 0 {
		return q.r[len(q.r)-1]
	}
	return q.l[0]
}

func (q Deque) Get(i int) int {
	if i < len(q.l) {
		return q.l[len(q.l)-1-i]
	}
	return q.r[i-len(q.l)]
}
