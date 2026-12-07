// clang-format off
// ============================================================================
// 1376. 通知所有员工所需的时间 - 方法二：显式栈
// 【题目描述】
// 公司里有 n 名员工，每个员工的 ID 都是独一无二的，编号从 0 到 n - 1。公司的总负责人通过 headID 进行标识。
//
// 在 manager 数组中，每个员工都有一个直属负责人，其中 manager[i] 是第 i 名员工的直属负责人。对于总负责人，manager[headID] = -1。题目保证从属关系可以用树结构显示。
//
// 公司总负责人想要向公司所有员工通告一条紧急消息。他将会首先通知他的直属下属们，然后由这些下属通知他们的下属，直到所有的员工都得知这条紧急消息。
//
// 第 i 名员工需要 informTime[i] 分钟来通知它的所有直属下属（也就是说在 informTime[i] 分钟后，他的所有直属下属都可以开始传播这一消息）。
//
// 返回通知所有员工这一紧急消息所需要的 分钟数 。
//
// 示例 1：
//
// 输入：n = 1, headID = 0, manager = [-1], informTime = [0]
// 输出：0
// 解释：公司总负责人是该公司的唯一一名员工。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, headID = 2, manager = [2,2,-1,2,2,2], informTime = [0,0,1,0,0,0]
// 输出：1
// 解释：id = 2 的员工是公司的总负责人，也是其他所有员工的直属负责人，他需要 1 分钟来通知所有员工。
// 上图显示了公司员工的树结构。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 0 <= headID < n
//
// - manager.length == n
//
// - 0 <= manager[i] < n
//
// - manager[headID] == -1
//
// - informTime.length == n
//
// - 0 <= informTime[i] <= 1000
//
// - 如果员工 i 没有下属，informTime[i] == 0 。
//
// - 题目 保证 所有员工都可以收到通知。
//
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
// clang-format on

class Solution {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            if (manager[i] >= 0) {
                // 构建上司到下属的邻接表
                g[manager[i]].add(i);
            }
        }
        int[] time = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {headID, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], state = cur[1];
            // 首次访问压入状态 1 并展开下属节点
            if (state == 0) {
                stk.push(new int[] {i, 1});
                for (int j : g[i]) {
                    stk.push(new int[] {j, 0});
                }
            } else {
                int ans = 0;
                for (int j : g[i]) {
                    // 后序阶段汇总最大通知耗时
                    ans = Math.max(ans, time[j] + informTime[i]);
                }
                time[i] = ans;
            }
        }
        return time[headID];
    }
}
