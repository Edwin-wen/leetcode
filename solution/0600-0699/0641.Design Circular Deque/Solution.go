// ============================================================================
// 641. 设计循环双端队列 - 方法一：数组
//
// 【算法思路】
// 用定长数组 q 结合队首下标 front、当前元素数 size 与总容量 capacity 实现 O(1) 双端队列。
// 头插时若队列非空将 front 环形前移一位 (front - 1 + capacity) % capacity 再写入；尾插则写入 (front + size) % capacity；头删将 front 后移一位并减 size，尾删直接减 size；读取队尾时访问 (front + size - 1) % capacity。
//
// 【图示推演】
// 容量 k = 3, 初始 front = 0, size = 0:
//   insertLast(1)  -> idx=(0+0)%3=0, q[0]=1, size=1
//   insertLast(2)  -> idx=(0+1)%3=1, q[1]=2, size=2
//   insertFront(3) -> front=(0-1+3)%3=2, q[2]=3, size=3
//   getFront() -> q[2]=3; getRear() -> q[(2+3-1)%3]=q[1]=2
//
// 【复杂度分析】
// 时间复杂度：所有操作均为 O(1)；空间复杂度 O(k)，其中 k 为双端队列容量。
// ============================================================================

type MyCircularDeque struct {
	q        []int
	size     int
	front    int
	capacity int
}

func Constructor(k int) MyCircularDeque {
	q := make([]int, k)
	return MyCircularDeque{q, 0, 0, k}
}

func (this *MyCircularDeque) InsertFront(value int) bool {
	if this.IsFull() {
		return false
	}
	// 队非空时把队首指针环形左移一格，再写入头部元素
	if !this.IsEmpty() {
		this.front = (this.front - 1 + this.capacity) % this.capacity
	}
	this.q[this.front] = value
	this.size++
	return true
}

func (this *MyCircularDeque) InsertLast(value int) bool {
	if this.IsFull() {
		return false
	}
	// 计算尾部插入位置 (front + size) % capacity
	idx := (this.front + this.size) % this.capacity
	this.q[idx] = value
	this.size++
	return true
}

func (this *MyCircularDeque) DeleteFront() bool {
	if this.IsEmpty() {
		return false
	}
	// 头部删除时环形右移 front 指针并递减 size
	this.front = (this.front + 1) % this.capacity
	this.size -= 1
	return true
}

func (this *MyCircularDeque) DeleteLast() bool {
	if this.IsEmpty() {
		return false
	}
	// 尾部删除只需将元素计数减 1
	this.size -= 1
	return true
}

func (this *MyCircularDeque) GetFront() int {
	if this.IsEmpty() {
		return -1
	}
	return this.q[this.front]
}

func (this *MyCircularDeque) GetRear() int {
	if this.IsEmpty() {
		return -1
	}
	// 队非空时按环形偏移读取末尾元素
	return this.q[(this.front+this.size-1)%this.capacity]
}

func (this *MyCircularDeque) IsEmpty() bool {
	return this.size == 0
}

func (this *MyCircularDeque) IsFull() bool {
	return this.size == this.capacity
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * obj := Constructor(k);
 * param_1 := obj.InsertFront(value);
 * param_2 := obj.InsertLast(value);
 * param_3 := obj.DeleteFront();
 * param_4 := obj.DeleteLast();
 * param_5 := obj.GetFront();
 * param_6 := obj.GetRear();
 * param_7 := obj.IsEmpty();
 * param_8 := obj.IsFull();
 */