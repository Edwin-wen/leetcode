// ============================================================================
// 1670. 设计前中后队列 - 方法一：两个双端队列
//
// 【题目描述】
// 请你设计一个队列，支持在前，中，后三个位置的 push 和 pop 操作。
//
// 请你完成 FrontMiddleBack 类：
//
// - FrontMiddleBack() 初始化队列。
//
// - void pushFront(int val) 将 val 添加到队列的 最前面 。
//
// - void pushMiddle(int val) 将 val 添加到队列的 正中间 。
//
// - void pushBack(int val) 将 val 添加到队里的 最后面 。
//
// - int popFront() 将 最前面 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
//
// - int popMiddle() 将 正中间 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
//
// - int popBack() 将 最后面 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
//
// 请注意当有 两个 中间位置的时候，选择靠前面的位置进行操作。比方说：
//
// - 将 6 添加到 [1, 2, 3, 4, 5] 的中间位置，结果数组为 [1, 2, 6, 3, 4, 5] 。
//
// - 从 [1, 2, 3, 4, 5, 6] 的中间位置弹出元素，返回 3 ，数组变为 [1, 2, 4, 5, 6] 。
//
// 示例 1：
//
// 输入：
// ["FrontMiddleBackQueue", "pushFront", "pushBack", "pushMiddle", "pushMiddle", "popFront", "popMiddle", "popMiddle", "popBack", "popFront"]
// [[], [1], [2], [3], [4], [], [], [], [], []]
// 输出：
// [null, null, null, null, null, 1, 3, 4, 2, -1]
//
// 解释：
// FrontMiddleBackQueue q = new FrontMiddleBackQueue();
// q.pushFront(1); // [1]
// q.pushBack(2); // [1, 2]
// q.pushMiddle(3); // [1, 3, 2]
// q.pushMiddle(4); // [1, 4, 3, 2]
// q.popFront(); // 返回 1 -> [4, 3, 2]
// q.popMiddle(); // 返回 3 -> [4, 2]
// q.popMiddle(); // 返回 4 -> [2]
// q.popBack(); // 返回 2 -> []
// q.popFront(); // 返回 -1 -> [] （队列为空）
//
// 提示：
//
// - 1
//
// - 最多调用 1000 次 pushFront， pushMiddle， pushBack， popFront， popMiddle 和 popBack 。
//
// 【算法思路】
// 将队列拆分为前半部分 q1 和后半部分两个双端队列 q2，并通过 rebalance 始终维持不变式：
// len(q1) <= len(q2) <= len(q1) + 1（即 q2 比 q1 最多多 1 个元素）。
// pushFront/pushMiddle 分别插到 q1 首/尾，pushBack 插到 q2 尾，每次操作后调用 rebalance。
// popMiddle 时：若两队列等长则弹出 q1 尾（靠前中点），否则弹出 q2 头；popFront/popBack 分别从 q1 首（空则 q2 首）与 q2 尾弹出。
//
// 【图示推演】
//   pushFront(1): q1=[1], q2=[] -> rebalance -> q1=[], q2=[1]
//   pushBack(2):  q1=[], q2=[1,2] -> rebalance -> q1=[1], q2=[2]
//   pushMiddle(3): q1=[1,3], q2=[2] -> rebalance -> q1=[1], q2=[3,2]
//   popMiddle():  len(q1)<len(q2) -> 弹出 q2 头 3 -> q1=[1], q2=[2]
//
// 【复杂度分析】
// 时间复杂度：所有 push / pop 操作均为 O(1)。
// 空间复杂度：O(n)，其中 n 为队列中元素总数。
//
// 【语言实现说明】
// Go 标准库无内置双端队列，本实现手写了基于双切片的 Deque 模板。
// ============================================================================

type FrontMiddleBackQueue struct {
	q1, q2 Deque
}

func Constructor() FrontMiddleBackQueue {
	return FrontMiddleBackQueue{}
}

func (this *FrontMiddleBackQueue) PushFront(val int) {
	this.q1.PushFront(val)
	this.rebalance()
}

func (this *FrontMiddleBackQueue) PushMiddle(val int) {
	this.q1.PushBack(val)
	this.rebalance()
}

func (this *FrontMiddleBackQueue) PushBack(val int) {
	this.q2.PushBack(val)
	this.rebalance()
}

func (this *FrontMiddleBackQueue) PopFront() int {
	if this.q1.Empty() && this.q2.Empty() {
		return -1
	}
	var val int
	if !this.q1.Empty() {
		val = this.q1.PopFront()
	} else {
		val = this.q2.PopFront()
	}
	this.rebalance()
	return val
}

func (this *FrontMiddleBackQueue) PopMiddle() int {
	if this.q1.Empty() && this.q2.Empty() {
		return -1
	}
	var val int
	// 两队列等长时弹出 q1 队尾，否则弹出 q2 队首
	if this.q1.Size() == this.q2.Size() {
		val = this.q1.PopBack()
	} else {
		val = this.q2.PopFront()
	}
	this.rebalance()
	return val
}

func (this *FrontMiddleBackQueue) PopBack() int {
	if this.q2.Empty() {
		return -1
	}
	val := this.q2.PopBack()
	this.rebalance()
	return val
}

func (this *FrontMiddleBackQueue) rebalance() {
	// 维护不变式 len(q1) <= len(q2) <= len(q1) + 1
	if this.q1.Size() > this.q2.Size() {
		this.q2.PushFront(this.q1.PopBack())
	}
	if this.q2.Size() > this.q1.Size()+1 {
		this.q1.PushBack(this.q2.PopFront())
	}
}

// template
// 双切片实现均摊 O(1) 的双端队列 Deque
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

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * obj := Constructor();
 * obj.PushFront(val);
 * obj.PushMiddle(val);
 * obj.PushBack(val);
 * param_4 := obj.PopFront();
 * param_5 := obj.PopMiddle();
 * param_6 := obj.PopBack();
 */