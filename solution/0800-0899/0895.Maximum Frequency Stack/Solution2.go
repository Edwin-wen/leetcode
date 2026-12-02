// ============================================================================
// 895. 最大频率栈 - 方法二：双哈希表（按频率分层栈）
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