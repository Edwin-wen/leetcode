// clang-format off
// ============================================================================
// 797. 所有可能的路径 - 方法一：广度优先搜索（BFS）
// 【算法思路】
// 题目保证输入是有向无环图（DAG），因此无需维护 visited 集合去重，也不会出现死循环。
// 使用队列存储从起点 0 出发的当前完整路径，初始队列中仅包含 [0]。
// 每次从队头取出一条路径 path，考察其末尾节点 u：若 u == n - 1 则将 path 加入答案；否则枚举 u 的所有后继 v，构造新路径 path + [v] 入队。
// 【图示推演】
// 以 graph = [[1,2], [3], [3], []] 为例：
//   初始队列: [[0]]
//   弹出 [0] -> 扩展后继 1,2 -> 队列: [[0,1], [0,2]]
//   弹出 [0,1] -> 扩展 3 -> [0,1,3] 入队；弹出 [0,2] -> 扩展 3 -> [0,2,3] 入队
//   依次弹出 [0,1,3] 和 [0,2,3] 均到达终点 3，收集为答案。
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，n 个节点的 DAG 最多有 2^(n-2) 条路径，每条路径长度至多为 n。
// 空间复杂度：O(n * 2^n)，队列中最多同时存储指数级数量的中间路径。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int n = graph.length;
        Queue<List<Integer>> queue = new ArrayDeque<>();
        // 初始将仅含起点 0 的路径入队
        queue.offer(Arrays.asList(0));
        List<List<Integer>> ans = new ArrayList<>();
        while (!queue.isEmpty()) {
            List<Integer> path = queue.poll();
            int u = path.get(path.size() - 1);
            // 队头路径已到达终点 n-1，直接收入答案
            if (u == n - 1) {
                ans.add(path);
                continue;
            }
            for (int v : graph[u]) {
                // 拷贝当前路径并追加后继节点 v，构造新路径入队
                List<Integer> next = new ArrayList<>(path);
                next.add(v);
                queue.offer(next);
            }
        }
        return ans;
    }
}