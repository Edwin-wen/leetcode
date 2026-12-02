// ============================================================================
// 1381. 设计一个支持增量操作的栈 - 方法一：数组模拟
// 【算法思路】
// 使用定长数组 stk 模拟栈，指针 i 表示当前栈中元素个数（下一个入栈位置），并配合懒标记数组 add 实现 O(1) 的增量操作。
// add[idx] 表示栈底到下标 idx 的所有元素共需额外累加的增量；调用 increment(k, val) 时，只需在 add[min(i, k) - 1] 上累加 val。
// 调用 pop() 弹出栈顶元素 stk[--i] 时，真实值为 stk[i] + add[i]，同时将 add[i] 下传给 add[i - 1] 并清零 add[i]，保证懒标记随出栈逐层生效。
// 【图示推演】
// maxSize=3, 依次 push(1), push(2), push(3) -> stk=[1,2,3], add=[0,0,0], i=3
// inc(2, 100): add[1] += 100 -> add=[0,100,0]
// pop(): i=2, 返回 3+add[2]=3, add[1]+=0, add[2]=0
// pop(): i=1, 返回 2+add[1]=102, add[0]+=100, add[1]=0
// pop(): i=0, 返回 1+add[0]=101, add[0]=0
// 【复杂度分析】
// 时间复杂度：push、pop、increment 操作均为 O(1)。
// 空间复杂度：O(maxSize)，用于存储栈数组和增量懒标记数组。
// ============================================================================

type CustomStack struct {
	stk []int
	add []int
	i   int
}

func Constructor(maxSize int) CustomStack {
	return CustomStack{make([]int, maxSize), make([]int, maxSize), 0}
}

func (this *CustomStack) Push(x int) {
	if this.i < len(this.stk) {
		// 栈未满时写入栈顶并移动指针
		this.stk[this.i] = x
		this.i++
	}
}

func (this *CustomStack) Pop() int {
	if this.i <= 0 {
		return -1
	}
	this.i--
	// 计算弹出元素的真实值（原值加当前懒标记）
	ans := this.stk[this.i] + this.add[this.i]
	if this.i > 0 {
		// 将增量懒标记向下一层传递，随后清零当前位
		this.add[this.i-1] += this.add[this.i]
	}
	this.add[this.i] = 0
	return ans
}

func (this *CustomStack) Increment(k int, val int) {
	if this.i > 0 {
		// 在范围末端 min(k, i)-1 处记录增量
		this.add[min(k, this.i)-1] += val
	}
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * obj := Constructor(maxSize);
 * obj.Push(x);
 * param_2 := obj.Pop();
 * obj.Increment(k,val);
 */