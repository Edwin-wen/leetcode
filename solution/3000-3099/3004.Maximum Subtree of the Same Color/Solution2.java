// clang-format off
// ============================================================================
// 3004. 相同颜色的最大子树 - 方法二：显式栈迭代后序遍历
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
// 当树退化为长度为 50000 的链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
// 栈中元素为 (节点 a, 父节点 fa, 状态 state)：state = 0 表示首次访问，先压入离开标记 (a, fa, 1) 再压入所有子节点；state = 1 表示子节点均已处理完毕，汇总子树大小与同色标记 ok[a] 并更新答案。
// 【图示推演】
// 显式栈后序模拟过程：
//   弹出 (a, fa, 0) -> 压入 (a, fa, 1)，再依次压入各子节点 (b, a, 0)
//   子节点全部弹出并计算完 size[b] 与 ok[b] 后，弹出 (a, fa, 1)
//   汇总 size[a] += size[b]，检验 colors[a] == colors[b] && ok[b]，若全同色则更新 ans。
// 【复杂度分析】
// 时间复杂度 O(n)，每个节点入栈出栈两次；空间复杂度 O(n)，避免系统递归栈溢出。
// ============================================================================
// clang-format on

class Solution {
    public int maximumSubtreeSize(int[][] edges, int[] colors) {
        int n = edges.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int[] size = new int[n];
        Arrays.fill(size, 1);
        boolean[] ok = new boolean[n];
        int ans = 0;
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1], state = cur[2];
            // 首次进入节点：先压入离开标记，再压入所有子节点
            if (state == 0) {
                stk.push(new int[] {a, fa, 1});
                for (int b : g[a]) {
                    if (b != fa) {
                        stk.push(new int[] {b, a, 0});
                    }
                }
            } else {
                // 离开节点时汇总各子节点规模并判断整棵子树是否同色
                boolean good = true;
                for (int b : g[a]) {
                    if (b != fa) {
                        good = good && colors[a] == colors[b] && ok[b];
                        size[a] += size[b];
                    }
                }
                // 仅当整棵子树同色时更新答案
                if (good) {
                    ans = Math.max(ans, size[a]);
                }
                ok[a] = good;
            }
        }
        return ans;
    }
}
