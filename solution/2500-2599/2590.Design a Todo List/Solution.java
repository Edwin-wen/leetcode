// clang-format off
// ============================================================================
// 2590. 设计一个待办事项清单 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 1. 用自增变量维护全局唯一任务 ID，用哈希表按 userId 隔离每个用户的任务集合，并在集合内按截止日期 dueDate 升序维护任务。
// 2. addTask 将新任务插入对应用户的有序集合；getAllTasks 与 getTasksForTag 顺序遍历该用户的有序集合，过滤掉已完成（及不含目标标签）的任务。
// 3. completeTask 在对应用户的任务集合中查找目标 taskId 并将其标记为已完成。
//
// 【图示推演】
// addTask(1, 「Task1」, 50, []) -> id=1, user1: [(50, Task1, 未完成)]
// addTask(1, 「Task2」, 30, [「P1」]) -> id=2, user1: [(30, Task2), (50, Task1)]
// getAllTasks(1) -> 按 dueDate 升序返回 [「Task2」, 「Task1」]
// completeTask(1, 2) -> Task2 标记完成，再查返回 [「Task1」]
//
// 【复杂度分析】
// 时间复杂度：addTask 为 O(log n)，其余操作为 O(n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Task {
    int taskId;
    String taskName;
    int dueDate;
    Set<String> tags;
    boolean finish;

    public Task(int taskId, String taskName, int dueDate, Set<String> tags) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.tags = tags;
    }
}

class TodoList {
    private int i = 1;
    // 按用户 ID 映射到按截止日期升序排列的有序集合
    private Map<Integer, TreeSet<Task>> tasks = new HashMap<>();

    public TodoList() {
    }

    public int addTask(int userId, String taskDescription, int dueDate, List<String> tags) {
        Task task = new Task(i++, taskDescription, dueDate, new HashSet<>(tags));
        // 为新用户初始化按 dueDate 排序的 TreeSet 并插入任务
        tasks.computeIfAbsent(userId, k -> new TreeSet<>(Comparator.comparingInt(a -> a.dueDate)))
            .add(task);
        return task.taskId;
    }

    public List<String> getAllTasks(int userId) {
        List<String> ans = new ArrayList<>();
        if (tasks.containsKey(userId)) {
            for (Task task : tasks.get(userId)) {
                // 仅收集未完成任务的描述
                if (!task.finish) {
                    ans.add(task.taskName);
                }
            }
        }
        return ans;
    }

    public List<String> getTasksForTag(int userId, String tag) {
        List<String> ans = new ArrayList<>();
        if (tasks.containsKey(userId)) {
            for (Task task : tasks.get(userId)) {
                // 筛选同时包含目标标签且未完成的任务
                if (task.tags.contains(tag) && !task.finish) {
                    ans.add(task.taskName);
                }
            }
        }
        return ans;
    }

    public void completeTask(int userId, int taskId) {
        if (tasks.containsKey(userId)) {
            for (Task task : tasks.get(userId)) {
                if (task.taskId == taskId) {
                    // 找到对应 taskId 后标记为已完成
                    task.finish = true;
                    break;
                }
            }
        }
    }
}

/**
 * Your TodoList object will be instantiated and called as such:
 * TodoList obj = new TodoList();
 * int param_1 = obj.addTask(userId,taskDescription,dueDate,tags);
 * List<String> param_2 = obj.getAllTasks(userId);
 * List<String> param_3 = obj.getTasksForTag(userId,tag);
 * obj.completeTask(userId,taskId);
 */