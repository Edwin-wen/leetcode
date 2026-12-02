// clang-format off
// ============================================================================
// 1376. 通知所有员工所需的时间 - 方法一：DFS
// 【算法思路】
// 根据 manager 数组建立有向树邻接表 g，g[i] 存放员工 i 的所有直接下属。
// 定义 dfs(i) 为员工 i 将消息传遍其整棵下属子树所需的最长时间：叶子节点返回 0，非叶子节点返回 max(dfs(j) + informTime[i])，最终答案为 dfs(headID)。
// 【图示推演】
// headID=2, manager=[2,2,-1,2,2,2], informTime=[0,0,1,0,0,0]
// 树结构: 2 -> {0, 1, 3, 4, 5}，各叶子 dfs=0
// dfs(2) = max(0 + 1) = 1 分钟
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工总数。
// ============================================================================
// clang-format on

class Solution {
public:
    int numOfMinutes(int n, int headID, vector<int>& manager, vector<int>& informTime) {
        vector<vector<int>> g(n);
        for (int i = 0; i < n; ++i) {
            if (manager[i] >= 0) {
                // 构建上司到直接下属的邻接表
                g[manager[i]].push_back(i);
            }
        }
        function<int(int)> dfs = [&](int i) -> int {
            int ans = 0;
            for (int j : g[i]) {
                // 递归计算通知每个下属子树所需时间并取最大值
                ans = max(ans, dfs(j) + informTime[i]);
            }
            return ans;
        };
        // 从总负责人 headID 开始自顶向下递归
        return dfs(headID);
    }
};
