// clang-format off
// ============================================================================
// 2590. 设计一个待办事项清单 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 设计一个待办事项清单，用户可以添加 任务 ，标记任务为 完成状态 ，或获取待办任务列表。用户还可以为任务添加 标签 ，并可以按照特定标签筛选任务。
//
// 实现 TodoList 类：
//
// - TodoList() 初始化对象。
//
// - int addTask(int userId, String taskDescription, int dueDate, List<String> tags) 为用户 ID 为 userId 的用户添加一个任务，该任务的到期日期为 dueDate ，附带了一个标签列表 tags 。返回值为任务的 ID 。该 ID 从 1 开始，依次 递增。即，第一个任务的ID应为 1 ，第二个任务的 ID 应为 2 ，以此类推。
//
// - List<String> getAllTasks(int userId) 返回未标记为完成状态的 ID 为 userId 的用户的所有任务列表，按照到期日期排序。如果用户没有未完成的任务，则应返回一个空列表。
//
// - List<String> getTasksForTag(int userId, String tag) 返回 ID 为 userId 的用户未标记为完成状态且具有 tag 标签之一的所有任务列表，按照到期日期排序。如果不存在此类任务，则返回一个空列表。
//
// - void completeTask(int userId, int taskId) 仅在任务存在且 ID 为 userId 的用户拥有此任务且它是未完成状态时，将 ID 为 taskId 的任务标记为已完成状态。
//
// 示例 1 ：
//
// 输入
// ["TodoList", "addTask", "addTask", "getAllTasks", "getAllTasks", "addTask", "getTasksForTag", "completeTask", "completeTask", "getTasksForTag", "getAllTasks"]
// [[], [1, "Task1", 50, []], [1, "Task2", 100, ["P1"]], [1], [5], [1, "Task3", 30, ["P1"]], [1, "P1"], [5, 1], [1, 2], [1, "P1"], [1]]
// 输出
// [null, 1, 2, ["Task1", "Task2"], [], 3, ["Task3", "Task2"], null, null, ["Task3"], ["Task3", "Task1"]]
//
// 解释
// TodoList todoList = new TodoList();
// todoList.addTask(1, "Task1", 50, []); // 返回1。为ID为1的用户添加一个新任务。
// todoList.addTask(1, "Task2", 100, ["P1"]); // 返回2。为ID为1的用户添加另一个任务，并给它添加标签“P1”。
// todoList.getAllTasks(1); // 返回["Task1", "Task2"]。用户1目前有两个未完成的任务。
// todoList.getAllTasks(5); // 返回[]。用户5目前没有任务。
// todoList.addTask(1, "Task3", 30, ["P1"]); // 返回3。为ID为1的用户添加另一个任务，并给它添加标签“P1”。
// todoList.getTasksForTag(1, "P1"); // 返回["Task3", "Task2"]。返回ID为1的用户未完成的带有“P1”标签的任务。
// todoList.completeTask(5, 1); // 不做任何操作，因为任务1不属于用户5。
// todoList.completeTask(1, 2); // 将任务2标记为已完成。
// todoList.getTasksForTag(1, "P1"); // 返回["Task3"]。返回ID为1的用户未完成的带有“P1”标签的任务。
//  // 注意，现在不包括 “Task2” ，因为它已经被标记为已完成。
// todoList.getAllTasks(1); // 返回["Task3", "Task1"]。用户1现在有两个未完成的任务。
//
// 提示：
//
// - 1 <= userId, taskId, dueDate <= 100
//
// - 0 <= tags.length <= 100
//
// - 1 <= taskDescription.length <= 50
//
// - 1 <= tags[i].length, tag.length <= 20
//
// - 所有的 dueDate 值都是唯一的。
//
// - 所有字符串都由小写和大写英文字母和数字组成。
//
// - 每个方法最多被调用 100 次。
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