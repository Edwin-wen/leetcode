// clang-format off
// ============================================================================
// 317. 离建筑物最近的距离 - 方法一：对每座建筑物分别执行 BFS
//
// 【题目描述】
// 给你一个 m × n 的网格，值为 0 、 1 或 2 ，其中:
//
// - 每一个 0 代表一块你可以自由通过的 空地
//
// - 每一个 1 代表一个你不能通过的 建筑
//
// - 每个 2 标记一个你不能通过的 障碍
//
// 你想要在一块空地上建造一所房子，在 最短的总旅行距离 内到达所有的建筑。你只能上下左右移动。
//
// 返回到该房子的 最短旅行距离 。如果根据上述规则无法建造这样的房子，则返回 -1 。
//
// 总旅行距离 是朋友们家到聚会地点的距离之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[1,0,2,0,1],[0,0,0,0,0],[0,0,1,0,0]]
// 输出：7
// 解析：给定三个建筑物 (0,0)、(0,4) 和 (2,2) 以及一个位于 (0,2) 的障碍物。
// 由于总距离之和 3+3+1=7 最优，所以位置 (1,2) 是符合要求的最优地点。
// 故返回7。
//
// 示例 2:
//
// 输入: grid = [[1,0]]
// 输出: 1
//
// 示例 3:
//
// 输入: grid = [[1]]
// 输出: -1
//
// 提示:
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 50
//
// - grid[i][j] 是 0, 1 或 2
//
// - grid 中 至少 有 一幢 建筑
//
// 【算法思路】
// 网格中 0 为空地、1 为建筑物、2 为障碍物，要求找到一块能到达全部建筑物且总曼哈顿路径距离之和最小的空地。
// 由于建筑物不可穿越，枚举每个空地去搜所有建筑可能重复大量路径；改为枚举每一座建筑物 (i, j)（总数记为 total），从它出发执行一次 BFS：
// - 每次只能走入尚未在本次 BFS 中访问过的空地 (grid[x][y] == 0)；
// - 将该空地的可达建筑计数 cnt[x][y] 加 1，并将当前步数 d 累加到 dist[x][y] 中。
// 所有建筑物 BFS 完成后，遍历全部空地，仅在 cnt[i][j] == total（能到达全部建筑）的位置中取 dist[i][j] 的最小值；若无符合条件空地则返回 -1。
//
// 【图示推演】
// 示例：grid = [[1,0,2,0,1], [0,0,0,0,0], [0,0,1,0,0]]，total = 3
// 从 (0,0) BFS -> 空地 (1,2) 距离=3, cnt=1
// 从 (0,4) BFS -> 空地 (1,2) 距离+=3 (=6), cnt=2
// 从 (2,2) BFS -> 空地 (1,2) 距离+=1 (=7), cnt=3 == total
// 检查全部 cnt==3 的空地，最小距离和为 7（位于 (1,2)）
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2)，最多有 O(mn) 座建筑物，每次 BFS 最多遍历 O(mn) 个格子。
// - 空间复杂度：O(mn)，距离和矩阵 dist、可达计数矩阵 cnt、队列及访问标记均占 O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    int shortestDistance(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        typedef pair<int, int> pii;
        queue<pii> q;
        int total = 0;
        vector<vector<int>> cnt(m, vector<int>(n));
        vector<vector<int>> dist(m, vector<int>(n));
        vector<int> dirs = {-1, 0, 1, 0, -1};
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    // 统计建筑总数 total，并以每座建筑为起点发起一次独立 BFS
                    ++total;
                    q.push({i, j});
                    vector<vector<bool>> vis(m, vector<bool>(n));
                    int d = 0;
                    while (!q.empty()) {
                        ++d;
                        for (int k = q.size(); k > 0; --k) {
                            auto p = q.front();
                            q.pop();
                            for (int l = 0; l < 4; ++l) {
                                int x = p.first + dirs[l];
                                int y = p.second + dirs[l + 1];
                                // 仅向未访问过的空地扩散，累加到达计数 cnt 与累计距离 dist
                                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 0 && !vis[x][y]) {
                                    ++cnt[x][y];
                                    dist[x][y] += d;
                                    q.push({x, y});
                                    vis[x][y] = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        int ans = INT_MAX;
        for (int i = 0; i < m; ++i)
            for (int j = 0; j < n; ++j)
                // 筛选能够触达所有 total 座建筑物的空地，取最小总距离
                if (grid[i][j] == 0 && cnt[i][j] == total)
                    ans = min(ans, dist[i][j]);
        return ans == INT_MAX ? -1 : ans;
    }
};