// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法三：滑动窗口 + 双单调队列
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
