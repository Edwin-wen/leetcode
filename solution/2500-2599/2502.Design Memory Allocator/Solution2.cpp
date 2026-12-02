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
public:
    Allocator(int n) {
        // 在有序表首尾放入哨兵区间 [-1,-1] 与 [n,n]
        tm[-1] = -1;
        tm[n] = n;
    }

    int allocate(int size, int mID) {
        int s = -1;
        for (auto& [v, c] : tm) {
            if (s != -1) {
                int e = v - 1;
                // 检查相邻已占用块之间的空闲间隙 [s, e] 是否足够容纳 size
                if (e - s + 1 >= size) {
                    tm[s] = s + size - 1;
                    d[mID].emplace_back(s);
                    return s;
                }
            }
            s = c + 1;
        }
        return -1;
    }

    int freeMemory(int mID) {
        int ans = 0;
        for (int& s : d[mID]) {
            int e = tm[s];
            // 按哈希表记录批量删除 mID 对应的所有已分配区间
            tm.erase(s);
            ans += e - s + 1;
        }
        d.erase(mID);
        return ans;
    }

private:
    map<int, int> tm;
    unordered_map<int, vector<int>> d;
};

/**
 * Your Allocator object will be instantiated and called as such:
 * Allocator* obj = new Allocator(n);
 * int param_1 = obj->allocate(size,mID);
 * int param_2 = obj->freeMemory(mID);
 */
