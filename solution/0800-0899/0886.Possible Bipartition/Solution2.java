// clang-format off
// ============================================================================
// 886. 可能的二分法 - 方法二：并查集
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
// 根据二分图的性质：对于任意一个人 i，他不喜欢的所有人 g[i] 必须分在同一组（彼此在同一个并查集集合中），且不能与 i 自己在同一集合中。
// 遍历每个人 i 及其所有讨厌的对象 j：若 find(i) == find(j)，说明两人被迫同组产生冲突，返回 false；否则将 j 与 g[i][0] 合并到同一集合。全部检查无冲突则返回 true。
//
// 【图示推演】
// 示例：n = 3, dislikes = [[1, 2], [1, 3], [2, 3]]（下标转为 0, 1, 2）
// i=0: g[0]=[1, 2] -> 合并 1 和 2（集合 {0}, {1, 2}）
// i=1: g[1]=[0, 2] -> 检查 j=2 时 find(1) == find(2) 冲突！
// 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n + m * alpha(n))，其中 alpha 为反阿克曼函数，近似常数。
// - 空间复杂度：O(n + m)，邻接表与并查集父指针数组。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean possibleBipartition(int n, int[][] dislikes) {
        p = new int[n];
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        for (var e : dislikes) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].add(b);
            g[b].add(a);
        }
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                // 若 i 与讨厌对象 j 属于同一集合则产生冲突
                if (find(i) == find(j)) {
                    return false;
                }
                // 将 i 讨厌的所有对象合并到同一集合中
                p[find(j)] = find(g[i].get(0));
            }
        }
        return true;
    }

    private int find(int x) {
        if (p[x] != x) {
            // 并查集路径压缩
            p[x] = find(p[x]);
        }
        return p[x];
    }
}