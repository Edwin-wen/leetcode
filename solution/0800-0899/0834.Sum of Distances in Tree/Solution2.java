// clang-format off
// ============================================================================
// 834. 树中距离之和 - 方法二：换根 DP（显式栈迭代）
// 【题目描述】
// 给定一个无向、连通的树。树中有 n 个标记为 0...n-1 的节点以及 n-1 条边 。
//
// 给定整数 n 和数组 edges ， edges[i] = [a_i, b_i]表示树中的节点 a_i 和 b_i 之间有一条边。
//
// 返回长度为 n 的数组 answer ，其中 answer[i] 是树中第 i 个节点与所有其他节点之间的距离之和。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]]
// 输出: [8,12,6,10,10,10]
// 解释: 树如图所示。
// 我们可以计算出 dist(0,1) + dist(0,2) + dist(0,3) + dist(0,4) + dist(0,5)
// 也就是 1 + 1 + 2 + 2 + 2 = 8。 因此，answer[0] = 8，以此类推。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: n = 1, edges = []
// 输出: [0]
//
// 示例 3:
//
// [图示见题面]
//
// 输入: n = 2, edges = [[1,0]]
// 输出: [1,1]
//
// 提示:
//
// - 1 <= n <= 3 * 10^4
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - 给定的输入保证为有效的树
//
// 【算法思路】
// 当树退化为长度为 3*10^4 的链时，递归 DFS 可能触发栈溢出；改用显式栈模拟两遍遍历，彻底避免递归深度限制。
// 第一遍用带状态标记 state 的栈模拟后序遍历：state=0 时累加深度到 ans[0]，将自身以 state=1 重新入栈再压入子节点；state=1 时所有子节点 size 已算完，汇总 size[i] = 1 + sum(size[j])。
// 第二遍用显式栈 walk 模拟前序换根，按转移公式 t - size[j] + n - size[j] 将父节点答案推向子节点。
// 【图示推演】
// 以链 0 - 1 - 2 (n = 3) 为例：
//   第一遍后序栈: (0,0)->(0,1),(1,0)->(1,1),(2,0)->(2,1) => ans[0]=3, size=[3,2,1]
//   第二遍换根栈: (0,3) -> 压入 (1, 3-2+1=2) -> 压入 (2, 2-1+2=3)
//   最终 ans = [3, 2, 3]。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在两个显式栈中各进出常数次。
// 空间复杂度：O(n)，用于邻接表、size 数组与显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int[] ans = new int[n];
        int[] size = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0, 0});
        while (!stk.isEmpty()) {
            int[] f = stk.pop();
            int i = f[0], fa = f[1], d = f[2], state = f[3];
            // state=0 首次入栈：累加深度并压入 state=1 帧等待子节点返回
            if (state == 0) {
                ans[0] += d;
                stk.push(new int[] {i, fa, d, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push(new int[] {j, i, d + 1, 0});
                    }
                }
            } else {
                // state=1 后序汇总：计算当前节点子树大小 size[i]
                size[i] = 1;
                for (int j : g[i]) {
                    if (j != fa) {
                        size[i] += size[j];
                    }
                }
            }
        }
        Deque<int[]> walk = new ArrayDeque<>();
        walk.push(new int[] {0, -1, ans[0]});
        while (!walk.isEmpty()) {
            int[] f = walk.pop();
            int i = f[0], fa = f[1], t = f[2];
            ans[i] = t;
            for (int j : g[i]) {
                if (j != fa) {
                    // 显式栈前序换根：按换根公式推算子节点 j 的距离和
                    walk.push(new int[] {j, i, t - size[j] + n - size[j]});
                }
            }
        }
        return ans;
    }
}
