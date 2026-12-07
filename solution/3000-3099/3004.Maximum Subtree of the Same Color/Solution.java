// clang-format off
// ============================================================================
// 3004. 相同颜色的最大子树 - 方法一：后序 DFS
// 【题目描述】
// 给定一个二维整数数组 edges，表示一个有 n 个节点的树，节点编号从 0 到 n - 1，以节点 0 为根，其中 edges[i] = [u_i, v_i] 表示节点 v_i 和 u_i 之间存在一条边。
//
// 还给定一个 下标从 0 开始，大小为 n 的整数数组 colors，其中 colors[i] 表示节点 i 分配的颜色。
//
// 我们希望找到一个节点 v，使得 v 的子树中的每个节点具有 相同 的颜色。
//
// 返回 具有 尽可能多 节点 且 符合上述要求的子树大小。
//
// [图示见题面]
//
// 示例 1：
//
// 输入：edges = [[0,1],[0,2],[0,3]], colors = [1,1,2,3]
// 输出：1
// 解释：每种颜色分别对应为：1 -> 红色，2 -> 绿色，3 -> 蓝色。我们可以看到以节点 0 为根的子树具有不同颜色的子节点。任何其他子树都是相同颜色的，并且大小为 1。因此，我们返回 1。
//
// 示例 2：
//
// 输入：edges = [[0,1],[0,2],[0,3]], colors = [1,1,1,1]
// 输出：4
// 解释：整个树具有相同的颜色，以节点 0 为根的子树具有节点数最多，为 4。因此，我们返回 4。
//
// [图示见题面]
//
// 示例 3：
//
// 输入：edges = [[0,1],[0,2],[2,3],[2,4]], colors = [1,2,3,3,3]
// 输出：3
// 解释：每种颜色分别对应为：1 -> 红色，2 -> 绿色，3 -> 蓝色。我们可以看到以节点 0 为根的子树有不同颜色的子节点。其他任何子树都是相同颜色的，但以节点 2 为根的子树的大小为 3，这是最大的。因此，我们返回 3。
//
// 提示：
//
// - n == edges.length + 1
//
// - 1 <= n <= 5 * 10^4
//
// - edges[i] == [u_i, v_i]
//
// - 0 <= u_i, v_i < n
//
// - colors.length == n
//
// - 1 <= colors[i] <= 10^5
//
// - 输入被生成，使得由 edges 表示的图是一棵树。
//
// 【算法思路】
// 一棵以节点 a 为根的子树所有节点同色，当且仅当 a 的每个子节点 b 的子树本身同色，且 colors[a] == colors[b]。
// 建图后从根节点 0 做后序 DFS：递归汇总每个子树的节点数 size[a] 并判断子树是否同色 ok，若 ok 为真则用 size[a] 更新最大同色子树大小 ans。
// 【图示推演】
// 以 edges = [[0,1],[0,2],[2,3],[2,4]], colors = [1,2,3,3,3] 为例：
//   叶节点 1(色2), 3(色3), 4(色3)：各自同色，size=1 -> ans=1
//   节点 2(色3)：子 3,4 同色且颜色均为 3 -> ok=true, size[2]=3 -> ans=3
//   节点 0(色1)：子 1(色2), 2(色3) 与根不同色 -> ok=false, size[0]=5
// 最终返回 ans = 3。
// 【复杂度分析】
// 时间复杂度 O(n)，每个节点与每条边访问常数次；空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] colors;
    private int[] size;
    private int ans;

    public int maximumSubtreeSize(int[][] edges, int[] colors) {
        int n = edges.length + 1;
        g = new List[n];
        size = new int[n];
        this.colors = colors;
        Arrays.fill(size, 1);
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        dfs(0, -1);
        return ans;
    }

    private boolean dfs(int a, int fa) {
        boolean ok = true;
        for (int b : g[a]) {
            if (b != fa) {
                // 递归检查子节点子树是否同色，并验证与当前节点颜色一致
                boolean t = dfs(b, a);
                ok = ok && colors[a] == colors[b] && t;
                // 累加子节点子树规模到当前节点
                size[a] += size[b];
            }
        }
        // 仅当整棵子树同色时更新最大子树大小
        if (ok) {
            ans = Math.max(ans, size[a]);
        }
        return ok;
    }
}
