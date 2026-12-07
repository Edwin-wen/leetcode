// clang-format off
// ============================================================================
// 886. 可能的二分法 - 方法三：显式栈迭代染色
//
// 【题目描述】
// 给定一组 n 人（编号为 1, 2, ..., n）， 我们想把每个人分进任意大小的两组。每个人都可能不喜欢其他人，那么他们不应该属于同一组。
//
// 给定整数 n 和数组 dislikes ，其中 dislikes[i] = [a_i, b_i] ，表示不允许将编号为 a_i 和 b_i的人归入同一组。当可以用这种方法将所有人分进两组时，返回 true；否则返回 false。
//
// 示例 1：
//
// 输入：n = 4, dislikes = [[1,2],[1,3],[2,4]]
// 输出：true
// 解释：group1 [1,4], group2 [2,3]
//
// 示例 2：
//
// 输入：n = 3, dislikes = [[1,2],[1,3],[2,3]]
// 输出：false
//
// 示例 3：
//
// 输入：n = 5, dislikes = [[1,2],[2,3],[3,4],[4,5],[1,5]]
// 输出：false
//
// 提示：
//
// - 1 <= n <= 2000
//
// - 0 <= dislikes.length <= 10^4
//
// - dislikes[i].length == 2
//
// - 1 <= dislikes[i][j] <= n
//
// - a_i < b_i
//
// - dislikes 中每一组都 不同
//
// 【算法思路】
// 核心二分图染色逻辑与方法一完全一致，但使用显式栈（迭代 DFS）替代递归调用，避免当嫌恶关系形成长链时触发递归深度上限（如 Python 默认递归栈限制）。
// 遍历所有节点，遇到未染色节点 start 则染为 1 并入栈；每次弹出节点 i，检查其所有邻居 j：若与 i 同色则返回 false，若未染色则染为 3 - color[i] 并压栈。
//
// 【图示推演】
// 示例：n = 4, dislikes = [[1, 2], [1, 3], [2, 4]]（转为 0-based）
// start=0: color[0]=1, stk=[0]
// 弹 0: 邻居 1, 2 染 2, stk=[1, 2]
// 弹 2: 邻居 0(色1!=2), stk=[1]
// 弹 1: 邻居 0(色1!=2), 邻居 3 染 1, stk=[3]
// 弹 3: 邻居 1(色2!=1), 栈空 -> 无冲突返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，每个节点与每条边均访问常数次。
// - 空间复杂度：O(n + m)，邻接表、颜色数组与显式栈空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : dislikes) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].add(b);
            g[b].add(a);
        }
        int[] color = new int[n];
        for (int start = 0; start < n; ++start) {
            if (color[start] != 0) {
                continue;
            }
            color[start] = 1;
            // 使用 ArrayDeque 作为显式栈执行迭代 DFS 染色
            Deque<Integer> stk = new ArrayDeque<>();
            stk.push(start);
            while (!stk.isEmpty()) {
                int i = stk.pop();
                for (int j : g[i]) {
                    // 邻居同色则二分失败
                    if (color[j] == color[i]) {
                        return false;
                    }
                    if (color[j] == 0) {
                        // 将未染色邻居染为相反颜色并入栈
                        color[j] = 3 - color[i];
                        stk.push(j);
                    }
                }
            }
        }
        return true;
    }
}
