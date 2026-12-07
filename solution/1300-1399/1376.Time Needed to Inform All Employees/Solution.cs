// ============================================================================
// 1376. 通知所有员工所需的时间 - 方法一：DFS
// 【题目描述】
// 公司里有 n 名员工，每个员工的 ID 都是独一无二的，编号从 0 到 n - 1。公司的总负责人通过 headID 进行标识。
//
// 在 manager 数组中，每个员工都有一个直属负责人，其中 manager[i] 是第 i 名员工的直属负责人。对于总负责人，manager[headID] = -1。题目保证从属关系可以用树结构显示。
//
// 公司总负责人想要向公司所有员工通告一条紧急消息。他将会首先通知他的直属下属们，然后由这些下属通知他们的下属，直到所有的员工都得知这条紧急消息。
//
// 第 i 名员工需要 informTime[i] 分钟来通知它的所有直属下属（也就是说在 informTime[i] 分钟后，他的所有直属下属都可以开始传播这一消息）。
//
// 返回通知所有员工这一紧急消息所需要的 分钟数 。
//
// 示例 1：
//
// 输入：n = 1, headID = 0, manager = [-1], informTime = [0]
// 输出：0
// 解释：公司总负责人是该公司的唯一一名员工。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, headID = 2, manager = [2,2,-1,2,2,2], informTime = [0,0,1,0,0,0]
// 输出：1
// 解释：id = 2 的员工是公司的总负责人，也是其他所有员工的直属负责人，他需要 1 分钟来通知所有员工。
// 上图显示了公司员工的树结构。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 0 <= headID < n
//
// - manager.length == n
//
// - 0 <= manager[i] < n
//
// - manager[headID] == -1
//
// - informTime.length == n
//
// - 0 <= informTime[i] <= 1000
//
// - 如果员工 i 没有下属，informTime[i] == 0 。
//
// - 题目 保证 所有员工都可以收到通知。
//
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
