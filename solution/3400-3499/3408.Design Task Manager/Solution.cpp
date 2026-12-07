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
private:
    unordered_map<int, pair<int, int>> d;
    set<pair<int, int>> st;

public:
    TaskManager(vector<vector<int>>& tasks) {
        for (const auto& task : tasks) {
            add(task[0], task[1], task[2]);
        }
    }

    void add(int userId, int taskId, int priority) {
        d[taskId] = {userId, priority};
        // 以 (-priority, -taskId) 插入 set，使高优先级大编号排在最前
        st.insert({-priority, -taskId});
    }

    void edit(int taskId, int newPriority) {
        auto [userId, priority] = d[taskId];
        // 先从有序集合中删除旧优先级记录，再插入新记录并更新哈希表
        st.erase({-priority, -taskId});
        st.insert({-newPriority, -taskId});
        d[taskId] = {userId, newPriority};
    }

    void rmv(int taskId) {
        auto [userId, priority] = d[taskId];
        st.erase({-priority, -taskId});
        d.erase(taskId);
    }

    int execTop() {
        if (st.empty()) {
            return -1;
        }
        // 取出并移除有序集合首元素，同步从哈希表删除后返回 userId
        auto e = *st.begin();
        st.erase(st.begin());
        int taskId = -e.second;
        int userId = d[taskId].first;
        d.erase(taskId);
        return userId;
    }
};

/**
 * Your TaskManager object will be instantiated and called as such:
 * TaskManager* obj = new TaskManager(tasks);
 * obj->add(userId,taskId,priority);
 * obj->edit(taskId,newPriority);
 * obj->rmv(taskId);
 * int param_4 = obj->execTop();
 */
