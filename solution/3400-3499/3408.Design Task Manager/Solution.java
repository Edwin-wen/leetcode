// clang-format off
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
// clang-format on

class TaskManager {
    private final Map<Integer, int[]> d = new HashMap<>();
    // TreeSet 自定义比较器：按优先级降序、任务 ID 降序排列
    private final TreeSet<int[]> st = new TreeSet<>((a, b) -> {
        if (a[0] == b[0]) {
            return b[1] - a[1];
        }
        return b[0] - a[0];
    });

    public TaskManager(List<List<Integer>> tasks) {
        for (var task : tasks) {
            add(task.get(0), task.get(1), task.get(2));
        }
    }

    public void add(int userId, int taskId, int priority) {
        d.put(taskId, new int[] {userId, priority});
        st.add(new int[] {priority, taskId});
    }

    public void edit(int taskId, int newPriority) {
        var e = d.get(taskId);
        int userId = e[0], priority = e[1];
        // 先从 TreeSet 移除旧二元组，再写入新优先级并更新哈希表
        st.remove(new int[] {priority, taskId});
        st.add(new int[] {newPriority, taskId});
        d.put(taskId, new int[] {userId, newPriority});
    }

    public void rmv(int taskId) {
        var e = d.remove(taskId);
        int priority = e[1];
        st.remove(new int[] {priority, taskId});
    }

    public int execTop() {
        if (st.isEmpty()) {
            return -1;
        }
        // 弹出 TreeSet 首元素并从哈希表移除，返回所属 userId
        var e = st.pollFirst();
        var t = d.remove(e[1]);
        return t[0];
    }
}

/**
 * Your TaskManager object will be instantiated and called as such:
 * TaskManager obj = new TaskManager(tasks);
 * obj.add(userId,taskId,priority);
 * obj.edit(taskId,newPriority);
 * obj.rmv(taskId);
 * int param_4 = obj.execTop();
 */
