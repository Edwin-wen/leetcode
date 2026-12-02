// clang-format off
// ============================================================================
// 2349. 设计数字容器系统 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 维护两个映射：哈希表 d 记录「下标 -> 当前数字」，哈希表 g 记录「数字 -> 该数字所有下标组成的有序集合」。
// 执行 change(index, number) 时，若 index 原先已有数字 oldNumber，先从 g[oldNumber] 中删除 index，再更新 d[index] = number 并将 index 插入 g[number]；执行 find(number) 时直接取 g[number] 的最小元素即可。
//
// 【图示推演】
// 操作序列：change(2, 10) -> change(1, 10) -> find(10) -> change(1, 20) -> find(10)
// 1. change(2,10), change(1,10): d={2:10, 1:10}, g[10]={1, 2}
// 2. find(10): 取 g[10] 首元 -> 返回 1
// 3. change(1,20): 从 g[10] 删除 1，d[1]=20，加入 g[20]={1} -> g[10]={2}
// 4. find(10): 取 g[10] 首元 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：change 为 O(log n)，find 为 O(1)（或 O(log n) 取决于有序集合实现）。
// 空间复杂度：O(n)，其中 n 为插入过的下标数量。
// ============================================================================
// clang-format on

class NumberContainers {
public:
    NumberContainers() {
    }

    void change(int index, int number) {
        if (d.contains(index)) {
            int oldNumber = d[index];
            // 若该下标已有旧值，先从旧值对应的有序集合中移除
            g[oldNumber].erase(index);
            if (g[oldNumber].empty()) {
                g.erase(oldNumber);
            }
        }
        d[index] = number;
        // 更新下标映射并将下标插入新数字的有序集合
        g[number].insert(index);
    }

    int find(int number) {
        // 直接返回对应有序集合的首元素即最小下标
        return g.contains(number) ? *g[number].begin() : -1;
    }

private:
    unordered_map<int, int> d;
    unordered_map<int, set<int>> g;
};

/**
 * Your NumberContainers object will be instantiated and called as such:
 * NumberContainers* obj = new NumberContainers();
 * obj->change(index,number);
 * int param_2 = obj->find(number);
 */