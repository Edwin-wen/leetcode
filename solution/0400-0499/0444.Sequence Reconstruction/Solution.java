// clang-format off
// ============================================================================
// 444. 序列重建 - 方法一：拓扑排序
//
// 【算法思路】
// 将每个子序列 seq 中的相邻元素对 (a, b) 视为有向边 a -> b，据此构造邻接表并统计每个节点的入度。
// 由于 nums 是 [1, n] 的排列且所有 seq 均为其子序列，若存在唯一最短超序列，则整个拓扑排序过程中队列长度必须始终恰好为 1。
// 每轮取出队头节点并减少其后继入度；一旦某时刻队列长度不为 1（同时出现多个入度为 0 的节点或无起点），循环终止；最终若队列为空说明所有节点按唯一顺序出队。
//
// 【图示推演】
// 例 1: nums = [1, 2, 3], sequences = [[1, 2], [1, 3]]
// 建图: 1 -> 2, 1 -> 3; 入度: indeg = [0, 1, 1]
// 初始队列 q = [1] (len=1) -> 弹出 1，2 和 3 入度降为 0 -> q = [2, 3] (len=2 != 1)
// 循环停止时 q 非空，说明 2 和 3 顺序不唯一，返回 false。
// 例 2: sequences = [[1, 2], [1, 3], [2, 3]] -> q 依次为 [1] -> [2] -> [3] -> []，返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为排列长度，m 为所有子序列中的相邻边数总和。
// 空间复杂度：O(n + m)，用于存储邻接表、入度数组及拓扑排序队列。
// ============================================================================
// clang-format on

class Solution {
    public boolean sequenceReconstruction(int[] nums, List<List<Integer>> sequences) {
        int n = nums.length;
        int[] indeg = new int[n];
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var seq : sequences) {
            for (int i = 1; i < seq.size(); ++i) {
                // 根据子序列中的相邻前后关系建立有向边并统计入度
                int a = seq.get(i - 1) - 1, b = seq.get(i) - 1;
                g[a].add(b);
                ++indeg[b];
            }
        }
        Deque<Integer> q = new ArrayDeque<>();
        // 将所有入度为 0 的节点加入队列
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        // 每一步必须只有唯一一个入度为 0 的节点才能保证超序列唯一
        while (q.size() == 1) {
            int i = q.poll();
            for (int j : g[i]) {
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        // 若最终队列为空，说明全部节点均按唯一顺序完成拓扑排序
        return q.isEmpty();
    }
}