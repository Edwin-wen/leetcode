// clang-format off
// ============================================================================
// 1659. 最大化网格幸福感 - 方法一：三进制状态压缩 + 记忆化搜索
//
// 【算法思路】
// 每格有 3 种状态：0 空置、1 内向、2 外向，因此一行可用长度 n 的三进制数表示（共 3^n <= 243 种）。
// 先预处理每种行状态 cur 的行内幸福感 f[cur]、消耗的内向/外向人数 ix[cur]/ex[cur]，以及任意两相邻行之间的贡献 g[pre][cur]。
// 定义记忆化搜索 dfs(i, pre, ic, ec) 表示第 i 行起、上一行状态为 pre、剩余 ic 个内向和 ec 个外向时的最大幸福感。
//
// 【图示推演】
//   相邻两格修正矩阵 h[x][y]（双方合计）：
//     (内, 内) -> -30-30 = -60
//     (内, 外) -> -30+20 = -10
//     (外, 外) -> +20+20 = +40
//   状态转移：dfs(i, pre, ic, ec) = max(f[cur] + g[pre][cur] + dfs(i+1, cur, ic-ix[cur], ec-ex[cur]))
//
// 【复杂度分析】
// 时间复杂度：O(m * 3^(2n) * ic * ec)，预处理 g 为 O(n * 3^(2n))，搜索每个状态枚举 3^n 种当前行。
// 空间复杂度：O(m * 3^n * ic * ec + 3^(2n))，记忆化数组与行间贡献表空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        int mx = pow(3, n);
        int f[mx];
        int g[mx][mx];
        int bits[mx][n];
        int ix[mx];
        int ex[mx];
        int memo[m][mx][introvertsCount + 1][extrovertsCount + 1];
        // 相邻两格的双向幸福感修正矩阵：内内-60，内外-10，外外+40
        int h[3][3] = {{0, 0, 0}, {0, -60, -10}, {0, -10, 40}};
        memset(f, 0, sizeof(f));
        memset(g, 0, sizeof(g));
        memset(bits, 0, sizeof(bits));
        memset(ix, 0, sizeof(ix));
        memset(ex, 0, sizeof(ex));
        memset(memo, -1, sizeof(memo));
        for (int i = 0; i < mx; ++i) {
            int mask = i;
            for (int j = 0; j < n; ++j) {
                // 拆解三进制行状态，统计行内幸福感 f 与人数消耗 ix/ex
                int x = mask % 3;
                mask /= 3;
                bits[i][j] = x;
                if (x == 1) {
                    ix[i]++;
                    f[i] += 120;
                } else if (x == 2) {
                    ex[i]++;
                    f[i] += 40;
                }
                if (j) {
                    f[i] += h[x][bits[i][j - 1]];
                }
            }
        }
        for (int i = 0; i < mx; ++i) {
            for (int j = 0; j < mx; ++j) {
                for (int k = 0; k < n; ++k) {
                    // 预处理相邻两行状态 i 与 j 之间的纵向幸福感贡献 g[i][j]
                    g[i][j] += h[bits[i][k]][bits[j][k]];
                }
            }
        }
        function<int(int, int, int, int)> dfs = [&](int i, int pre, int ic, int ec) {
            if (i == m || (ic == 0 && ec == 0)) {
                return 0;
            }
            if (memo[i][pre][ic][ec] != -1) {
                return memo[i][pre][ic][ec];
            }
            int ans = 0;
            for (int cur = 0; cur < mx; ++cur) {
                if (ix[cur] <= ic && ex[cur] <= ec) {
                    // 枚举当前行状态 cur，累加行内、行间贡献并递归下一行
                    ans = max(ans, f[cur] + g[pre][cur] + dfs(i + 1, cur, ic - ix[cur], ec - ex[cur]));
                }
            }
            return memo[i][pre][ic][ec] = ans;
        };
        return dfs(0, 0, introvertsCount, extrovertsCount);
    }
};