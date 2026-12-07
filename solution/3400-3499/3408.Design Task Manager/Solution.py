# ============================================================================
# 3408. 设计任务管理器 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 使用哈希表 d 记录 taskId -> (userId, priority)，支持 O(1) 查询任务的所属用户和当前优先级。
# 使用有序集合 st 按优先级降序、同优先级按 taskId 降序维护所有活跃任务，使最高优先级任务始终位于集合首部。
# 增、改、删操作同步更新哈希表与有序集合，execTop 直接弹出集合首元素并从哈希表中移除。
#
# 【图示推演】
# 数据结构联动示例:
#   add(u=1, t=101, p=10) -> d[101]=(1,10), st={(-10,-101)}
#   add(u=2, t=102, p=20) -> d[102]=(2,20), st={(-20,-102), (-10,-101)}
#   edit(t=102, newP=8)   -> st 删 (-20,-102) 插 (-8,-102), d[102]=(2,8)
#   execTop()             -> 弹出首元 (-10,-101), 删 d[101], 返回 userId=1
#
# 【复杂度分析】
# 时间复杂度：初始化 O(n log n)，add / edit / rmv / execTop 均为 O(log n)。
# 空间复杂度：O(n)，其中 n 为任务总数。
# ============================================================================

class TaskManager:
    def __init__(self, tasks: list[list[int]]):
        self.d = {}
        self.st = SortedList()
        for task in tasks:
            self.add(*task)

    def add(self, userId: int, taskId: int, priority: int) -> None:
        self.d[taskId] = (userId, priority)
        # 以 (-priority, -taskId) 存入 SortedList 实现降序排列
        self.st.add((-priority, -taskId))

    def edit(self, taskId: int, newPriority: int) -> None:
        userId, priority = self.d[taskId]
        # 从有序集合移除旧记录，更新哈希表并插入新记录
        self.st.discard((-priority, -taskId))
        self.d[taskId] = (userId, newPriority)
        self.st.add((-newPriority, -taskId))

    def rmv(self, taskId: int) -> None:
        _, priority = self.d[taskId]
        self.d.pop(taskId)
        self.st.remove((-priority, -taskId))

    def execTop(self) -> int:
        if not self.st:
            return -1
        # 弹出有序集合首元素并同步删除哈希表记录，返回 userId
        taskId = -self.st.pop(0)[1]
        userId, _ = self.d[taskId]
        self.d.pop(taskId)
        return userId


# Your TaskManager object will be instantiated and called as such:
# obj = TaskManager(tasks)
# obj.add(userId,taskId,priority)
# obj.edit(taskId,newPriority)
# obj.rmv(taskId)
# param_4 = obj.execTop()
