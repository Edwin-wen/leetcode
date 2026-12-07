// clang-format off
// ============================================================================
// 1494. 并行课程 II - 方法一：状态压缩 + BFS + 子集枚举
// 【题目描述】
// 给你一个整数 n 表示某所大学里课程的数目，编号为 1 到 n ，数组 relations 中， relations[i] = [x_i, y_i] 表示一个先修课的关系，也就是课程 x_i 必须在课程 y_i_ 之前上。同时你还有一个整数 k 。
//
// 在一个学期中，你 最多 可以同时上 k 门课，前提是这些课的先修课在之前的学期里已经上过了。
//
// 请你返回上完所有课最少需要多少个学期。题目保证一定存在一种上完所有课的方式。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
// 输出：3
// 解释：上图展示了题目输入的图。在第一个学期中，我们可以上课程 2 和课程 3 。然后第二个学期上课程 1 ，第三个学期上课程 4 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 5, relations = [[2,1],[3,1],[4,1],[1,5]], k = 2
// 输出：4
// 解释：上图展示了题目输入的图。一个最优方案是：第一学期上课程 2 和 3，第二学期上课程 4 ，第三学期上课程 1 ，第四学期上课程 5 。
//
// 示例 3：
//
// 输入：n = 11, relations = [], k = 2
// 输出：6
//
// 提示：
//
// - 1 <= n <= 15
//
// - 1 <= k <= n
//
// - 0 <= relations.length <= n * (n-1) / 2
//
// - relations[i].length == 2
//
// - 1 <= x_i, y_i <= n
//
// - x_i != y_i
//
// - 所有先修关系都是不同的，也就是说 relations[i] != relations[j] 。
//
// - 题目输入的图是个有向无环图。
//
// 【算法思路】
// 课程数 n <= 15，用二进制掩码 cur 表示已修课程集合（第 1..n 位），d[i] 表示课程 i 的先修课程掩码。每学期相当于图上一步，BFS 最短路径即为最少学期数。
// 在状态 cur 下，找出所有先修已满足且尚未修的课程集合 nxt：若 popcount(nxt) <= k 则本学期全部修完；否则用 (s - 1) & nxt 枚举恰好包含 k 门课的子集入队。
// 【图示推演】
// n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
// t=0: cur=0, 可修 nxt={2,3} (数量<=2) -> 全部修完入队 cur={2,3}, t=1
// t=1: cur={2,3}, 可修 nxt={1} -> 入队 cur={1,2,3}, t=2
// t=2: cur={1,2,3}, 可修 nxt={4} -> 入队 cur={1,2,3,4}, t=3 -> 到达终点返回 3
// 【复杂度分析】
// 时间复杂度：O(3^n)，空间复杂度：O(2^n)，其中 n 为课程总数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minNumberOfSemesters(int n, vector<vector<int>>& relations, int k) {
        vector<int> d(n + 1);
        for (auto& e : relations) {
            // 用二进制掩码 d[y] 记录课程 y 的所有先修课程
            d[e[1]] |= 1 << e[0];
        }
        queue<pair<int, int>> q;
        q.push({0, 0});
        unordered_set<int> vis{{0}};
        while (!q.empty()) {
            auto [cur, t] = q.front();
            q.pop();
            if (cur == (1 << (n + 1)) - 2) {
                return t;
            }
            int nxt = 0;
            for (int i = 1; i <= n; ++i) {
                if ((cur & d[i]) == d[i]) {
                    nxt |= 1 << i;
                }
            }
            // 异或 cur 剔除已修课程，得到本学期可选修的课程集合 nxt
            nxt ^= cur;
            if (__builtin_popcount(nxt) <= k) {
                if (!vis.count(nxt | cur)) {
                    vis.insert(nxt | cur);
                    q.push({nxt | cur, t + 1});
                }
            } else {
                int x = nxt;
                while (nxt) {
                    if (__builtin_popcount(nxt) == k && !vis.count(nxt | cur)) {
                        vis.insert(nxt | cur);
                        q.push({nxt | cur, t + 1});
                    }
                    // 子集枚举技巧：按降序枚举 nxt 的所有非空子集
                    nxt = (nxt - 1) & x;
                }
            }
        }
        return 0;
    }
};