// ============================================================================
// 3408. 设计任务管理器 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 一个任务管理器系统可以让用户管理他们的任务，每个任务有一个优先级。这个系统需要高效地处理添加、修改、执行和删除任务的操作。
//
// 请你设计一个 TaskManager 类：
//
// -
//
// TaskManager(vector<vector<int>>& tasks) 初始化任务管理器，初始化的数组格式为 [userId, taskId, priority] ，表示给 userId 添加一个优先级为 priority 的任务 taskId 。
//
// -
//
// void add(int userId, int taskId, int priority) 表示给用户 userId 添加一个优先级为 priority 的任务 taskId ，输入 保证 taskId 不在系统中。
//
// -
//
// void edit(int taskId, int newPriority) 更新已经存在的任务 taskId 的优先级为 newPriority 。输入 保证 taskId 存在于系统中。
//
// -
//
// void rmv(int taskId) 从系统中删除任务 taskId 。输入 保证 taskId 存在于系统中。
//
// -
//
// int execTop() 执行所有用户的任务中优先级 最高 的任务，如果有多个任务优先级相同且都为 最高 ，执行 taskId 最大的一个任务。执行完任务后，taskId 从系统中 删除 。同时请你返回这个任务所属的用户 userId 。如果不存在任何任务，返回 -1 。
//
// 注意 ，一个用户可能被安排多个任务。
//
// 示例 1：
//
// 输入：
//
// ["TaskManager", "add", "edit", "execTop", "rmv", "add", "execTop"]
//
// [[[[1, 101, 10], [2, 102, 20], [3, 103, 15]]], [4, 104, 5], [102, 8], [], [101], [5, 105, 15], []]
//
// 输出：
//
// [null, null, null, 3, null, null, 5]
//
// 解释：
//
// TaskManager taskManager = new TaskManager([[1, 101, 10], [2, 102, 20], [3, 103, 15]]); // 分别给用户 1 ，2 和 3 初始化一个任务。
//
// taskManager.add(4, 104, 5); // 给用户 4 添加优先级为 5 的任务 104 。
//
// taskManager.edit(102, 8); // 更新任务 102 的优先级为 8 。
//
// taskManager.execTop(); // 返回 3 。执行用户 3 的任务 103 。
//
// taskManager.rmv(101); // 将系统中的任务 101 删除。
//
// taskManager.add(5, 105, 15); // 给用户 5 添加优先级为 15 的任务 105 。
//
// taskManager.execTop(); // 返回 5 。执行用户 5 的任务 105 。
//
// 提示：
//
// - 1 <= tasks.length <= 10^5
//
// - 0 <= userId <= 10^5
//
// - 0 <= taskId <= 10^5
//
// - 0 <= priority <= 10^9
//
// - 0 <= newPriority <= 10^9
//
// - add ，edit ，rmv 和 execTop 的总操作次数 加起来 不超过 2 * 10^5 次。
//
// - 输入保证 taskId 是合法的。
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
