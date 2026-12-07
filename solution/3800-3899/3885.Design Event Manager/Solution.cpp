// clang-format off
// ============================================================================
// 3885. 设计事件管理器 - 方法一：有序集合
// 【算法思路】
// 使用有序集合 sl 维护所有活跃事件的二元组 (-priority, eventId)，使「优先级最高且 eventId 最小」的事件始终位于集合首位；同时用哈希表 d 记录每个活跃事件的当前优先级。
// 更新优先级时先通过 d 查到旧优先级，从 sl 中删除旧键再插入新键并更新 d；弹出最高优先级事件时直接移除 sl 首元素并同步从 d 中删除。
// 【图示推演】
// 以初始 events = [[5,7], [2,7], [9,4]] 为例：
//   初始化：sl = [(-7,2), (-7,5), (-4,9)], d = {5:7, 2:7, 9:4}
//   pollHighest() -> 弹出 (-7,2)，返回 2，sl = [(-7,5), (-4,9)]
//   updatePriority(9, 7) -> 删 (-4,9) 插 (-7,9)，sl = [(-7,5), (-7,9)]
// 【复杂度分析】
// 时间复杂度：初始化 O(n log n)，单次 updatePriority 与 pollHighest 均为 O(log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class EventManager {
public:
    // 有序集合按 (-priority, eventId) 升序维护活跃事件
    set<pair<int, int>> sl;
    unordered_map<int, int> d;

    EventManager(vector<vector<int>>& events) {
        for (auto& e : events) {
            int eventId = e[0], priority = e[1];
            sl.insert({-priority, eventId});
            d[eventId] = priority;
        }
    }

    void updatePriority(int eventId, int newPriority) {
        int old = d[eventId];
        // 从有序集合中删除旧优先级记录并插入新记录
        sl.erase({-old, eventId});
        sl.insert({-newPriority, eventId});
        d[eventId] = newPriority;
    }

    int pollHighest() {
        if (sl.empty()) {
            return -1;
        }
        auto it = sl.begin();
        // 取出集合首元素即优先级最高且编号最小的事件并同步移除
        int eventId = it->second;
        sl.erase(it);
        d.erase(eventId);
        return eventId;
    }
};

/**
 * Your EventManager object will be instantiated and called as such:
 * EventManager* obj = new EventManager(events);
 * obj->updatePriority(eventId,newPriority);
 * int param_2 = obj->pollHighest();
 */
