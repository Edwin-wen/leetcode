// clang-format off
// ============================================================================
// 3965. 任务完成时间 I - 方法二：显式栈
//
// 【算法思路】
// 当树退化为长链时递归深度可达 10^5，使用显式栈模拟后序遍历可避免栈溢出。
// 栈中保存 (节点, 状态)：状态 0 表示首次访问，若是叶子直接记录 baseTime[i]，否则压入 (i, 1) 再压入所有子节点 (j, 0)；状态 1 表示子节点已全部算完，汇总 earliest 与 latest 计算 fin[i]。
//
// 【图示推演】
// 示例：0(9) -> 1(5) -> 2(3)
// 入栈/出栈模拟后序：
//   弹出 (0,0) -> 压入 (0,1), (1,0)
//   弹出 (1,0) -> 压入 (1,1), (2,0)
//   弹出 (2,0) -> 叶子, fin[2] = 3
//   弹出 (1,1) -> fin[1] = 3 + (3-3+5) = 8
//   弹出 (0,1) -> fin[0] = 8 + (8-8+9) = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多入栈出栈两次。
// - 空间复杂度：O(n)，邻接表、完成时间数组及显式栈共占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public long finishTime(int n, int[][] edges, int[] baseTime) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            g[e[0]].add(e[1]);
        }
        long[] fin = new long[n];
        // 使用显式栈模拟后序遍历，避免深树递归爆栈
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], state = cur[1];
            if (state == 0) {
                if (g[i].isEmpty()) {
                    fin[i] = baseTime[i];
                } else {
                    // 先压入 (i, 1) 作为回溯结算标记，再压入所有子节点
                    stk.push(new int[] {i, 1});
                    for (int j : g[i]) {
                        stk.push(new int[] {j, 0});
                    }
                }
            } else {
                long earliest = Long.MAX_VALUE;
                long latest = Long.MIN_VALUE;
                for (int j : g[i]) {
                    earliest = Math.min(earliest, fin[j]);
                    latest = Math.max(latest, fin[j]);
                }
                // 汇总子节点最早与最晚完成时间，求得当前节点完成时间
                long ownDuration = (latest - earliest) + baseTime[i];
                fin[i] = latest + ownDuration;
            }
        }
        return fin[0];
    }
}
