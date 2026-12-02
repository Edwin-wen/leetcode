// clang-format off
// ============================================================================
// 1743. 从相邻元素对还原数组 - 方法二：哈希表建图 + DFS 递归遍历
//
// 【算法思路】
// 相邻元素对构成一条无向链，首尾两个端点的度数为 1，其余内部节点的度数为 2。
// 先用哈希表 g 建立无向邻接表，找到任意度数为 1 的端点作为起点执行 DFS；递归时传入父节点 fa 防止走回头路，按访问顺序依次将节点写入结果数组即可。
//
// 【图示推演】
// 例：adjacentPairs = [[2,1], [3,4], [3,2]]
//   邻接表 g = {1:[2], 2:[1,3], 3:[4,2], 4:[3]}
//   从度为 1 的 1 出发 DFS(1, fa=1e6)：
//     1 -> 2 (j!=1e6) -> 3 (j!=1) -> 4 (j!=2) -> 结束，得 [1, 2, 3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅访问一次。
// - 空间复杂度：O(n)，用于邻接表及深度为 n 的递归栈。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private int[] ans;

    public int[] restoreArray(int[][] adjacentPairs) {
        for (var e : adjacentPairs) {
            int a = e[0], b = e[1];
            // 构建无向邻接表
            g.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
            g.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
        }
        int n = adjacentPairs.length + 1;
        ans = new int[n];
        for (var e : g.entrySet()) {
            // 从度数为 1 的端点出发递归还原数组
            if (e.getValue().size() == 1) {
                dfs(e.getKey(), 1000000, 0);
                break;
            }
        }
        return ans;
    }

    private void dfs(int i, int fa, int k) {
        ans[k++] = i;
        for (int j : g.get(i)) {
            // 跳过父节点 fa，沿链继续 DFS
            if (j != fa) {
                dfs(j, i, k);
            }
        }
    }
}