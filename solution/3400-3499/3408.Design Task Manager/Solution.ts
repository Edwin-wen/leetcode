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
