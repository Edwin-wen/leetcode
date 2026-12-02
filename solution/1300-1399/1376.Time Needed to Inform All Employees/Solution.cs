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

public class Solution {
    private List<int>[] g;
    private int[] informTime;

    public int NumOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        g = new List<int>[n];
        for (int i = 0; i < n; ++i) {
            g[i] = new List<int>();
        }
        this.informTime = informTime;
        for (int i = 0; i < n; ++i) {
            if (manager[i] != -1) {
                // 建立上司到直接下属的邻接表
                g[manager[i]].Add(i);
            }
        }
        // 从总负责人出发递归求解
        return dfs(headID);
    }

    private int dfs(int i) {
        int ans = 0;
        foreach (int j in g[i]) {
            // 汇总所有下属子树的最大通知耗时
            ans = Math.Max(ans, dfs(j) + informTime[i]);
        }
        return ans;
    }
}
