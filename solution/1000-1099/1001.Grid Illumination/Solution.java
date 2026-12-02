// clang-format off
// ============================================================================
// 1001. 网格照明 - 方法一：哈希表
// 【算法思路】
// 网格边长 n 可达 10^9，不能直接开二维数组。一盏位于 (i, j) 的灯照亮行 i、列 j、主对角线 i - j 和副对角线 i + j，因此用集合 s 去重记录亮灯坐标，并用四张哈希表分别统计这四条直线上的亮灯数量。
// 每次查询 (i, j) 时，只要其所在四条直线中任意一条的灯数大于 0 即被照亮；随后遍历 (i, j) 及其周围 8 个邻格，若存在亮灯则从集合移除并将对应四条直线的计数各减 1。
// 【图示推演】
// 示例：n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
//   初始：row={0:1,4:1}, col={0:1,4:1}, diag1={0:2}, diag2={0:1,8:1}
//   查询 (1,1)：diag1[0]=2 > 0 -> ans[0]=1；关闭九宫格内的 (0,0)，diag1[0] 变为 1
//   查询 (1,0)：四条线计数均为 0 -> ans[1]=0 -> 返回 [1, 0]
// 【复杂度分析】
// 时间复杂度：O(m + q)，其中 m、q 分别为 lamps 和 queries 长度。空间复杂度：O(m)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {
        this.n = n;
        Set<Long> s = new HashSet<>();
        Map<Integer, Integer> row = new HashMap<>();
        Map<Integer, Integer> col = new HashMap<>();
        Map<Integer, Integer> diag1 = new HashMap<>();
        Map<Integer, Integer> diag2 = new HashMap<>();
        for (var lamp : lamps) {
            int i = lamp[0], j = lamp[1];
            // 去重插入灯坐标，并更新行、列、对角线计数
            if (s.add(f(i, j))) {
                merge(row, i, 1);
                merge(col, j, 1);
                merge(diag1, i - j, 1);
                merge(diag2, i + j, 1);
            }
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int k = 0; k < m; ++k) {
            int i = queries[k][0], j = queries[k][1];
            // 检查查询点所在四条直线是否有亮灯
            if (exist(row, i) || exist(col, j) || exist(diag1, i - j) || exist(diag2, i + j)) {
                ans[k] = 1;
            }
            for (int x = i - 1; x <= i + 1; ++x) {
                for (int y = j - 1; y <= j + 1; ++y) {
                    if (x < 0 || x >= n || y < 0 || y >= n || !s.contains(f(x, y))) {
                        continue;
                    }
                    // 熄灭 3x3 范围内的亮灯并同步递减对应直线计数
                    s.remove(f(x, y));
                    merge(row, x, -1);
                    merge(col, y, -1);
                    merge(diag1, x - y, -1);
                    merge(diag2, x + y, -1);
                }
            }
        }
        return ans;
    }

    private void merge(Map<Integer, Integer> cnt, int x, int d) {
        if (cnt.merge(x, d, Integer::sum) == 0) {
            cnt.remove(x);
        }
    }

    private boolean exist(Map<Integer, Integer> cnt, int x) {
        return cnt.getOrDefault(x, 0) > 0;
    }

    private long f(long i, long j) {
        return i * n + j;
    }
}