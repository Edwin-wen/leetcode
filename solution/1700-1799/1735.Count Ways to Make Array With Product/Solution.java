// clang-format off
// ============================================================================
// 1735. 生成乘积数组的方案数 - 方法一：质因数分解 + 隔板法组合计数
//
// 【题目描述】
// 给你一个二维整数数组 queries ，其中 queries[i] = [n_i, k_i] 。第 i 个查询 queries[i] 要求构造长度为 n_i 、每个元素都是正整数的数组，且满足所有元素的乘积为 k_i_ ，请你找出有多少种可行的方案。由于答案可能会很大，方案数需要对 10^9 + 7 取余 。
//
// 请你返回一个整数数组 answer，满足 answer.length == queries.length ，其中 answer[i]是第 i 个查询的结果。
//
// 示例 1：
//
// 输入：queries = [[2,6],[5,1],[73,660]]
// 输出：[4,1,50734910]
// 解释：每个查询之间彼此独立。
// [2,6]：总共有 4 种方案得到长度为 2 且乘积为 6 的数组：[1,6]，[2,3]，[3,2]，[6,1]。
// [5,1]：总共有 1 种方案得到长度为 5 且乘积为 1 的数组：[1,1,1,1,1]。
// [73,660]：总共有 1050734917 种方案得到长度为 73 且乘积为 660 的数组。1050734917 对 10^9 + 7 取余得到 50734910 。
//
// 示例 2 ：
//
// 输入：queries = [[1,1],[2,2],[3,3],[4,4],[5,5]]
// 输出：[1,2,3,10,5]
//
// 提示：
//
// - 1
//
// - 1
//
// 【算法思路】
// 将目标乘积 k 分解质因数 k = p1^x1 * p2^x2 * ... * pm^xm。各质因子的分配相互独立，问题等价于将 xi 个相同的球放入 n 个可为空的盒子中。
// 由隔板法（加 n 个虚拟球），将 x 个相同质因子分配到 n 个位置的方案数为 C(x + n - 1, n - 1)，所有质因子方案数连乘取模即得单个查询答案。
// 全局预处理：利用快速幂（费马小定理）预处理阶乘 f[i] 与阶乘逆元 g[i]，并预处理 1..10000 每个数的质因子指数列表 p[i]，使每次查询可在 O(log k) 内完成。
//
// 【图示推演】
// 例：query = [n=2, k=6]
//   质因数分解：6 = 2^1 * 3^1 -> 指数列表 p[6] = [1, 1]
//   分配质因子 2（x=1 个球入 n=2 个盒）：C(1+2-1, 2-1) = C(2, 1) = 2
//   分配质因子 3（x=1 个球入 n=2 个盒）：C(1+2-1, 2-1) = C(2, 1) = 2
//   总方案数 = 2 * 2 = 4（对应 [1,6], [2,3], [3,2], [6,1]）
//
// 【复杂度分析】
// - 时间复杂度：预处理 O(N * sqrt(N) + N log MOD)，单次查询 O(log k)，其中 N = 10020。
// - 空间复杂度：O(N log N)，用于存储阶乘、逆元数组及各数的质因子指数列表。
// ============================================================================
// clang-format on

class Solution {
    private static final int N = 10020;
    private static final int MOD = (int) 1e9 + 7;
    private static final long[] F = new long[N];
    private static final long[] G = new long[N];
    private static final List<Integer>[] P = new List[N];

    static {
        F[0] = 1;
        G[0] = 1;
        Arrays.setAll(P, k -> new ArrayList<>());
        for (int i = 1; i < N; ++i) {
            F[i] = F[i - 1] * i % MOD;
            // 快速幂求阶乘逆元 G[i]
            G[i] = qmi(F[i], MOD - 2, MOD);
            int x = i;
            for (int j = 2; j <= x / j; ++j) {
                if (x % j == 0) {
                    int cnt = 0;
                    while (x % j == 0) {
                        ++cnt;
                        x /= j;
                    }
                    // 试除法记录 i 的各质因子指数
                    P[i].add(cnt);
                }
            }
            if (x > 1) {
                P[i].add(1);
            }
        }
    }

    public static long qmi(long a, long k, long p) {
        long res = 1;
        while (k != 0) {
            if ((k & 1) == 1) {
                res = res * a % p;
            }
            k >>= 1;
            a = a * a % p;
        }
        return res;
    }

    public static long comb(int n, int k) {
        // O(1) 计算组合数 C(n, k) % MOD
        return (F[n] * G[k] % MOD) * G[n - k] % MOD;
    }

    public int[] waysToFillArray(int[][] queries) {
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int n = queries[i][0], k = queries[i][1];
            long t = 1;
            for (int x : P[k]) {
                // 连乘每个质因子的隔板法分配方案数 C(x+n-1, n-1)
                t = t * comb(x + n - 1, n - 1) % MOD;
            }
            ans[i] = (int) t;
        }
        return ans;
    }
}