// ============================================================================
// 1376. 通知所有员工所需的时间 - 方法二：显式栈
// 【算法思路】
// 为避免 n <= 10^5 的链状树导致递归栈溢出，使用显式栈模拟后序遍历。
// 栈中存 (i, state)：state=0 表示首次访问，先压入 (i, 1) 再压入所有下属 (j, 0)；state=1 表示下属已算完，汇总 time[i] = max(time[j] + informTime[i])。
// 【图示推演】
// 栈初态: [(headID, 0)]
// 展开 (i,0) -> 压入 (i,1) 与所有子员工 (j,0)
// 弹出 (i,1) 时所有子员工 time[j] 已就绪，计算 time[i]，最终返回 time[headID]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工总数。
// ============================================================================

public class Solution {
    public int NumOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        List<int>[] g = new List<int>[n];
        for (int i = 0; i < n; ++i) {
            g[i] = new List<int>();
        }
        for (int i = 0; i < n; ++i) {
            if (manager[i] != -1) {
                // 构建邻接表
                g[manager[i]].Add(i);
            }
        }
        int[] time = new int[n];
        Stack<int[]> stk = new Stack<int[]>();
        stk.Push(new int[] { headID, 0 });
        while (stk.Count > 0) {
            int[] cur = stk.Pop();
            int i = cur[0], state = cur[1];
            // 首次入栈先压回溯状态再压所有下属
            if (state == 0) {
                stk.Push(new int[] { i, 1 });
                foreach (int j in g[i]) {
                    stk.Push(new int[] { j, 0 });
                }
            } else {
                int ans = 0;
                foreach (int j in g[i]) {
                    // 后序汇总当前员工通知完整棵子树的最大耗时
                    ans = Math.Max(ans, time[j] + informTime[i]);
                }
                time[i] = ans;
            }
        }
        return time[headID];
    }
}
