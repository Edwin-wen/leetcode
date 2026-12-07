// ============================================================================
// 1696. 跳跃游戏 VI - 方法一：动态规划 + 单调队列优化
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums 和一个整数 k 。
//
// 一开始你在下标 0 处。每一步，你最多可以往前跳 k 步，但你不能跳出数组的边界。也就是说，你可以从下标 i 跳到 [i + 1， min(n - 1, i + k)] 包含 两个端点的任意位置。
//
// 你的目标是到达数组最后一个位置（下标为 n - 1 ），你的 得分 为经过的所有数字之和。
//
// 请你返回你能得到的 最大得分 。
//
// 示例 1：
//
// 输入：nums = [1,-1,-2,4,-7,3], k = 2
// 输出：7
// 解释：你可以选择子序列 [1,-1,4,3] （上面加粗的数字），和为 7 。
//
// 示例 2：
//
// 输入：nums = [10,-5,-2,4,0,3], k = 3
// 输出：17
// 解释：你可以选择子序列 [10,4,3] （上面加粗数字），和为 17 。
//
// 示例 3：
//
// 输入：nums = [1,-5,-20,4,-1,3,-6,-3], k = 2
// 输出：0
//
// 提示：
//
// - 1
//
// - -10^4
//
// 【算法思路】
// 定义 f[i] 为到达下标 i 时的最大得分，状态转移为 f[i] = nums[i] + max_{i-k <= j < i} f[j]。
// 使用单调递减队列 q 维护窗口 [i-k, i-1] 内的下标：队首超出窗口时出队，队首即为最优前驱；算出 f[i] 后从队尾弹出不大于 f[i] 的下标以保持单调性。
// 【图示推演】
// 以 nums = [1, -1, -2, 4, -7, 3], k = 2 为例：
// i=0: f[0]=1,  q=[0(1)]
// i=1: f[1]=0,  q=[0(1), 1(0)]
// i=2: f[2]=-1, q=[0(1), 1(0), 2(-1)]
// i=3: 0 过期出队 -> f[3]=4+f[1]=4, 弹出 2,1 -> q=[3(4)]
// i=4: f[4]=-3, q=[3(4), 4(-3)]
// i=5: f[5]=3+f[3]=7 -> 返回 7
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)，其中 n 为数组长度。
//
// 【语言实现说明】
// Go 标准库无内置双端队列，本实现使用双切片 l/r 手写 Deque 结构支持均摊 O(1) 两端操作。
// ============================================================================

func maxResult(nums []int, k int) int {
	n := len(nums)
	f := make([]int, n)
	q := Deque{}
	q.PushBack(0)
	for i := 0; i < n; i++ {
		// 队首下标滑出跳跃范围 k 时出队
		if i-q.Front() > k {
			q.PopFront()
		}
		// 用队首最优前驱更新 f[i]
		f[i] = nums[i] + f[q.Front()]
		// 从队尾弹出不大于 f[i] 的下标以维持单调递减
		for !q.Empty() && f[i] >= f[q.Back()] {
			q.PopBack()
		}
		q.PushBack(i)
	}
	return f[n-1]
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