// ============================================================================
// 707. 设计链表 - 方法二：静态数组模拟单链表
//
// 【算法思路】
// 在需要频繁插入节点且总插入次数可控的场景下，使用静态数组池模拟链表可以避免大量动态内存分配带来的额外开销。
// 预先开好两组平行数组：e[i] 存第 i 个节点的值，ne[i] 存第 i 个节点的后继节点数组下标；另设 head 指向首元节点下标（空链表时为 -1）、idx 记录下一个可分配的空闲下标、cnt 记录当前有效元素个数。
// 头插只需在 idx 处写入节点并令 ne[idx] = head, head = idx++；按任意有效下标插入或删除时，从 head 出发沿 ne 跳跃 index - 1 次找到前驱 i，再调整 ne 数组链接关系即可。
//
// 【图示推演】
// 初始：head = -1, idx = 0, cnt = 0
// 1) addAtHead(1): e[0]=1, ne[0]=-1, head=0, idx=1, cnt=1
// 2) addAtIndex(1, 3): 前驱 i=0 -> e[1]=3, ne[1]=ne[0]=-1, ne[0]=1, idx=2, cnt=2
// 3) addAtIndex(1, 2): 前驱 i=0 -> e[2]=2, ne[2]=ne[0]=1,  ne[0]=2, idx=3, cnt=3
//    链表逻辑顺序为 0(1) -> 2(2) -> 1(3) -> -1
//
// 【复杂度分析】
// - 时间复杂度：addAtHead 为 O(1)；get、addAtTail、addAtIndex、deleteAtIndex 均为 O(n)，其中 n 为当前链表长度。
// - 空间复杂度：O(M)，M 为预设的静态节点池容量（1010，满足本题最多操作次数）。
// ============================================================================

type MyLinkedList struct {
	e    []int
	ne   []int
	idx  int
	head int
	cnt  int
}

func Constructor() MyLinkedList {
	// 预分配值数组 e 与指针下标数组 ne，head 置 -1 表示空表
	e := make([]int, 1010)
	ne := make([]int, 1010)
	return MyLinkedList{e, ne, 0, -1, 0}
}

func (this *MyLinkedList) Get(index int) int {
	if index < 0 || index >= this.cnt {
		return -1
	}
	i := this.head
	for ; index > 0; index-- {
		i = this.ne[i]
	}
	return this.e[i]
}

func (this *MyLinkedList) AddAtHead(val int) {
	// 利用空闲槽位 idx 完成头插并更新链表头下标
	this.e[this.idx] = val
	this.ne[this.idx] = this.head
	this.head = this.idx
	this.idx++
	this.cnt++
}

func (this *MyLinkedList) AddAtTail(val int) {
	this.AddAtIndex(this.cnt, val)
}

func (this *MyLinkedList) AddAtIndex(index int, val int) {
	if index > this.cnt {
		return
	}
	if index <= 0 {
		this.AddAtHead(val)
		return
	}
	i := this.head
	// 沿 ne 数组前进 index-1 步找到前驱节点下标 i
	for ; index > 1; index-- {
		i = this.ne[i]
	}
	this.e[this.idx] = val
	this.ne[this.idx] = this.ne[i]
	this.ne[i] = this.idx
	this.idx++
	this.cnt++
}

func (this *MyLinkedList) DeleteAtIndex(index int) {
	if index < 0 || index >= this.cnt {
		return
	}
	this.cnt--
	if index == 0 {
		this.head = this.ne[this.head]
		return
	}
	i := this.head
	for ; index > 1; index-- {
		i = this.ne[i]
	}
	// 改写前驱的 ne[i] 指向后继的后继，跳过被删节点
	this.ne[i] = this.ne[this.ne[i]]
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * obj := Constructor();
 * param_1 := obj.Get(index);
 * obj.AddAtHead(val);
 * obj.AddAtTail(val);
 * obj.AddAtIndex(index,val);
 * obj.DeleteAtIndex(index);
 */