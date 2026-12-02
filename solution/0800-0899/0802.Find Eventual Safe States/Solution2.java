// clang-format off
// ============================================================================
// 802. 找到最终的安全状态 - 方法二：DFS + 三色标记法
// 【算法思路】
// 使用三色标记数组 color 对每个节点进行 DFS 判定：0（白色）表示未访问，1（灰色）表示正在当前递归路径中或已在环上，2（黑色）表示已确认为安全节点。
// 访问节点 i 时先将其染灰（1），再递归检查其所有出边邻接点 j：若任一邻接点返回 false（遇到灰色成环或通向环），则节点 i 保持灰色并返回 false。
// 若所有邻接点均安全，则将节点 i 染黑（2）并返回 true。最终按升序收集所有返回 true 的节点即可。
// 【图示推演】
// 以 graph = [[1,2],[2,3],[5],[0],[5],[],[]] 为例：
//   dfs(0): 0(灰) -> 1(灰) -> 2(灰) -> 5(黑,安全) -> 2(黑,安全)
//           1 继续访 3(灰) -> 0(灰,成环!) -> 返回 false，3、1、0 均保持灰色
//   dfs(4): 4(灰) -> 5(黑,安全) -> 4(黑,安全)；dfs(6): 6(黑,安全)
//   安全节点为 [2, 4, 5, 6]。
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点和每条边最多被访问一次。
// 空间复杂度：O(n)，用于三色标记数组和 DFS 递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] color;
    private int[][] g;

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        color = new int[n];
        g = graph;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (dfs(i)) {
                ans.add(i);
            }
        }
        return ans;
    }

    private boolean dfs(int i) {
        // 若已访问过，仅当颜色为 2（黑色）时才安全
        if (color[i] > 0) {
            return color[i] == 2;
        }
        // 标记为 1（灰色），表示位于当前递归路径中
        color[i] = 1;
        for (int j : g[i]) {
            if (!dfs(j)) {
                return false;
            }
        }
        // 所有出边均安全，标记为 2（黑色）
        color[i] = 2;
        return true;
    }
}