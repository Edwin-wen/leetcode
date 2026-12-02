# ============================================================================
# 2590. 设计一个待办事项清单 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 1. 用自增变量维护全局唯一任务 ID，用哈希表按 userId 隔离每个用户的任务集合，并在集合内按截止日期 dueDate 升序维护任务。
# 2. addTask 将新任务插入对应用户的有序集合；getAllTasks 与 getTasksForTag 顺序遍历该用户的有序集合，过滤掉已完成（及不含目标标签）的任务。
# 3. completeTask 在对应用户的任务集合中查找目标 taskId 并将其标记为已完成。
#
# 【图示推演】
# addTask(1, 「Task1」, 50, []) -> id=1, user1: [(50, Task1, 未完成)]
# addTask(1, 「Task2」, 30, [「P1」]) -> id=2, user1: [(30, Task2), (50, Task1)]
# getAllTasks(1) -> 按 dueDate 升序返回 [「Task2」, 「Task1」]
# completeTask(1, 2) -> Task2 标记完成，再查返回 [「Task1」]
#
# 【复杂度分析】
# 时间复杂度：addTask 为 O(log n)，其余操作为 O(n)；空间复杂度：O(n)。
# ============================================================================

class TodoList:
    def __init__(self):
        self.i = 1
        # 按用户 ID 映射到有序列表，默认按首元素 dueDate 升序排列
        self.tasks = defaultdict(SortedList)

    def addTask(
        self, userId: int, taskDescription: str, dueDate: int, tags: list[str]
    ) -> int:
        taskId = self.i
        self.i += 1
        # 插入五元组 [截止日期, 描述, 标签集合, 任务ID, 完成标志]
        self.tasks[userId].add([dueDate, taskDescription, set(tags), taskId, False])
        return taskId

    def getAllTasks(self, userId: int) -> list[str]:
        # 按截止日期顺序返回未完成任务描述
        return [x[1] for x in self.tasks[userId] if not x[4]]

    def getTasksForTag(self, userId: int, tag: str) -> list[str]:
        return [x[1] for x in self.tasks[userId] if not x[4] and tag in x[2]]

    def completeTask(self, userId: int, taskId: int) -> None:
        for task in self.tasks[userId]:
            if task[3] == taskId:
                # 找到目标 taskId 后将完成标志置为 True
                task[4] = True
                break


# Your TodoList object will be instantiated and called as such:
# obj = TodoList()
# param_1 = obj.addTask(userId,taskDescription,dueDate,tags)
# param_2 = obj.getAllTasks(userId)
# param_3 = obj.getTasksForTag(userId,tag)
# obj.completeTask(userId,taskId)
