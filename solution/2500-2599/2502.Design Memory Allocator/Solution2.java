// clang-format off
// ============================================================================
// 2502. 设计内存分配器 - 方法二：有序集合 + 哈希表
// 【算法思路】
// 使用有序集合/红黑树（如 TreeMap / map / SortedList）仅维护所有已占用的区间 [start, end]，并在首尾各加入哨兵区间 [-1, -1] 和 [n, n] 以统一边界处理。
// 同时用哈希表 d 记录每个 mID 对应的所有已分配区间起点（或区间对）。
// allocate(size, mID) 时按顺序遍历相邻占用区间之间的空闲间隙 [s, e]，找到第一个长度 e - s + 1 >= size 的空隙，插入新占用区间 [s, s + size - 1] 并登记到 d[mID]；freeMemory(mID) 时直接从 d[mID] 取出所有区间并从有序集合中删除，累加释放长度。
// 【图示推演】
// 初始有序集合: {[-1,-1], [10,10]}
// allocate(3, 1): 间隙 [0, 9] 长度 10 >= 3 -> 插入 [0, 2], 集合 {[-1,-1], [0,2], [10,10]}
// freeMemory(1):  按 d[1] 删除 [0, 2]，释放长度 2-0+1 = 3。
// 【复杂度分析】
// 时间复杂度：allocate 最坏 O(k)（k 为当前已占用块数），freeMemory 均摊 O(log k) 每块，总时间复杂度优于直接按单元扫描。
// 空间复杂度：O(q)，有序集合与哈希表仅存储已分配的区间。
// ============================================================================
// clang-format on

class Allocator {
    private TreeMap<Integer, Integer> tm = new TreeMap<>();
    private Map<Integer, List<Integer>> d = new HashMap<>();

    public Allocator(int n) {
        // 在 TreeMap 首尾添加哨兵区间简化边界判断
        tm.put(-1, -1);
        tm.put(n, n);
    }

    public int allocate(int size, int mID) {
        int s = -1;
        for (var entry : tm.entrySet()) {
            int v = entry.getKey();
            if (s != -1) {
                int e = v - 1;
                // 首次适配：找到第一个长度 >= size 的空闲间隙 [s, e]
                if (e - s + 1 >= size) {
                    tm.put(s, s + size - 1);
                    d.computeIfAbsent(mID, k -> new ArrayList<>()).add(s);
                    return s;
                }
            }
            s = entry.getValue() + 1;
        }
        return -1;
    }

    public int freeMemory(int mID) {
        int ans = 0;
        for (int s : d.getOrDefault(mID, List.of())) {
            // 从 TreeMap 中移除该 mID 的所有占用区间并统计释放量
            int e = tm.remove(s);
            ans += e - s + 1;
        }
        d.remove(mID);
        return ans;
    }
}

/**
 * Your Allocator object will be instantiated and called as such:
 * Allocator obj = new Allocator(n);
 * int param_1 = obj.allocate(size,mID);
 * int param_2 = obj.freeMemory(mID);
 */
