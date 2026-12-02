// clang-format off
// ============================================================================
// 2059. 转化数字的最小运算数 - 方法一：BFS
// 【算法思路】
// 只有落在 [0, 1000] 内的数字才能继续执行运算，因此有效中间状态至多 1001 个。求从 start 到 goal 的最少操作数即无权图最短路问题，使用 BFS 求解。
// 队列存储 (当前值 x, 步数 step)，每次对 nums 中每个元素尝试加、减、异或三种运算得到 nx：若 nx == goal 立即返回 step + 1；若 nx 在 [0, 1000] 内且未访问过则标记并入队。
// 【图示推演】
// 示例：nums = [3, 5, 7], start = 0, goal = -4
//   第 0 步：队列 [(0, 0)]
//   第 1 步：0+3=3, 0+5=5, 0+7=7 等合法态入队（0-7=-7 越界且 != -4，不入队）
//   第 2 步：从 3 扩展 3-7 = -4 == goal -> 立即返回 2。
// 【复杂度分析】
// 时间复杂度：O(M * n)，其中 M = 1001 为有效状态数，n 为 nums 长度。
// 空间复杂度：O(M)，用于存储访问数组与 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {
        IntBinaryOperator op1 = (x, y) -> x + y;
        IntBinaryOperator op2 = (x, y) -> x - y;
        IntBinaryOperator op3 = (x, y) -> x ^ y;
        IntBinaryOperator[] ops = {op1, op2, op3};
        boolean[] vis = new boolean[1001];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[] {start, 0});
        while (!queue.isEmpty()) {
            int[] p = queue.poll();
            int x = p[0], step = p[1];
            for (int num : nums) {
                for (IntBinaryOperator op : ops) {
                    // 计算当前状态经过三种运算后的后继值 nx
                    int nx = op.applyAsInt(x, num);
                    // 优先检查是否达到 goal（最后一步可越界）
                    if (nx == goal) {
                        return step + 1;
                    }
                    // 仅将 [0, 1000] 内未访问的状态加入队列
                    if (nx >= 0 && nx <= 1000 && !vis[nx]) {
                        queue.offer(new int[] {nx, step + 1});
                        vis[nx] = true;
                    }
                }
            }
        }
        return -1;
    }
}