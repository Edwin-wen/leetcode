// clang-format off
// ============================================================================
// 3905. 多源图像渲染 - 方法一：多源 BFS
// 【算法思路】
// 将所有初始源点同时入队并写入结果网格 ans，按时间步分层进行多源广度优先搜索。
// 每一时间步用哈希表 vis 汇聚本轮新到达的未着色单元格，对同一单元格保留最大颜色值；本轮扩展结束后统一写入 ans 并作为下一轮队列，直至队列为空。
// 【图示推演】
// 以 n=3, m=3, sources=[[0,0,1],[2,2,2]] 为例：
// t=0: [1,0,0] / [0,0,0] / [0,0,2]
// t=1: [1,1,0] / [1,0,2] / [0,2,2]
// t=2: (0,2),(1,1),(2,0) 同时被颜色 1 和 2 到达，取最大值 2
// 最终: [1,1,2] / [1,2,2] / [2,2,2]
// 【复杂度分析】
// 时间复杂度：O(nm)，每个单元格最多被正式着色并入队一次。
// 空间复杂度：O(nm)，用于存储结果网格、队列及单轮哈希表 vis。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> colorGrid(int n, int m, vector<vector<int>>& sources) {
        vector<vector<int>> ans(n, vector<int>(m, 0));
        vector<array<int, 3>> q;
        int dirs[] = {-1, 0, 1, 0, -1};
        // 将所有初始源点写入结果网格并加入初始队列
        for (auto& s : sources) {
            ans[s[0]][s[1]] = s[2];
            q.push_back({s[0], s[1], s[2]});
        }
        while (!q.empty()) {
            // 用哈希表 vis 暂存本时间步新到达单元格的最大颜色
            unordered_map<long long, int> vis;
            for (auto& curr : q) {
                int r = curr[0], c = curr[1], color = curr[2];
                for (int i = 0; i < 4; i++) {
                    int x = r + dirs[i], y = c + dirs[i + 1];
                    // 仅向越界内且尚未着色的单元格扩散
                    if (x >= 0 && x < n && y >= 0 && y < m && ans[x][y] == 0) {
                        long long key = (long long) x * m + y;
                        if (color > vis[key]) {
                            vis[key] = color;
                        }
                    }
                }
            }
            q.clear();
            // 本步结束后统一落盘着色并构建下一时间步队列
            for (auto const& [key, color] : vis) {
                int x = key / m;
                int y = key % m;
                ans[x][y] = color;
                q.push_back({x, y, color});
            }
        }
        return ans;
    }
};
