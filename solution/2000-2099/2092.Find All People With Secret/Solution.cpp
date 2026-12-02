// clang-format off
// ============================================================================
// 2092. 找出知晓秘密的所有专家 - 方法一：按时间分组 + BFS 图遍历
//
// 【算法思路】
// 1. 秘密共享在同一时刻是瞬时且可传递的，但不同时刻之间不会逆向传播。因此先将所有会议按时间 time 升序排序。
// 2. 维护布尔数组 vis 表示每位专家是否已知晓秘密，初始 vis[0] = vis[firstPerson] = true。
// 3. 双指针 [i, j] 切分出同一时刻的所有会议，建立该时刻的临时无向图 g 并收集参与者集合 s；将 s 中所有已知情者入队，执行 BFS 将同一连通分量内的专家全部标记为知情，再推进到下一时刻。
//
// 【图示推演】
// n = 6, firstPerson = 1, 初始 vis = {0, 1}
// 按时间分组处理 meetings:
//   t = 5:  边 (1,2)   -> 1 已知情 -> BFS 传播至 2, vis = {0, 1, 2}
//   t = 8:  边 (2,3)   -> 2 已知情 -> BFS 传播至 3, vis = {0, 1, 2, 3}
//   t = 10: 边 (1,5)   -> 1 已知情 -> BFS 传播至 5, vis = {0, 1, 2, 3, 5}
//
// 【复杂度分析】
// 时间复杂度：O(m log m + n)，其中 m 为会议数、n 为专家数，排序耗时 O(m log m)，每条会议边建图与 BFS 仅处理常数次。
// 空间复杂度：O(m + n)，用于存储临时图、队列及访问数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findAllPeople(int n, vector<vector<int>>& meetings, int firstPerson) {
        vector<bool> vis(n);
        vis[0] = vis[firstPerson] = true;
        // 按会议发生时间升序排序，保证按时间线推进传播
        sort(meetings.begin(), meetings.end(), [&](const auto& x, const auto& y) {
            return x[2] < y[2];
        });
        for (int i = 0, m = meetings.size(); i < m;) {
            int j = i;
            // 双指针找出与 meetings[i] 同一时刻的所有会议区间 [i, j]
            for (; j + 1 < m && meetings[j + 1][2] == meetings[i][2];) {
                ++j;
            }
            unordered_map<int, vector<int>> g;
            unordered_set<int> s;
            for (int k = i; k <= j; ++k) {
                int x = meetings[k][0], y = meetings[k][1];
                // 构建当前时刻的临时无向图并记录涉及的专家集合
                g[x].push_back(y);
                g[y].push_back(x);
                s.insert(x);
                s.insert(y);
            }
            queue<int> q;
            for (int u : s) {
                if (vis[u]) {
                    q.push(u);
                }
            }
            // 从当前时刻已知情的专家出发 BFS，瞬时传播给同连通块所有专家
            while (!q.empty()) {
                int u = q.front();
                q.pop();
                for (int v : g[u]) {
                    if (!vis[v]) {
                        vis[v] = true;
                        q.push(v);
                    }
                }
            }
            i = j + 1;
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
