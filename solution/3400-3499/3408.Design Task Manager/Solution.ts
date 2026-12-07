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
//
// 【语言实现说明】
// TypeScript 版本采用哈希表 + 最大堆（优先队列）配合懒删除：edit 与 rmv 仅更新哈希表或压入新条目，execTop 弹出堆顶时校验是否与哈希表中当前优先级一致，跳过过期条目。
// ============================================================================

class TaskManager {
    private d: Map<number, [number, number]>;
    private pq: PriorityQueue<[number, number]>;

    constructor(tasks: number[][]) {
        this.d = new Map();
        // 优先队列按优先级降序、同优先级按 taskId 降序排列
        this.pq = new PriorityQueue<[number, number]>((a, b) => {
            if (a[0] === b[0]) {
                return b[1] - a[1];
            }
            return b[0] - a[0];
        });
        for (const task of tasks) {
            this.add(task[0], task[1], task[2]);
        }
    }

    add(userId: number, taskId: number, priority: number): void {
        this.d.set(taskId, [userId, priority]);
        this.pq.enqueue([priority, taskId]);
    }

    edit(taskId: number, newPriority: number): void {
        const e = this.d.get(taskId);
        if (!e) return;
        const userId = e[0];
        this.d.set(taskId, [userId, newPriority]);
        // 懒删除策略：更新哈希表后直接将新优先级入队，旧条目留待出队时丢弃
        this.pq.enqueue([newPriority, taskId]);
    }

    rmv(taskId: number): void {
        this.d.delete(taskId);
    }

    execTop(): number {
        while (!this.pq.isEmpty()) {
            const [priority, taskId] = this.pq.dequeue();
            const e = this.d.get(taskId);
            // 校验堆顶条目是否与哈希表中最新优先级一致，一致则执行并删除
            if (e && e[1] === priority) {
                this.d.delete(taskId);
                return e[0];
            }
        }
        return -1;
    }
}

/**
 * Your TaskManager object will be instantiated and called as such:
 * var obj = new TaskManager(tasks)
 * obj.add(userId,taskId,priority)
 * obj.edit(taskId,newPriority)
 * obj.rmv(taskId)
 * var param_4 = obj.execTop()
 */
