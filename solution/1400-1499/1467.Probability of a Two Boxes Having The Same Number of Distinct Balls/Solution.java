// clang-format off
// ============================================================================
// 1467. 两个盒子中球的颜色数相同的概率 - 方法一：记忆化搜索 + 组合数学
// 【算法思路】
// 将 2n 个球均分到两个盒子共有 C(2n, n) 种等概率分法。按颜色依次枚举放入第一个盒子的球数 x，则该颜色的组合贡献为 C(balls[i], x)。
// 定义 dfs(i, j, diff) 为处理到第 i 种颜色、第一盒还需放 j 个球、两盒颜色种数差为 diff 时的合法方案数；全放第一盒 diff+1，全放第二盒 diff-1，两边都有则 diff 不变，最后除以 C(2n, n)。
// 【图示推演】
// balls = [1, 1], n = 1, 总方案 C(2, 1) = 2
// 颜色 0(1个): 放第一盒(x=1, y=+1) -> dfs(1, 0, +1)*C(1,1); 放第二盒(x=0, y=-1) -> dfs(1, 1, -1)*C(1,0)
// 颜色 1(1个): 分别补齐另一盒使 j=0 且 diff=0，各贡献 1 种方案
// 合法方案共 2 种，概率 = 2 / 2 = 1.0
// 【复杂度分析】
// 时间复杂度：O(n * k^2 * max(balls))，空间复杂度：O(n * k^2)，其中 k 为颜色种数。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private long[][] c;
    private int[] balls;
    private Map<List<Integer>, Long> f = new HashMap<>();

    public double getProbability(int[] balls) {
        int mx = 0;
        for (int x : balls) {
            n += x;
            mx = Math.max(mx, x);
        }
        n >>= 1;
        this.balls = balls;
        int m = Math.max(mx, n << 1);
        c = new long[m + 1][m + 1];
        for (int i = 0; i <= m; ++i) {
            c[i][0] = 1;
            for (int j = 1; j <= i; ++j) {
                // 杨辉三角预处理组合数 C(i, j)
                c[i][j] = c[i - 1][j - 1] + c[i - 1][j];
            }
        }
        return dfs(0, n, 0) * 1.0 / c[n << 1][n];
    }

    private long dfs(int i, int j, int diff) {
        if (i >= balls.length) {
            return j == 0 && diff == 0 ? 1 : 0;
        }
        if (j < 0) {
            return 0;
        }
        List<Integer> key = List.of(i, j, diff);
        if (f.containsKey(key)) {
            return f.get(key);
        }
        long ans = 0;
        for (int x = 0; x <= balls[i]; ++x) {
            // 计算当前颜色分配对两盒颜色种数差的影响 y
            int y = x == balls[i] ? 1 : (x == 0 ? -1 : 0);
            // 累加子问题方案数与组合数 C(balls[i], x) 的乘积
            ans += dfs(i + 1, j - x, diff + y) * c[balls[i]][x];
        }
        f.put(key, ans);
        return ans;
    }
}