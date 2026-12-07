// ============================================================================
// 2944. 购买水果需要的最少金币数 - 方法三：动态规划 + 单调队列优化
//
// 【题目描述】
// 给你一个 下标从 0 开始的 整数数组 prices ，其中 prices[i] 表示你购买第 i + 1 个水果需要花费的金币数目。
//
// 水果超市有如下促销活动：
//
// - 如果你花费 prices[i] 购买了下标为 i + 1 的水果，那么你可以免费获得下标范围在 [i + 1, i + i] 的水果。
//
// 注意 ，即使你 可以 免费获得水果 j ，你仍然可以花费 prices[j - 1] 个金币去购买它以获得它的奖励。
//
// 请你返回获得所有水果所需要的 最少 金币数。
//
// 示例 1：
//
// 输入：prices = [3,1,2]
//
// 输出：4
//
// 解释：
//
// - 用 prices[0] = 3 个金币购买第 1 个水果，你可以免费获得第 2 个水果。
//
// - 用 prices[1] = 1 个金币购买第 2 个水果，你可以免费获得第 3 个水果。
//
// - 免费获得第 3 个水果。
//
// 请注意，即使您可以免费获得第 2 个水果作为购买第 1 个水果的奖励，但您购买它是为了获得其奖励，这是更优化的。
//
// 示例 2：
//
// 输入：prices = [1,10,1,1]
//
// 输出：2
//
// 解释：
//
// - 用 prices[0] = 1 个金币购买第 1 个水果，你可以免费获得第 2 个水果。
//
// - 免费获得第 2 个水果。
//
// - 用 prices[2] = 1 个金币购买第 3 个水果，你可以免费获得第 4 个水果。
//
// - 免费获得第 4 个水果。
//
// 示例 3：
//
// 输入：prices = [26,18,6,12,49,7,45,45]
//
// 输出：39
//
// 解释：
//
// - 用 prices[0] = 26 个金币购买第 1 个水果，你可以免费获得第 2 个水果。
//
// - 免费获得第 2 个水果。
//
// - 用 prices[2] = 6 个金币购买第 3 个水果，你可以免费获得第 4，5，6（接下来的三个）水果。
//
// - 免费获得第 4 个水果。
//
// - 免费获得第 5 个水果。
//
// - 用 prices[5] = 7 个金币购买第 6 个水果，你可以免费获得第 7 和 第 8 个水果。
//
// - 免费获得第 7 个水果。
//
// - 免费获得第 8 个水果。
//
// 请注意，即使您可以免费获得第 6 个水果作为购买第 3 个水果的奖励，但您购买它是为了获得其奖励，这是更优化的。
//
// 提示：
//
// - 1 <= prices.length <= 1000
//
// - 1 <= prices[i] <= 10^5
//
// 【算法思路】
// 方法二在倒序枚举 i 时，每次需要查询区间 [i + 1, 2 * i + 1] 内的最小 DP 值，随着 i 减小，窗口左右边界均单调左移，可用单调递增双端队列 q 优化为 O(1) 均摊查询。
// 倒序遍历 i 从 n 到 1：先弹出队首超出右边界 2 * i + 1 的过期下标；若 i <= (n - 1) / 2 则直接用队首最优值更新 prices[i - 1]；最后维护队列单调递增并将 i 入队。
//
// 【图示推演】
// 以 prices = [1, 10, 1, 1] (n = 4) 为例，倒序维护单调递增队列 q（存 1-based 下标）：
//   i=4: q=[4] (val=1)
//   i=3: prices[2]=1 <= prices[3]=1，弹出 4 -> q=[3] (val=1)
//   i=2: q=[3, 2] (val=1, 10)
//   i=1 (<=1): 队首 3 <= 3 有效，prices[0] += prices[2] = 2 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队、出队各一次。
// 空间复杂度：O(n)，单调队列最多保存 n 个下标。
// ============================================================================

func minimumCoins(prices []int) int {
	n := len(prices)
	q := Deque{}
	for i := n; i > 0; i-- {
		// 弹出队首超出右边界 2*i+1 的过期下标
		for q.Size() > 0 && q.Front() > i*2+1 {
			q.PopFront()
		}
		if i <= (n-1)/2 {
			// 队首即为区间 [i+1, 2i+1] 内的最小 DP 值，累加到 prices[i-1]
			prices[i-1] += prices[q.Front()-1]
		}
		// 维护队列对应的 DP 值单调递增，弹出队尾更劣状态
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