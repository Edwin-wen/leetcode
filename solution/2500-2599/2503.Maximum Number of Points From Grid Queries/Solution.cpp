// clang-format off
// ============================================================================
// 2503. 矩阵查询可获得的最大分数 - 方法一：离线排序 + 小根堆 BFS
// 【题目描述】
// 给你一个大小为 m x n 的整数矩阵 grid 和一个大小为 k 的数组 queries 。
//
// 找出一个大小为 k 的数组 answer ，且满足对于每个整数 queries[i] ，你从矩阵 左上角 单元格开始，重复以下过程：
//
// - 如果 queries[i] 严格 大于你当前所处位置单元格，如果该单元格是第一次访问，则获得 1 分，并且你可以移动到所有 4 个方向（上、下、左、右）上任一 相邻 单元格。
//
// - 否则，你不能获得任何分，并且结束这一过程。
//
// 在过程结束后，answer[i] 是你可以获得的最大分数。注意，对于每个查询，你可以访问同一个单元格 多次 。
//
// 返回结果数组 answer 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
// 输出：[5,8,1]
// 解释：上图展示了每个查询中访问并获得分数的单元格。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[5,2,1],[1,1,2]], queries = [3]
// 输出：[0]
// 解释：无法获得分数，因为左上角单元格的值大于等于 3 。
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 2 <= m, n <= 1000
//
// - 4 <= m * n <= 10^5
//
// - k == queries.length
//
// - 1 <= k <= 10^4
//
// - 1 <= grid[i][j], queries[i] <= 10^6
//
// 【算法思路】
// 各查询相互独立，且查询阈值越大，从左上角出发能访问到的连通区域单调扩张，因此可将查询连同原下标离线按阈值升序排序。
// 使用小根堆维护当前已触及边界上的单元格 (grid[i][j], i, j)，初始将 (grid[0][0], 0, 0) 入堆并标记 vis[0][0] = true。
// 按阈值从小到大处理每个查询 v：只要堆顶单元格值严格小于 v，就不断出堆、将可达格数 cnt 加一，并将四邻未访问格子入堆；堆顶 >= v 时，当前 cnt 即为该查询的答案，按原下标写回。
// 【图示推演】
// 示例: grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
// 离线排序查询: (v=2, idx=2), (v=5, idx=0), (v=6, idx=1)
// v=2: 弹出 (1,0,0), cnt=1 -> 堆顶=2 >= 2 -> ans[2] = 1
// v=5: 弹出 2,2,3,3, cnt=5 -> 堆顶=5 >= 5 -> ans[0] = 5
// v=6: 弹出 5,5,1,   cnt=8 -> 堆顶=7 >= 6 -> ans[1] = 8
// 最终返回 [5, 8, 1]。
// 【复杂度分析】
// 时间复杂度：O(k log k + mn log(mn))，其中 k 为查询数，m、n 为网格行列数，每个格子最多入堆、出堆一次。
// 空间复杂度：O(mn + k)，访问数组、小根堆与离线查询数组共占用 O(mn + k) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    const int dirs[5] = {-1, 0, 1, 0, -1};

    vector<int> maxPoints(vector<vector<int>>& grid, vector<int>& queries) {
        int k = queries.size();
        vector<pair<int, int>> qs(k);
        for (int i = 0; i < k; ++i) qs[i] = {queries[i], i};
        // 将查询连同原下标离线按阈值升序排序
        sort(qs.begin(), qs.end());
        vector<int> ans(k);
        int m = grid.size(), n = grid[0].size();
        bool vis[m][n];
        memset(vis, 0, sizeof vis);
        vis[0][0] = true;
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> q;
        q.push({grid[0][0], 0, 0});
        int cnt = 0;
        for (auto& e : qs) {
            int v = e.first;
            k = e.second;
            // 不断弹出小根堆中值严格小于当前查询阈值 v 的格子
            while (!q.empty() && get<0>(q.top()) < v) {
                auto [_, i, j] = q.top();
                q.pop();
                ++cnt;
                for (int h = 0; h < 4; ++h) {
                    int x = i + dirs[h], y = j + dirs[h + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                        // 将四邻未访问格子标记并压入小根堆等待后续扩张
                        vis[x][y] = true;
                        q.push({grid[x][y], x, y});
                    }
                }
            }
            ans[k] = cnt;
        }
        return ans;
    }
};