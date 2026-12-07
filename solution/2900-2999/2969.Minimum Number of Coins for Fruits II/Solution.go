// ============================================================================
// 2969. 购买水果需要的最少金币数 II - 方法一：动态规划 + 单调队列优化
//
// 【题目描述】
// 你在一个水果超市里，货架上摆满了玲琅满目的奇珍异果。
//
// 给你一个 下标从 1 开始 的数组 prices，其中 prices[i] 表示你购买第 i 个水果所需的硬币数量。
//
// 水果市场有以下优惠活动：
//
// - 如果你用 prices[i] 个硬币购买第 i 个水果， 那么接下来的 i 个水果你都可以免费获得。
//
// 请注意 即使你 可以 免费获得第 j 个水果，你仍然可以用 prices[j] 个硬币来购买它，以获取新的优惠。
//
// 返回 获得所有水果所需的 最小 硬币数量。
//
// 示例 1：
//
// 输入：prices = [3,1,2]
// 输出：4
// 解释：你可以按以下方式获取水果：
// - 用3个硬币购买第1个水果，并且可以免费获得第2个水果。
// - 用1个硬币购买第2个水果，并且可以免费获得第3个水果。
// - 免费获得第三个水果。
// 请注意，即使你可以免费获得第2个水果，你还是购买了它，因为这是更优的选择。
// 可以证明4是获取所有水果所需的最小硬币数量。
//
// 示例 2：
//
// 输入：prices = [1,10,1,1]
// 输出：2
// 解释：你可以按以下方式获取水果：
// - 用1个硬币购买第1个水果，并且可以免费获得第2个水果。
// - 免费获得第2个水果。
// - 用1个硬币购买第3个水果，并且可以免费获得第4个水果。
// - 免费获得第4个水果。
// 可以证明2是获取所有水果所需的最小硬币数量。
//
// 提示：
//
// - 1 <= prices.length <= 10^5
//
// - 1 <= prices[i] <= 10^5
//
// 【算法思路】
// 定义 f[i] 表示从第 i 个水果开始（1-indexed）买完第 i..n 个水果的最少金币数，状态转移为 f[i] = prices[i - 1] + min(f[j])，其中 j ∈ [i + 1, 2i + 1]（当 2i >= n 时无需再买后续水果，直接取 prices[i - 1]）。
// 从后往前倒序计算 f[i] 并原地复用 prices[i - 1] 存储结果；随着 i 减小，转移窗口右边界 2i + 1 单调左移。
// 使用单调递增双端队列 q 维护窗口内下标：先从队首弹出 > 2i + 1 的过期下标，再用队首最小值更新 prices[i - 1]，最后维护队尾单调性并入队 i。
//
// 【图示推演】
// 以 prices = [3, 1, 2], n = 3 为例：
//   i=3: 3 > (3-1)/2=1 -> f[3]=2，队列 q=[3(2)]
//   i=2: 2 > 1         -> f[2]=1，弹出队尾 3(2)>=1，队列 q=[2(1)]
//   i=1: 1 <= 1，窗口 [2,3] 队首为 2(1) -> f[1]=3+1=4，队列 q=[2(1), 1(4)]
//   最终返回 prices[0] = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标最多入队、出队各一次。
// 空间复杂度：O(n)，双端队列最多存储 O(n) 个下标。
// ============================================================================

func minimumCoins(prices []int) int {
	n := len(prices)
	q := Deque{}
	for i := n; i > 0; i-- {
		// 弹出超出转移窗口右边界 2i + 1 的过期队首下标
		for q.Size() > 0 && q.Front() > i*2+1 {
			q.PopFront()
		}
		// 当 2i < n 时，加上队首最小后续代价完成状态转移
		if i <= (n-1)/2 {
			prices[i-1] += prices[q.Front()-1]
		}
		// 维护单调递增队列，弹出队尾代价 >= 当前值的下标
		for q.Size() > 0 && prices[q.Back()-1] >= prices[i-1] {
			q.PopBack()
		}
		q.PushBack(i)
	}
	return prices[0]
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