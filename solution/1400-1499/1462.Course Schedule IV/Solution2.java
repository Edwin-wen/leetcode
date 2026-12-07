// clang-format off
// ============================================================================
// 1462. 课程表 IV - 方法二：拓扑排序
// 【题目描述】
// 你总共需要上 numCourses 门课，课程编号依次为 0 到 numCourses-1 。你会得到一个数组 prerequisite ，其中 prerequisites[i] = [a_i, b_i] 表示如果你想选 b_i 课程，你 必须 先选 a_i 课程。
//
// - 有的课会有直接的先修课程，比如如果想上课程 1 ，你必须先上课程 0 ，那么会以 [0,1] 数对的形式给出先修课程数对。
//
// 先决条件也可以是 间接 的。如果课程 a 是课程 b 的先决条件，课程 b 是课程 c 的先决条件，那么课程 a 就是课程 c 的先决条件。
//
// 你也得到一个数组 queries ，其中 queries[j] = [u_j, v_j]。对于第 j 个查询，您应该回答课程 u_j 是否是课程 v_j 的先决条件。
//
// 返回一个布尔数组 answer ，其中 answer[j] 是第 j 个查询的答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：numCourses = 2, prerequisites = [[1,0]], queries = [[0,1],[1,0]]
// 输出：[false,true]
// 解释：[1, 0] 数对表示在你上课程 0 之前必须先上课程 1。
// 课程 0 不是课程 1 的先修课程，但课程 1 是课程 0 的先修课程。
//
// 示例 2：
//
// 输入：numCourses = 2, prerequisites = [], queries = [[1,0],[0,1]]
// 输出：[false,false]
// 解释：没有先修课程对，所以每门课程之间是独立的。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：numCourses = 3, prerequisites = [[1,2],[1,0],[2,0]], queries = [[1,0],[1,2]]
// 输出：[true,true]
//
// 提示：
//
// - 2 <= numCourses <= 100
//
// - 0 <= prerequisites.length <= (numCourses * (numCourses - 1) / 2)
//
// - prerequisites[i].length == 2
//
// - 0 <= a_i, b_i <= numCourses - 1
//
// - a_i != b_i
//
// - 每一对 [a_i, b_i] 都 不同
//
// - 先修课程图中没有环。
//
// - 1 <= queries.length <= 10^4
//
// - 0 <= u_i, v_i <= numCourses - 1
//
// - u_i != v_i
//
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
    public List<Boolean> checkIfPrerequisite(int n, int[][] prerequisites, int[][] queries) {
        boolean[][] f = new boolean[n][n];
        List<Integer>[] g = new List[n];
        int[] indeg = new int[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var p : prerequisites) {
            g[p[0]].add(p[1]);
            // 建图并维护各节点的入度
            ++indeg[p[1]];
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        while (!q.isEmpty()) {
            int i = q.poll();
            for (int j : g[i]) {
                f[i][j] = true;
                for (int h = 0; h < n; ++h) {
                    // 把 i 的所有先修节点同步传递为 j 的先修节点
                    f[h][j] |= f[h][i];
                }
                if (--indeg[j] == 0) {
                    // 若 j 的前置课程均已处理完毕，则入队
                    q.offer(j);
                }
            }
        }
        List<Boolean> ans = new ArrayList<>();
        for (var qry : queries) {
            ans.add(f[qry[0]][qry[1]]);
        }
        return ans;
    }
}