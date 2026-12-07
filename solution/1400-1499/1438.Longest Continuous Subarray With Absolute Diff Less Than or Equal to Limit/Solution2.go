// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法二：二分查找 + 单调队列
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
// 合法子数组长度具有单调性：若存在长度为 k 的合法子数组，则必存在更短的合法子数组，因此可二分答案长度 k。
// 判定函数 check(k) 使用两个单调双端队列分别维护定长 k 滑动窗口的最大值与最小值下标，检查是否存在某窗口满足 max - min <= limit。
// 【图示推演】
// nums = [10, 1, 2, 4, 7, 2], limit = 5, 二分区间 [1, 6]
// mid = 4: 检查长 4 窗口 -> [2, 4, 7, 2] 极差 7 - 2 = 5 <= 5 -> check(4) = true, l = 4
// mid = 5: 检查长 5 窗口 -> [10,1,2,4,7](9), [1,2,4,7,2](6) 均 > 5 -> check(5) = false, r = 4
// 最终返回 l = 4
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

func longestSubarray(nums []int, limit int) int {
	l, r := 0, len(nums)
	check := func(k int) bool {
		minq := Deque{}
		maxq := Deque{}
		for i, x := range nums {
			// 弹出滑出长度为 k 窗口的队首下标
			for !minq.Empty() && i-minq.Front()+1 > k {
				minq.PopFront()
			}
			for !maxq.Empty() && i-maxq.Front()+1 > k {
				maxq.PopFront()
			}
			// 维护单调递增/递减双端队列
			for !minq.Empty() && nums[minq.Back()] >= x {
				minq.PopBack()
			}
			for !maxq.Empty() && nums[maxq.Back()] <= x {
				maxq.PopBack()
			}
			minq.PushBack(i)
			maxq.PushBack(i)
			// 检查当前长度为 k 的窗口极差是否不超过 limit
			if i >= k-1 && nums[maxq.Front()]-nums[minq.Front()] <= limit {
				return true
			}
		}
		return false
	}
	for l < r {
		// 二分答案长度 mid，可行则向右收缩
		mid := (l + r + 1) >> 1
		if check(mid) {
			l = mid
		} else {
			r = mid - 1
		}
	}
	return l
}

// template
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