// clang-format off
// ============================================================================
// 2548. 填满背包的最大价格 - 方法一：贪心 + 排序
//
// 【算法思路】
// 本题是经典的分数背包问题：每个物品可以按任意比例切分，且价格与重量成正比。
// 为了在固定容量 capacity 下获得最大总价格，应优先选择单位重量价格 p/w 最高的物品。
// 将物品按 p/w 降序（等价于交叉相乘 w1*p2 < p1*w2，避免浮点误差）排序后依次装包，
// 每次取 min(w, capacity) 的重量并累加对应价格；遍历结束后若仍有剩余容量则返回 -1。
//
// 【图示推演】
// 以 items = [[50, 1], [10, 8]], capacity = 5 为例：
//   单位价格：[50, 1] -> 50/1 = 50.0；[10, 8] -> 10/8 = 1.25
//   排序后先取 [50, 1]：v = min(1, 5) = 1, ans = 50.0, capacity = 4
//   再取 [10, 8]：     v = min(8, 4) = 4, ans = 50.0 + 4/8*10 = 55.0, capacity = 0
//   背包已满（capacity == 0），返回 55.0。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为物品数量，排序耗时 O(n log n)，遍历耗时 O(n)。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    double maxPrice(vector<vector<int>>& items, int capacity) {
        // 交叉相乘比较 w_a * p_b < p_a * w_b，按单位价格降序排序
        sort(items.begin(), items.end(), [&](const auto& a, const auto& b) { return a[1] * b[0] < a[0] * b[1]; });
        double ans = 0;
        for (auto& e : items) {
            int p = e[0], w = e[1];
            // 贪心取当前物品重量与剩余容量的较小值
            int v = min(w, capacity);
            ans += v * 1.0 / w * p;
            capacity -= v;
        }
        // 若所有物品装完仍有剩余容量，说明无法填满返回 -1
        return capacity > 0 ? -1 : ans;
    }
};