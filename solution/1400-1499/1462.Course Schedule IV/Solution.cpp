// clang-format off
// ============================================================================
// 1462. 课程表 IV - 方法一：Floyd 算法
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
// 判断课程 u 是否为课程 v 的先修课程，本质上是求有向图的传递闭包（全源可达性）。
// 使用布尔矩阵 f[i][j] 记录 i 能否到达 j，通过 Floyd 三重循环枚举中转点 k，若 f[i][k] 且 f[k][j] 则置 f[i][j] 为 true，之后 O(1) 回答每次查询。
// 【图示推演】
// 先修关系: 0 -> 1, 1 -> 2
// 初始矩阵: f[0][1] = true, f[1][2] = true
// 枚举中转点 k = 1: f[0][1] && f[1][2] 成立 -> f[0][2] = true
// 查询 [0, 2] -> 直接查表得 true
// 【复杂度分析】
// 时间复杂度：O(n^3 + q)，空间复杂度：O(n^2)，其中 n 为课程数，q 为查询数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<bool> checkIfPrerequisite(int n, vector<vector<int>>& prerequisites, vector<vector<int>>& queries) {
        bool f[n][n];
        memset(f, false, sizeof(f));
        for (auto& p : prerequisites) {
            // 根据直接先修关系初始化可达矩阵
            f[p[0]][p[1]] = true;
        }
        for (int k = 0; k < n; ++k) {
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    // Floyd 传递闭包：若 i 可达 k 且 k 可达 j，则 i 可达 j
                    f[i][j] |= (f[i][k] && f[k][j]);
                }
            }
        }
        vector<bool> ans;
        for (auto& q : queries) {
            // O(1) 查表回答每组查询
            ans.push_back(f[q[0]][q[1]]);
        }
        return ans;
    }
};