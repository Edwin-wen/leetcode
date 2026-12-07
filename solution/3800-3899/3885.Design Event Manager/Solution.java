// clang-format off
// ============================================================================
// 3885. 设计事件管理器 - 方法一：有序集合
// 【题目描述】
// 给你一组初始事件列表，其中每个事件有一个唯一的 eventId 和一个 priority（优先级）。
//
// 实现 EventManager 类：
//
// - EventManager(int[][] events) 使用给定事件初始化管理器，其中 events[i] = [eventId_i, priority_i]。
//
// - void updatePriority(int eventId, int newPriority) 更新具有 id 为 eventId 的 活跃 事件的优先级为 newPriority。
//
// - int pollHighest() 移除并返回具有 最高优先级 的 活跃事件 的 eventId。如果有多个活动事件具有相同的优先级，则返回 eventId 最小的事件。如果没有活跃事件，则返回 -1。
//
// 如果一个事件没有被 pollHighest() 移除，则称其为 活跃事件。
//
// 示例 1：
//
// 输入：
//
// ["EventManager", "pollHighest", "updatePriority", "pollHighest", "pollHighest"]
//
// [[[[5, 7], [2, 7], [9, 4]]], [], [9, 7], [], []]
//
// 输出：
//
// [null, 2, null, 5, 9]
//
// 解释
//
// EventManager eventManager = new EventManager([[5,7], [2,7], [9,4]]); // 使用三个事件初始化管理器
//
// eventManager.pollHighest(); // 两个事件 5 和 2 的优先级均为 7，因此返回 id 最小的事件 2
//
// eventManager.updatePriority(9, 7); // 将事件 9 的优先级更新为 7
//
// eventManager.pollHighest(); // 剩下的优先级最高的事件是 5 和 9，返回 5
//
// eventManager.pollHighest(); // 返回 9
//
// 示例 2：
//
// 输入：
//
// ["EventManager", "pollHighest", "pollHighest", "pollHighest"]
//
// [[[[4, 1], [7, 2]]], [], [], []]
//
// 输出：
//
// [null, 7, 4, -1]
//
// 解释
//
// EventManager eventManager = new EventManager([[4,1], [7,2]]); // 使用两个事件初始化管理器
//
// eventManager.pollHighest(); // 返回 7
//
// eventManager.pollHighest(); // 返回 4
//
// eventManager.pollHighest(); // 没有剩余事件，返回 -1
//
// 提示：
//
// - 1 <= events.length <= 10^5
//
// - events[i] = [eventId, priority]
//
// - 1 <= eventId <= 10^9
//
// - 1 <= priority <= 10^9
//
// - events 中的所有 eventId 值都是 唯一的 。
//
// - 1 <= newPriority <= 10^9
//
// - 对每次调用 updatePriority，eventId 都指向一个 活跃事件。
//
// - 对 updatePriority 和 pollHighest 的总调用次数最多为 10^5 次。
//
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
