// clang-format off
// ============================================================================
// 1697. 检查边长度限制的路径是否存在 - 方法一：离线查询 + 并查集
// 【算法思路】
// 将所有边按边权升序排列，并将所有查询按 limit 升序离线排序（保留原始查询下标 qid）。
// 按 limit 从小到大处理每个查询：用指针 j 将所有边权严格小于当前 limit 的边加入并查集，然后直接判断两点是否在同一个连通分量中。
// 【图示推演】
// 以 edgeList = [[0,1,2],[1,2,4],[2,0,8]], queries = [[0,1,2],[0,2,5]] 为例：
// 1. 排序后边权：2, 4, 8；查询 limit：2 (id=0), 5 (id=1)
// 2. 查询 0 (limit=2)：无边权 < 2 -> find(0) != find(1) -> ans[0]=false
// 3. 查询 1 (limit=5)：加入边(0,1,2)和(1,2,4) -> find(0) == find(2) -> ans[1]=true
// 【复杂度分析】
// 时间复杂度：O(m log m + q log q + (m + q) alpha(n))；空间复杂度：O(n + q)，m 为边数，q 为查询数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<bool> distanceLimitedPathsExist(int n, vector<vector<int>>& edgeList, vector<vector<int>>& queries) {
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        // 将所有边按边权升序排列
        sort(edgeList.begin(), edgeList.end(), [](auto& a, auto& b) { return a[2] < b[2]; });
        function<int(int)> find = [&](int x) -> int {
            if (p[x] != x) p[x] = find(p[x]);
            return p[x];
        };
        int m = queries.size();
        vector<bool> ans(m);
        vector<int> qid(m);
        iota(qid.begin(), qid.end(), 0);
        // 按查询的 limit 升序排列查询下标
        sort(qid.begin(), qid.end(), [&](int i, int j) { return queries[i][2] < queries[j][2]; });
        int j = 0;
        for (int i : qid) {
            int a = queries[i][0], b = queries[i][1], limit = queries[i][2];
            // 将边权严格小于当前 limit 的边全部并入并查集
            while (j < edgeList.size() && edgeList[j][2] < limit) {
                int u = edgeList[j][0], v = edgeList[j][1];
                p[find(u)] = find(v);
                ++j;
            }
            ans[i] = find(a) == find(b);
        }
        return ans;
    }
};