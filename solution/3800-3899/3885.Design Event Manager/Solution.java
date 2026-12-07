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
    // TreeSet 按 (-priority, eventId) 升序维护活跃事件
    private TreeSet<int[]> sl;
    private Map<Integer, Integer> d;

    public EventManager(int[][] events) {
        sl = new TreeSet<>((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });
        d = new HashMap<>();
        for (int[] e : events) {
            int eventId = e[0], priority = e[1];
            sl.add(new int[] {-priority, eventId});
            d.put(eventId, priority);
        }
    }

    public void updatePriority(int eventId, int newPriority) {
        int old = d.get(eventId);
        // 从 TreeSet 中删除旧优先级记录并插入新记录
        sl.remove(new int[] {-old, eventId});
        sl.add(new int[] {-newPriority, eventId});
        d.put(eventId, newPriority);
    }

    public int pollHighest() {
        if (sl.isEmpty()) {
            return -1;
        }
        // 弹出集合首元素即优先级最高且编号最小的事件并同步移除
        int[] top = sl.pollFirst();
        int eventId = top[1];
        d.remove(eventId);
        return eventId;
    }
}

/**
 * Your EventManager object will be instantiated and called as such:
 * EventManager obj = new EventManager(events);
 * obj.updatePriority(eventId,newPriority);
 * int param_2 = obj.pollHighest();
 */
