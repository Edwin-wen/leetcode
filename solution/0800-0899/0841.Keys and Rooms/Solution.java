// clang-format off
// ============================================================================
// 841. 钥匙和房间 - 方法一：深度优先搜索（DFS）
// 【算法思路】
// 将 n 个房间看作有向图的 n 个节点，房间 i 中的每把钥匙 j 看作一条有向边 i -> j，问题等价于判断从节点 0 出发能否到达全部 n 个节点。
// 使用访问标记数组 vis 和计数器 cnt，从房间 0 开始递归 DFS：遇到已访问房间直接返回，否则标记已访问、计数加 1，并递归进入该房间所有钥匙对应的房间。
// 搜索结束后判断访问过的房间总数是否等于 n。
// 【图示推演】
// 以 rooms = [[1,3], [3,0,1], [2], [0]] 为例：
//   dfs(0): 标记 0 (cnt=1) -> 访 1
//     dfs(1): 标记 1 (cnt=2) -> 访 3
//       dfs(3): 标记 3 (cnt=3) -> 0 已访跳过
//   结束时 cnt=3 != 4（房间 2 不可达），返回 false。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为房间数，m 为钥匙总数，每个房间和每把钥匙最多访问一次。
// 空间复杂度：O(n)，用于访问标记数组 vis 和 DFS 递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int cnt;
    private boolean[] vis;
    private List<List<Integer>> g;

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        g = rooms;
        vis = new boolean[g.size()];
        dfs(0);
        // 检查 DFS 访问到的房间总数是否等于房间总数
        return cnt == g.size();
    }

    private void dfs(int i) {
        // 已访问过的房间直接返回
        if (vis[i]) {
            return;
        }
        vis[i] = true;
        // 标记已访问并沿当前房间的钥匙继续深搜
        ++cnt;
        for (int j : g.get(i)) {
            dfs(j);
        }
    }
}
