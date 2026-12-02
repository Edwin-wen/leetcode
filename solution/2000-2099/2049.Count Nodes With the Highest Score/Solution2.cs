// ============================================================================
// 2049. 统计最高分的节点数目 - 方法二：显式栈
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出。使用显式栈模拟后序遍历可彻底避免递归深度限制。
// 栈中状态为 (i, fa, state)：首次弹出 state=0 时压入离开标记 (i, fa, 1) 及所有子节点 (j, i, 0)；再次弹出 state=1 时所有子节点子树大小 sz[j] 已就绪，据此累乘计算 score 与 sz[i] 并更新最高分计数。
// 【图示推演】
// 示例：parents = [-1, 2, 0]（链 0 -> 2 -> 1，n = 3）
//   出栈顺序（后序离开态 state=1）：1 -> 2 -> 0
//   离开 1：sz[1]=1, 上方块 3-1=2 -> score=2 (mx=2, ans=1)
//   离开 2：sz[2]=2, 孩子 1(1), 上方块 3-2=1 -> score=1
//   离开 0：sz[0]=3, 孩子 2(2) -> score=2 (mx=2, ans=2)
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次。
// 空间复杂度：O(n)，用于存储邻接表、子树大小数组与显式栈。
// ============================================================================

public class Solution {
    public int CountHighestScoreNodes(int[] parents) {
        int n = parents.Length;
        List<int>[] g = new List<int>[n];
        for (int i = 0; i < n; ++i) {
            g[i] = new List<int>();
        }
        for (int i = 1; i < n; ++i) {
            g[parents[i]].Add(i);
        }
        int ans = 0;
        long mx = 0;
        int[] sz = new int[n];
        Stack<int[]> stk = new Stack<int[]>();
        stk.Push(new int[] { 0, -1, 0 });
        while (stk.Count > 0) {
            int[] cur = stk.Pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 压入离开标记 state=1 后再压入子节点，模拟后序遍历
                stk.Push(new int[] { i, fa, 1 });
                foreach (int j in g[i]) {
                    if (j != fa) {
                        stk.Push(new int[] { j, i, 0 });
                    }
                }
            } else {
                int cnt = 1;
                long score = 1;
                foreach (int j in g[i]) {
                    if (j != fa) {
                        // 回溯离开时读取孩子子树大小 sz[j] 计算当前节点分数
                        int t = sz[j];
                        cnt += t;
                        score *= t;
                    }
                }
                // 若上方有剩余节点则乘上 n - cnt，并更新最高分记录
                if (n - cnt > 0) {
                    score *= n - cnt;
                }
                if (mx < score) {
                    mx = score;
                    ans = 1;
                } else if (mx == score) {
                    ++ans;
                }
                sz[i] = cnt;
            }
        }
        return ans;
    }
}
