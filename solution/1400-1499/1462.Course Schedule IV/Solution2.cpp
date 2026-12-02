// clang-format off
// ============================================================================
// 1462. 课程表 IV - 方法二：拓扑排序
// 【算法思路】
// 课程依赖构成有向无环图（DAG），按拓扑序从入度为 0 的课程出发依次向后继节点传递先修关系。
// 处理边 i -> j 时，不仅标记 f[i][j] = true，还将 i 的所有先修课程 h（满足 f[h][i] = true）合并为 j 的先修课程。
// 【图示推演】
// 先修关系: 0 -> 1 -> 2, 初始入度 indeg = [0, 1, 1]
// 出队 0: 置 f[0][1]=true, indeg[1] 变为 0 入队
// 出队 1: 置 f[1][2]=true, 继承 1 的祖先 0 得 f[0][2]=true, indeg[2] 变为 0
// 查询 [0, 2] -> 查表返回 true
// 【复杂度分析】
// 时间复杂度：O(n * (n + m) + q)，最坏 O(n^3)，空间复杂度：O(n^2)，其中 m 为先修关系数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<bool> checkIfPrerequisite(int n, vector<vector<int>>& prerequisites, vector<vector<int>>& queries) {
        bool f[n][n];
        memset(f, false, sizeof(f));
        vector<int> g[n];
        vector<int> indeg(n);
        for (auto& p : prerequisites) {
            g[p[0]].push_back(p[1]);
            // 建图并统计各课程的入度
            ++indeg[p[1]];
        }
        queue<int> q;
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.push(i);
            }
        }
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            for (int j : g[i]) {
                f[i][j] = true;
                for (int h = 0; h < n; ++h) {
                    // 将节点 i 的所有先修课程传递给后继节点 j
                    f[h][j] |= f[h][i];
                }
                // 后继节点入度归零时入队，继续拓扑扩散
                if (--indeg[j] == 0) {
                    q.push(j);
                }
            }
        }
        vector<bool> ans;
        for (auto& qry : queries) {
            ans.push_back(f[qry[0]][qry[1]]);
        }
        return ans;
    }
};