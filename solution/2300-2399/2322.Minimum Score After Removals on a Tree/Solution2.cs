// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法二：显式栈 + 子树异或和
// 【题目描述】
// 存在一棵无向连通树，树中有编号从 0 到 n - 1 的 n 个节点， 以及 n - 1 条边。
//
// 给你一个下标从 0 开始的整数数组 nums ，长度为 n ，其中 nums[i] 表示第 i 个节点的值。另给你一个二维整数数组 edges ，长度为 n - 1 ，其中 edges[i] = [a_i, b_i] 表示树中存在一条位于节点 a_i 和 b_i 之间的边。
//
// 删除树中两条 不同 的边以形成三个连通组件。对于一种删除边方案，定义如下步骤以计算其分数：
//
// - 分别获取三个组件 每个 组件中所有节点值的异或值。
//
// - 最大 异或值和 最小 异或值的 差值 就是这一种删除边方案的分数。
//
// - 例如，三个组件的节点值分别是：[4,5,7]、[1,9] 和 [3,3,3] 。三个异或值分别是 4 ^ 5 ^ 7 = 6、1 ^ 9 = 8 和 3 ^ 3 ^ 3 = 3 。最大异或值是 8 ，最小异或值是 3 ，分数是 8 - 3 = 5 。
//
// 返回在给定树上执行任意删除边方案可能的 最小 分数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [1,5,5,4,11], edges = [[0,1],[1,2],[1,3],[3,4]]
// 输出：9
// 解释：上图展示了一种删除边方案。
// - 第 1 个组件的节点是 [1,3,4] ，值是 [5,4,11] 。异或值是 5 ^ 4 ^ 11 = 10 。
// - 第 2 个组件的节点是 [0] ，值是 [1] 。异或值是 1 = 1 。
// - 第 3 个组件的节点是 [2] ，值是 [5] 。异或值是 5 = 5 。
// 分数是最大异或值和最小异或值的差值，10 - 1 = 9 。
// 可以证明不存在分数比 9 小的删除边方案。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [5,5,2,4,4,2], edges = [[0,1],[1,2],[5,2],[4,3],[1,3]]
// 输出：0
// 解释：上图展示了一种删除边方案。
// - 第 1 个组件的节点是 [3,4] ，值是 [4,4] 。异或值是 4 ^ 4 = 0 。
// - 第 2 个组件的节点是 [1,0] ，值是 [5,5] 。异或值是 5 ^ 5 = 0 。
// - 第 3 个组件的节点是 [2,5] ，值是 [2,2] 。异或值是 2 ^ 2 = 0 。
// 分数是最大异或值和最小异或值的差值，0 - 0 = 0 。
// 无法获得比 0 更小的分数 0 。
//
// 提示：
//
// - n == nums.length
//
// - 3 <= n <= 1000
//
// - 1 <= nums[i] <= 10^8
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - edges 表示一棵有效的树
//
// 【算法思路】
// 整体枚举策略与方法一相同：先求整树异或和 s，再枚举第一条被删边 (i, j)，先算含 i 连通块异或和 s1，再枚举块内第二条被删边更新三块极差。
// 为避免链状树上递归 DFS 栈溢出，使用显式栈模拟后序遍历，栈中存放三元组 (节点, 父节点, 状态)。
// 状态 0 时压入自身退出标记 (状态 1) 及所有子节点；状态 1 时子节点子树异或均已就绪，汇总当前子树异或并更新答案。
// 【图示推演】
// 显式栈后序模拟: 弹出 (i, fa, 0) -> 压入 (i, fa, 1) 与子 (j, i, 0)
// 当 (i, fa, 1) 弹出时，所有子节点 sub[j] 已计算完毕
// 汇总 sub[i] = nums[i] ^ XOR(sub[j])，在第二遍遍历中以 s2 = sub[j] 更新极差
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 2(n-1) 条有向边，每次显式栈遍历 O(n)。
// 空间复杂度：O(n)，邻接表、sub 数组与显式栈均占 O(n) 空间。
// ============================================================================

public class Solution {
    public int MinimumScore(int[] nums, int[][] edges) {
        int n = nums.Length;
        List<int>[] g = new List<int>[n];
        for (int i = 0; i < n; i++) {
            g[i] = new List<int>();
        }
        foreach (var e in edges) {
            int a = e[0], b = e[1];
            g[a].Add(b);
            g[b].Add(a);
        }

        int s = 0;
        foreach (int x in nums) {
            s ^= x;
        }

        int ComponentXor(int root, int ban) {
            int[] sub = new int[n];
            var stk = new Stack<int[]>();
            stk.Push(new int[] { root, ban, 0 });
            while (stk.Count > 0) {
                int[] cur = stk.Pop();
                int i = cur[0], fa = cur[1], state = cur[2];
                if (state == 0) {
                    // 显式栈后序遍历：先压退出标记状态 1 再压入未访问子节点
                    stk.Push(new int[] { i, fa, 1 });
                    foreach (int j in g[i]) {
                        if (j != fa) {
                            stk.Push(new int[] { j, i, 0 });
                        }
                    }
                } else {
                    int res = nums[i];
                    foreach (int j in g[i]) {
                        if (j != fa) {
                            res ^= sub[j];
                        }
                    }
                    sub[i] = res;
                }
            }
            return sub[root];
        }

        int Collect(int root, int ban, int s1) {
            int best = int.MaxValue;
            int[] sub = new int[n];
            var stk = new Stack<int[]>();
            stk.Push(new int[] { root, ban, 0 });
            while (stk.Count > 0) {
                int[] cur = stk.Pop();
                int i = cur[0], fa = cur[1], state = cur[2];
                if (state == 0) {
                    stk.Push(new int[] { i, fa, 1 });
                    foreach (int j in g[i]) {
                        if (j != fa) {
                            stk.Push(new int[] { j, i, 0 });
                        }
                    }
                } else {
                    int res = nums[i];
                    foreach (int j in g[i]) {
                        if (j != fa) {
                            int s2 = sub[j];
                            res ^= s2;
                            // 利用已就绪的子树异或 s2 计算三块极差并更新最优解
                            int mx = Math.Max(Math.Max(s ^ s1, s2), s1 ^ s2);
                            int mn = Math.Min(Math.Min(s ^ s1, s2), s1 ^ s2);
                            best = Math.Min(best, mx - mn);
                        }
                    }
                    sub[i] = res;
                }
            }
            return best;
        }

        int ans = int.MaxValue;
        for (int i = 0; i < n; ++i) {
            foreach (int j in g[i]) {
                // 枚举第一条被删边 (i, j) 并分别调用两遍显式栈遍历
                int s1 = ComponentXor(i, j);
                ans = Math.Min(ans, Collect(i, j, s1));
            }
        }
        return ans;
    }
}
