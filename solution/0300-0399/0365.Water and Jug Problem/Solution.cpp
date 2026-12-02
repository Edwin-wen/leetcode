// clang-format off
// ============================================================================
// 365. 水壶问题 - 方法一：状态空间搜索（DFS）
//
// 【算法思路】
// 将两个水壶当前的水量 (i, j) 视为一个状态，从初始状态 (0, 0) 出发进行深度优先搜索，并用哈希集合 vis 记录已访问状态防止无限循环。
// 对于状态 (i, j)，若满足 i == z、j == z 或 i + j == z，则说明可以准确量出 target 升水，直接返回 true。
// 否则，从当前状态可转移到 6 种后继状态：
// 1）装满壶 1：(x, j)；2）装满壶 2：(i, y)；
// 3）清空壶 1：(0, j)；4）清空壶 2：(i, 0)；
// 5）壶 1 倒入壶 2：转移量 a = min(i, y - j)，得到 (i - a, j + a)；
// 6）壶 2 倒入壶 1：转移量 b = min(j, x - i)，得到 (i + b, j - b)。
//
// 【图示推演】
// 示例 x = 3, y = 5, target = 4：
//   (0,0) --装满y--> (0,5) --y倒x--> (3,2) --清空x--> (0,2)
//   --y倒x--> (2,0) --装满y--> (2,5) --y倒x--> (3,4)
//   此时 j = 4 == target，返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(xy)，实际每次状态至少有一壶为空或满，可达状态数为 O(x + y)；空间复杂度：O(x + y)，用于 visited 集合与搜索栈。
//
// 【语言实现说明】
// C++ 版本采用显式栈 stack 迭代实现 DFS（避免递归深度过大），并自定义 pair<int, int> 的哈希函数配合 unordered_set 去重。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canMeasureWater(int x, int y, int z) {
        using pii = pair<int, int>;
        stack<pii> stk;
        stk.emplace(0, 0);
        auto hash_function = [](const pii& o) { return hash<int>()(o.first) ^ hash<int>()(o.second); };
        // 使用自定义哈希函数的 unordered_set 记录已访问的两壶水量状态
        unordered_set<pii, decltype(hash_function)> vis(0, hash_function);
        while (stk.size()) {
            auto st = stk.top();
            stk.pop();
            // 已访问过的状态直接跳过，避免在状态图中成环
            if (vis.count(st)) {
                continue;
            }
            vis.emplace(st);
            auto [i, j] = st;
            // 任一水壶或两壶水量之和达到目标 z 即返回 true
            if (i == z || j == z || i + j == z) {
                return true;
            }
            stk.emplace(x, j);
            stk.emplace(i, y);
            stk.emplace(0, j);
            stk.emplace(i, 0);
            // 计算壶 1 向壶 2、壶 2 向壶 1 倾倒时的实际水量转移
            int a = min(i, y - j);
            int b = min(j, x - i);
            stk.emplace(i - a, j + a);
            stk.emplace(i + b, j - b);
        }
        return false;
    }
};