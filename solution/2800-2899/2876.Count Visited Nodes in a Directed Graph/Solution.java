// clang-format off
// ============================================================================
// 2876. 有向图访问计数 - 方法一：基环树 + 遍历搜索
//
// 【算法思路】
// 每个节点出度均为 1，整个有向图由若干内向基环树组成。从任意未计算答案的节点 i 沿出边前进，并用 vis[j] 记录本轮访问次序。
// 当遇到已访问节点 j 时有两种情况：若 ans[j] == 0，说明 j 在本轮路径上形成了环，环长 cycle = cnt - vis[j] + 1；若 ans[j] > 0，说明接入了此前已算完的路径，总步数 total = cnt + ans[j]。
// 再次从 i 出发沿路径回填答案：环外节点答案每次递减 1，进入环内后所有节点答案均保持为 cycle，统一写为 ans[j] = max(total--, cycle)。
//
// 【图示推演】
// 示例：edges = [1, 2, 0, 0]
// i=0: 0(vis=1) -> 1(vis=2) -> 2(vis=3) -> 0(已访且 ans[0]=0)
//   cycle = 3 - 1 + 1 = 3, total = 3 => 回填 ans[0]=3, ans[1]=3, ans[2]=3
// i=3: 3(vis=1) -> 0(已访且 ans[0]=3)
//   cycle = 0, total = 1 + 3 = 4 => 回填 ans[3]=4
// 最终返回 [3, 3, 3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多被访问两次（一次标记 vis，一次回填 ans）。
// - 空间复杂度：O(n)，用于存储访问次序 vis 和答案数组 ans。
// ============================================================================
// clang-format on

class Solution {
    public int[] countVisitedNodes(List<Integer> edges) {
        int n = edges.size();
        int[] ans = new int[n];
        int[] vis = new int[n];
        for (int i = 0; i < n; ++i) {
            if (ans[i] == 0) {
                int cnt = 0, j = i;
                // 沿出边前进并记录本轮访问次序，直到遇到已访问节点
                while (vis[j] == 0) {
                    vis[j] = ++cnt;
                    j = edges.get(j);
                }
                int cycle = 0, total = cnt + ans[j];
                // 若 ans[j]==0 说明本轮形成了新环，计算环长 cycle
                if (ans[j] == 0) {
                    cycle = cnt - vis[j] + 1;
                }
                j = i;
                while (ans[j] == 0) {
                    // 沿路径回填答案：环外逐点递减，环内统一为环长 cycle
                    ans[j] = Math.max(total--, cycle);
                    j = edges.get(j);
                }
            }
        }
        return ans;
    }
}