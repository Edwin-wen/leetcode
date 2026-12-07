// ============================================================================
// 895. 最大频率栈 - 方法二：双哈希表（按频率分层栈）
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
// 维护哈希表 cnt 记录每个元素当前频率，维护哈希表 d 将每个频率 f 映射到一个仅存放「当时压入时频率恰好为 f」的元素栈，并用 mx 记录当前最大频率。
// push(val) 时将 cnt[val] 加 1 记为 t，把 val 压入栈 d[t]，并用 t 更新最大频率 mx。
// pop() 时直接从最高频率栈 d[mx] 弹出栈顶元素 val（天然是最接近栈顶的最高频元素），将 cnt[val] 减 1；若 d[mx] 变空，则将 mx 减 1。
//
// 【图示推演】
// 依次 push: 5, 7, 5, 7, 4, 5 后各频率桶状态：
// d[1] = [5, 7, 4]
// d[2] = [5, 7]
// d[3] = [5]       <-- mx = 3
// pop() -> 从 d[3] 弹出 5，d[3] 空故 mx 降为 2
// pop() -> 从 d[2] 弹出栈顶 7，d[2] 仍剩 [5]，mx 保持 2
//
// 【复杂度分析】
// 时间复杂度：push 与 pop 均为均摊 O(1)；空间复杂度 O(n)，其中 n 为压栈次数。
// ============================================================================

type FreqStack struct {
	cnt map[int]int
	d   map[int][]int
	mx  int
}

func Constructor() FreqStack {
	return FreqStack{map[int]int{}, map[int][]int{}, 0}
}

func (this *FreqStack) Push(val int) {
	// 增加 val 频率后追加到对应频率的切片栈末尾，更新 mx
	this.cnt[val]++
	this.d[this.cnt[val]] = append(this.d[this.cnt[val]], val)
	this.mx = max(this.mx, this.cnt[val])
}

func (this *FreqStack) Pop() int {
	// 从 d[mx] 切片末尾弹出最新元素并更新其频率
	val := this.d[this.mx][len(this.d[this.mx])-1]
	this.d[this.mx] = this.d[this.mx][:len(this.d[this.mx])-1]
	this.cnt[val]--
	// 若当前最高频率桶已清空，则将最大频率 mx 减 1
	if len(this.d[this.mx]) == 0 {
		this.mx--
	}
	return val
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Push(val);
 * param_2 := obj.Pop();
 */