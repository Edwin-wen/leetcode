// ============================================================================
// 2338. 统计理想数组的数目 - 方法一：动态规划 + 组合计数（隔板法）
// 【算法思路】
// 理想数组中相邻两项满足整除关系；若去掉连续重复项，得到一条严格倍增的整除链，由于 maxValue <= 10^4 < 2^14，链长 j 至多为 14（取上限 15）。
// 定义 f[i][j] 表示以 i 结尾、包含 j 个不同元素的严格整除链数目：初值 f[i][1] = 1，枚举倍数 k >= 2 转移 f[k*i][j+1] += f[i][j]。
// 将一条含 j 个不同元素的链扩展为长度为 n 的理想数组，等价于在 n-1 个间隔中选 j-1 个切分点（隔板法），方案数为 C(n-1, j-1)；预处理组合数表 c 后累加 f[i][j] * c[n-1][j-1] 取模。
// 【图示推演】
// n = 2, maxValue = 5:
// 链长 j=1: f[1..5][1] = 1，各乘 C(1, 0)=1 -> 贡献 5 (如 [1,1]..[5,5])
// 链长 j=2: 1->2,3,4,5 (4条), 2->4 (1条)，共 5 条，各乘 C(1, 1)=1 -> 贡献 5
// 总计 = 5 + 5 = 10
// 【复杂度分析】
// 时间复杂度：O((n + M log M) * log M)，M = maxValue，调和级数枚举倍数为 O(M log M)。
// 空间复杂度：O((n + M) * log M)，组合数表 c 与 DP 表 f 各占 16 列。
// ============================================================================

function idealArrays(n: number, maxValue: number): number {
    const mod = 1e9 + 7;

    const c: number[][] = Array.from({ length: n }, () => Array(16).fill(0));
    for (let i = 0; i < n; i++) {
        for (let j = 0; j <= i && j < 16; j++) {
            if (j === 0) {
                c[i][j] = 1;
            } else {
                // 递推预处理组合数表 C(i, j)
                c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % mod;
            }
        }
    }

    const f: number[][] = Array.from({ length: maxValue + 1 }, () => Array(16).fill(0));
    for (let i = 1; i <= maxValue; i++) {
        f[i][1] = 1;
    }

    for (let j = 1; j < 15; j++) {
        for (let i = 1; i <= maxValue; i++) {
            for (let k = 2; k * i <= maxValue; k++) {
                // 枚举倍数 k*i 转移长度 j+1 的严格整除链数目
                f[k * i][j + 1] = (f[k * i][j + 1] + f[i][j]) % mod;
            }
        }
    }

    let ans = 0;
    for (let i = 1; i <= maxValue; i++) {
        for (let j = 1; j < 16; j++) {
            // 乘以隔板法组合数 C(n-1, j-1) 并累加取模
            ans = (ans + f[i][j] * c[n - 1][j - 1]) % mod;
        }
    }

    return ans;
}
