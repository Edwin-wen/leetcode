// clang-format off
// ============================================================================
// 2392. 给定条件下构造矩阵 - 方法一：拓扑排序
// 【算法思路】
// 行约束与列约束相互独立：每个条件 [a, b] 可视为有向边 a -> b，表示数字 a 必须排在数字 b 之前。
// 分别对 rowConditions 和 colConditions 进行 Kahn 拓扑排序，得到长度为 k 的合法行序列 row 与列序列 col；若任一拓扑序列长度不足 k（存在环），则无解返回空矩阵；否则将每个数字 v 填入其对应的 (行号, 列号) 位置。
// 【图示推演】
// 以 k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]] 为例：
//   行拓扑排序：3 -> 1 -> 2  (行号：3在第0行, 1在第1行, 2在第2行)
//   列拓扑排序：3 -> 2 -> 1  (列号：3在第0列, 2在第1列, 1在第2列)
//   构造 3x3 矩阵：ans[0][0]=3, ans[1][2]=1, ans[2][1]=2
// 【复杂度分析】
// 时间复杂度：O(k^2 + n + m)，拓扑排序耗时 O(k + n + m)，构造 k x k 矩阵耗时 O(k^2)。
// 空间复杂度：O(k + n + m)（不含返回矩阵），用于存储邻接表、入度数组与队列。
// ============================================================================
// clang-format on

class Solution {
    private int k;

    public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
        this.k = k;
        // 分别求行方向与列方向的拓扑排序序列
        List<Integer> row = f(rowConditions);
        List<Integer> col = f(colConditions);
        if (row == null || col == null) {
            return new int[0][0];
        }
        int[][] ans = new int[k][k];
        int[] m = new int[k + 1];
        for (int i = 0; i < k; ++i) {
            // 记录每个数字对应的列下标
            m[col.get(i)] = i;
        }
        for (int i = 0; i < k; ++i) {
            // 将数字填入其行号与列号交汇处
            ans[i][m[row.get(i)]] = row.get(i);
        }
        return ans;
    }

    private List<Integer> f(int[][] cond) {
        List<Integer>[] g = new List[k + 1];
        Arrays.setAll(g, key -> new ArrayList<>());
        int[] indeg = new int[k + 1];
        for (var e : cond) {
            int a = e[0], b = e[1];
            // 建有向边 a -> b 并更新入度
            g[a].add(b);
            ++indeg[b];
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 1; i < indeg.length; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        List<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            for (int n = q.size(); n > 0; --n) {
                int i = q.pollFirst();
                res.add(i);
                for (int j : g[i]) {
                    // 入度减为 0 的节点加入拓扑队列
                    if (--indeg[j] == 0) {
                        q.offer(j);
                    }
                }
            }
        }
        return res.size() == k ? res : null;
    }
}