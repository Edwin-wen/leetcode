// ============================================================================
// 1425. 带限制的子序列和 - 方法一：动态规划 + 单调队列
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 k ，请你返回 非空 子序列元素和的最大值，子序列需要满足：子序列中每两个 相邻 的整数 nums[i] 和 nums[j] ，它们在原数组中的下标 i 和 j 满足 i < j 且 j - i <= k 。
//
// 数组的子序列定义为：将数组中的若干个数字删除（可以删除 0 个数字），剩下的数字按照原本的顺序排布。
//
// 示例 1：
//
// 输入：nums = [10,2,-10,5,20], k = 2
// 输出：37
// 解释：子序列为 [10, 2, 5, 20] 。
//
// 示例 2：
//
// 输入：nums = [-1,-2,-3], k = 1
// 输出：-1
// 解释：子序列必须是非空的，所以我们选择最大的数字。
//
// 示例 3：
//
// 输入：nums = [10,-2,-10,-5,20], k = 2
// 输出：23
// 解释：子序列为 [10, -2, -5, 20] 。
//
// 提示：
//
// - 1 <= k <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 【算法思路】
// 定义 f[i] 表示以 nums[i] 结尾的合法非空子序列的最大元素和，转移方程为 f[i] = nums[i] + max(0, max_{i-k <= j < i} f[j])，允许不接任何前缀而单独以 nums[i] 开头。
// 直接枚举窗口 [i - k, i - 1] 会导致 O(n * k) 超时，因此使用单调递减双端队列 q 维护滑动窗口内 f 值的候选下标（队首对应当前窗口内最大的 f 值）。
// 遍历下标 i：先从队首弹出超出距离限制 (i - q.front() > k) 的过期下标；用队首计算 f[i] 并更新全局最大值 ans；再从队尾弹出所有 f 值不大于 f[i] 的下标以维持单调递减性，最后将 i 入队。
// 【图示推演】
// nums = [10, 2, -10, 5, 20], k = 2, 初始哨兵 q=[0], f[0]=0
// i=0 (10):  f[0]=10, ans=10, q=[0]
// i=1 (2):   f[1]=10+2=12, ans=12, 弹出 0 -> q=[1]
// i=2 (-10): f[2]=12-10=2, ans=12 -> q=[1, 2]
// i=3 (5):   f[3]=12+5=17, ans=17, 弹出 2,1 -> q=[3]
// i=4 (20):  f[4]=17+20=37, ans=37 -> 返回 37
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队和出队各一次。
// 空间复杂度：O(n)，用于存储 DP 数组 f 和单调队列 q。
// ============================================================================

func constrainedSubsetSum(nums []int, k int) int {
	q := Deque{}
	q.PushFront(0)
	n := len(nums)
	f := make([]int, n)
	ans := nums[0]
	for i, x := range nums {
		// 移除队首超出滑窗范围 [i-k, i-1] 的下标
		for i-q.Front() > k {
			q.PopFront()
		}
		// 利用队首最大值完成 O(1) 状态转移
		f[i] = max(0, f[q.Front()]) + x
		ans = max(ans, f[i])
		// 保持队列按 f 值单调递减，弹出不优于 f[i] 的队尾
		for !q.Empty() && f[q.Back()] <= f[i] {
			q.PopBack()
		}
		q.PushBack(i)
	}
	return ans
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
