// clang-format off
// ============================================================================
// 2146. 价格范围内最高排名的 K 样物品 - 方法一：BFS + 排序
// 【算法思路】
// 从起点 start 出发执行广度优先搜索（BFS），按层扩展即可得到起点到每个可达格子的最短步数 step；访问后将 grid[nx][ny] 置为 0 以避免重复入队。
// 在遍历过程中，将所有价格落在 [low, high] 内的物品按四元组 (距离, 价格, 行, 列) 收集到列表 pq 中；搜索结束后对 pq 升序排序并截取前 k 个坐标返回。
// 【图示推演】
// 以 grid = [[1,2,0,1],[1,3,0,1],[0,2,5,1]], pricing = [2,5], start = [0,0], k = 3 为例：
//   BFS 收集候选 (距离, 价格, 行, 列): (1,2,0,1), (2,3,1,1), (3,2,2,1), (4,5,2,2)
//   按四元组升序排序并取前 3 个坐标: [[0,1], [1,1], [2,1]]
// 【复杂度分析】
// 时间复杂度：O(m * n * log(m * n))，空间复杂度：O(m * n)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> highestRankedKItems(vector<vector<int>>& grid, vector<int>& pricing, vector<int>& start, int k) {
        int m = grid.size(), n = grid[0].size();
        int row = start[0], col = start[1];
        int low = pricing[0], high = pricing[1];
        queue<pair<int, int>> q;
        q.push({row, col});
        vector<tuple<int, int, int, int>> pq;
        if (low <= grid[row][col] && grid[row][col] <= high) {
            pq.push_back({0, grid[row][col], row, col});
        }
        grid[row][col] = 0;
        vector<int> dirs = {-1, 0, 1, 0, -1};
        // 按层 BFS 扩展，step 即为起点到当前层的最短距离
        for (int step = 1; q.size(); ++step) {
            int sz = q.size();
            for (int i = 0; i < sz; ++i) {
                auto [x, y] = q.front();
                q.pop();
                for (int j = 0; j < 4; ++j) {
                    int nx = x + dirs[j];
                    int ny = y + dirs[j + 1];
                    if (0 <= nx && nx < m && 0 <= ny && ny < n && grid[nx][ny] > 0) {
                        if (low <= grid[nx][ny] && grid[nx][ny] <= high) {
                            // 收集价格在 [low, high] 范围内的物品四元组 (距离, 价格, 行, 列)
                            pq.push_back({step, grid[nx][ny], nx, ny});
                        }
                        grid[nx][ny] = 0;
                        q.push({nx, ny});
                    }
                }
            }
        }
        // 按题目优先级排序并取前 k 个物品坐标
        sort(pq.begin(), pq.end());
        vector<vector<int>> ans;
        for (int i = 0; i < min(k, (int) pq.size()); ++i) {
            ans.push_back({get<2>(pq[i]), get<3>(pq[i])});
        }
        return ans;
    }
};
