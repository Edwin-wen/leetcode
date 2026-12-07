// clang-format off
// ============================================================================
// 2502. 设计内存分配器 - 方法二：有序集合 + 哈希表
// 【题目描述】
// 给你一个整数 n ，表示下标从 0 开始的内存数组的大小。所有内存单元开始都是空闲的。
//
// 请你设计一个具备以下功能的内存分配器：
//
// - 分配 一块大小为 size 的连续空闲内存单元并赋 id mID 。
//
// - 释放 给定 id mID 对应的所有内存单元。
//
// 注意：
//
// - 多个块可以被分配到同一个 mID 。
//
// - 你必须释放 mID 对应的所有内存单元，即便这些内存单元被分配在不同的块中。
//
// 实现 Allocator 类：
//
// - Allocator(int n) 使用一个大小为 n 的内存数组初始化 Allocator 对象。
//
// - int allocate(int size, int mID) 找出大小为 size 个连续空闲内存单元且位于 最左侧 的块，分配并赋 id mID 。返回块的第一个下标。如果不存在这样的块，返回 -1 。
//
// - int freeMemory(int mID) 释放 id mID 对应的所有内存单元。返回释放的内存单元数目。
//
// 示例：
//
// 输入
// ["Allocator", "allocate", "allocate", "allocate", "freeMemory", "allocate", "allocate", "allocate", "freeMemory", "allocate", "freeMemory"]
// [[10], [1, 1], [1, 2], [1, 3], [2], [3, 4], [1, 1], [1, 1], [1], [10, 2], [7]]
// 输出
// [null, 0, 1, 2, 1, 3, 1, 6, 3, -1, 0]
//
// 解释
// Allocator loc = new Allocator(10); // 初始化一个大小为 10 的内存数组，所有内存单元都是空闲的。
// loc.allocate(1, 1); // 最左侧的块的第一个下标是 0 。内存数组变为 [1, , , , , , , , , ]。返回 0 。
// loc.allocate(1, 2); // 最左侧的块的第一个下标是 1 。内存数组变为 [1,2, , , , , , , , ]。返回 1 。
// loc.allocate(1, 3); // 最左侧的块的第一个下标是 2 。内存数组变为 [1,2,3, , , , , , , ]。返回 2 。
// loc.freeMemory(2); // 释放 mID 为 2 的所有内存单元。内存数组变为 [1, ,3, , , , , , , ] 。返回 1 ，因为只有 1 个 mID 为 2 的内存单元。
// loc.allocate(3, 4); // 最左侧的块的第一个下标是 3 。内存数组变为 [1, ,3,4,4,4, , , , ]。返回 3 。
// loc.allocate(1, 1); // 最左侧的块的第一个下标是 1 。内存数组变为 [1,1,3,4,4,4, , , , ]。返回 1 。
// loc.allocate(1, 1); // 最左侧的块的第一个下标是 6 。内存数组变为 [1,1,3,4,4,4,1, , , ]。返回 6 。
// loc.freeMemory(1); // 释放 mID 为 1 的所有内存单元。内存数组变为 [ , ,3,4,4,4, , , , ] 。返回 3 ，因为有 3 个 mID 为 1 的内存单元。
// loc.allocate(10, 2); // 无法找出长度为 10 个连续空闲内存单元的空闲块，所有返回 -1 。
// loc.freeMemory(7); // 释放 mID 为 7 的所有内存单元。内存数组保持原状，因为不存在 mID 为 7 的内存单元。返回 0 。
//
// 提示：
//
// - 1 <= n, size, mID <= 1000
//
// - 最多调用 allocate 和 free 方法 1000 次
//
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
