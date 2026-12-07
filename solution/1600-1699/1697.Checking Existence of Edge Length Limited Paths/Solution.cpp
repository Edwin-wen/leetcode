// clang-format off
// ============================================================================
// 1697. 检查边长度限制的路径是否存在 - 方法一：离线查询 + 并查集
// 【题目描述】
// 给你一个 n 个点组成的无向图边集 edgeList ，其中 edgeList[i] = [u_i, v_i, dis_i] 表示点 u_i 和点 v_i 之间有一条长度为 dis_i 的边。请注意，两个点之间可能有 超过一条边 。
//
// 给你一个查询数组queries ，其中 queries[j] = [p_j, q_j, limit_j] ，你的任务是对于每个查询 queries[j] ，判断是否存在从 p_j 到 q_j_ 的路径，且这条路径上的每一条边都 严格小于 limit_j 。
//
// 请你返回一个 布尔数组 answer ，其中 answer.length == queries.length ，当 queries[j] 的查询结果为 true 时， answer 第 j 个值为 true ，否则为 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, edgeList = [[0,1,2],[1,2,4],[2,0,8],[1,0,16]], queries = [[0,1,2],[0,2,5]]
// 输出：[false,true]
// 解释：上图为给定的输入数据。注意到 0 和 1 之间有两条重边，分别为 2 和 16 。
// 对于第一个查询，0 和 1 之间没有小于 2 的边，所以我们返回 false 。
// 对于第二个查询，有一条路径（0 -> 1 -> 2）两条边都小于 5 ，所以这个查询我们返回 true 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 5, edgeList = [[0,1,10],[1,2,5],[2,3,9],[3,4,13]], queries = [[0,4,14],[1,4,13]]
// 输出：[true,false]
// 解释：上图为给定数据。
//
// 提示：
//
// - 2
//
// - 1
//
// - edgeList[i].length == 3
//
// - queries[j].length == 3
//
// - 0
//
// - u_i != v_i
//
// - p_j != q_j
//
// - 1
//
// - 两个点之间可能有 多条 边。
//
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