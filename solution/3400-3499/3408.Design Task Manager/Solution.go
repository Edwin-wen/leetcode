// ============================================================================
// 3408. 设计任务管理器 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 使用哈希表 d 记录 taskId -> (userId, priority)，支持 O(1) 查询任务的所属用户和当前优先级。
// 使用有序集合 st 按优先级降序、同优先级按 taskId 降序维护所有活跃任务，使最高优先级任务始终位于集合首部。
// 增、改、删操作同步更新哈希表与有序集合，execTop 直接弹出集合首元素并从哈希表中移除。
//
// 【图示推演】
// 数据结构联动示例:
//   add(u=1, t=101, p=10) -> d[101]=(1,10), st={(-10,-101)}
//   add(u=2, t=102, p=20) -> d[102]=(2,20), st={(-20,-102), (-10,-101)}
//   edit(t=102, newP=8)   -> st 删 (-20,-102) 插 (-8,-102), d[102]=(2,8)
//   execTop()             -> 弹出首元 (-10,-101), 删 d[101], 返回 userId=1
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n log n)，add / edit / rmv / execTop 均为 O(log n)。
// 空间复杂度：O(n)，其中 n 为任务总数。
// ============================================================================

type TaskManager struct {
	d  map[int][2]int
	st *redblacktree.Tree[int, int]
}

// 将 (priority, taskId) 编码为 64 位整数作为红黑树键
func encode(priority, taskId int) int {
	return (priority << 32) | taskId
}

func comparator(a, b int) int {
	if a > b {
		return -1
	} else if a < b {
		return 1
	}
	return 0
}

func Constructor(tasks [][]int) TaskManager {
	tm := TaskManager{
		d:  make(map[int][2]int),
		st: redblacktree.NewWith[int, int](comparator),
	}
	for _, task := range tasks {
		tm.Add(task[0], task[1], task[2])
	}
	return tm
}

func (this *TaskManager) Add(userId int, taskId int, priority int) {
	this.d[taskId] = [2]int{userId, priority}
	this.st.Put(encode(priority, taskId), taskId)
}

func (this *TaskManager) Edit(taskId int, newPriority int) {
	if e, ok := this.d[taskId]; ok {
		priority := e[1]
		// 从红黑树移除旧键并重新插入更新后的优先级键
		this.st.Remove(encode(priority, taskId))
		this.d[taskId] = [2]int{e[0], newPriority}
		this.st.Put(encode(newPriority, taskId), taskId)
	}
}

func (this *TaskManager) Rmv(taskId int) {
	if e, ok := this.d[taskId]; ok {
		priority := e[1]
		delete(this.d, taskId)
		this.st.Remove(encode(priority, taskId))
	}
}

func (this *TaskManager) ExecTop() int {
	if this.st.Empty() {
		return -1
	}
	// 迭代器首元素即为最高优先级任务，同步删除并返回 userId
	it := this.st.Iterator()
	it.Next()
	taskId := it.Value()
	if e, ok := this.d[taskId]; ok {
		delete(this.d, taskId)
		this.st.Remove(it.Key())
		return e[0]
	}
	return -1
}

/**
 * Your TaskManager object will be instantiated and called as such:
 * obj := Constructor(tasks);
 * obj.Add(userId,taskId,priority);
 * obj.Edit(taskId,newPriority);
 * obj.Rmv(taskId);
 * param_4 := obj.ExecTop();
 */
