// ============================================================================
// 895. 最大频率栈 - 方法一：哈希表 + 优先队列（大根堆）
//
// 【题目描述】
// 设计一个类似堆栈的数据结构，将元素推入堆栈，并从堆栈中弹出出现频率最高的元素。
//
// 实现 FreqStack 类:
//
// - FreqStack() 构造一个空的堆栈。
//
// - void push(int val) 将一个整数 val 压入栈顶。
//
// - int pop() 删除并返回堆栈中出现频率最高的元素。
//
// - 如果出现频率最高的元素不只一个，则移除并返回最接近栈顶的元素。
//
// 示例 1：
//
// 输入：
// ["FreqStack","push","push","push","push","push","push","pop","pop","pop","pop"],
// [[],[5],[7],[5],[7],[4],[5],[],[],[],[]]
// 输出：[null,null,null,null,null,null,null,5,7,5,4]
// 解释：
// FreqStack = new FreqStack();
// freqStack.push (5);//堆栈为 [5]
// freqStack.push (7);//堆栈是 [5,7]
// freqStack.push (5);//堆栈是 [5,7,5]
// freqStack.push (7);//堆栈是 [5,7,5,7]
// freqStack.push (4);//堆栈是 [5,7,5,7,4]
// freqStack.push (5);//堆栈是 [5,7,5,7,4,5]
// freqStack.pop ();//返回 5 ，因为 5 出现频率最高。堆栈变成 [5,7,5,7,4]。
// freqStack.pop ();//返回 7 ，因为 5 和 7 出现频率最高，但7最接近顶部。堆栈变成 [5,7,5,4]。
// freqStack.pop ();//返回 5 ，因为 5 出现频率最高。堆栈变成 [5,7,4]。
// freqStack.pop ();//返回 4 ，因为 4, 5 和 7 出现频率最高，但 4 是最接近顶部的。堆栈变成 [5,7]。
//
// 提示：
//
// - 0 <= val <= 10^9
//
// - push 和 pop 的操作数不大于 2 * 10^4。
//
// - 输入保证在调用 pop 之前堆栈中至少有一个元素。
//
// 【算法思路】
// 使用哈希表 cnt 记录每个元素的当前出现次数，并维护一个单调递增的时间戳 ts 来表示元素压栈的新旧程度。
// 每次 push(val) 时，令 cnt[val] 与 ts 均加 1，将三元组 (cnt[val], ts, val) 压入大根堆 q 中（优先按频率降序，频率相同时按时间戳降序）。
// 每次 pop() 时直接弹出堆顶元素，并将该值的频率 cnt[val] 减 1；堆中残留的历史低频记录在后续弹出时自然位于当前最高频或最新记录之后，不会提前生效。
//
// 【图示推演】
// 依次执行 push(5), push(7), push(5), push(7), push(4), push(5)：
// 堆中入队记录 (freq, ts, val)：
// (1,1,5), (1,2,7), (2,3,5), (2,4,7), (1,5,4), (3,6,5)
// pop() 1 -> 堆顶 (3,6,5) 出栈, 返回 5, cnt[5] 变为 2
// pop() 2 -> 堆顶 (2,4,7) 出栈（因 ts=4 > ts=3）, 返回 7, cnt[7] 变为 1
// pop() 3 -> 堆顶 (2,3,5) 出栈, 返回 5, cnt[5] 变为 1
//
// 【复杂度分析】
// 时间复杂度：push 与 pop 均为 O(log n)；空间复杂度 O(n)，其中 n 为入栈操作总次数。
//
// 【语言实现说明】
// Go 版本通过实现 container/heap 接口构建自定义大根堆 hp，先比较 cnt 再比较时间戳 ts。
// ============================================================================

type FreqStack struct {
	cnt map[int]int
	q   hp
	ts  int
}

func Constructor() FreqStack {
	return FreqStack{map[int]int{}, hp{}, 0}
}

func (this *FreqStack) Push(val int) {
	// 更新 val 频率与全局时间戳，将新状态压入大根堆
	this.cnt[val]++
	this.ts++
	heap.Push(&this.q, tuple{this.cnt[val], this.ts, val})
}

func (this *FreqStack) Pop() int {
	// 弹出堆顶元素并减少对应数值的频率计数
	val := heap.Pop(&this.q).(tuple).val
	this.cnt[val]--
	return val
}

type tuple struct{ cnt, ts, val int }
type hp []tuple

func (h hp) Len() int { return len(h) }
// 按频率降序、同频率按时间戳降序定义堆比较规则
func (h hp) Less(i, j int) bool {
	return h[i].cnt > h[j].cnt || h[i].cnt == h[j].cnt && h[i].ts > h[j].ts
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(tuple)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }

/**
 * Your FreqStack object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Push(val);
 * param_2 := obj.Pop();
 */