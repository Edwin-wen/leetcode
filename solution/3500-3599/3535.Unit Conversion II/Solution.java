// clang-format off
// ============================================================================
// 3535. 单位转换 II - 方法一：DFS + 模逆元
// 【题目描述】
// 有 n 种单位，编号从 0 到 n - 1。
//
// 给定一个二维整数数组 conversions，长度为 n - 1，其中 conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i] ，表示一个 sourceUnit_i 类型的单位等于 conversionFactor_i 个 targetUnit_i 类型的单位。
//
// 同时给定一个长度为 q 的 2 维整数数组 queries，其中 queries[i] = [unitA_i, unitB_i]。
//
// 返回一个长度为 q 的数组 answer，其中 answer[i] 表示多少个 unitB_i 类型的单位等于 1 个 unitA_i 类型的单位，并且当 p 和 q 互质的时候可以表示为 p/q。以 pq^-1 返回每个 answer[i] 对 10^9 + 7 取模 的值，其中 q^-1 表示 q 模 10^9 + 7 的乘法逆元。
//
// 示例 1：
//
// 输入：conversions = [[0,1,2],[0,2,6]], queries = [[1,2],[1,0]]
//
// 输出：[3,500000004]
//
// 解释：
//
// - 在第一次查询中，我们可以反向使用 conversions[0]，然后使用 conversions[1] 将单位 1 转换为 3 个单位的类型 2。
//
// - 在第二次查询中，我们可以反向使用 conversions[0] 将单位 1 转换为 1/2 个单位的类型 0。我们返回 500000004 因为它是 2 的乘法逆元。
//
// [图示见题面]
//
// 示例 2：
//
// 输入：conversions = [[0,1,2],[0,2,6],[0,3,8],[2,4,2],[2,5,4],[3,6,3]], queries = [[1,2],[0,4],[6,5],[4,6],[6,1]]
//
// 输出：[3,12,1,2,83333334]
//
// 解释：
//
// - 在第一次查询中，我们可以反向使用 conversions[0]，然后使用 conversions[1] 将单位 1 转换为 3 个单位的类型 2。
//
// - 在第二次查询中，我们可以使用 conversions[1]，然后使用 conversions[3] 将单位 0 转换为 12 个单位的类型 4。
//
// - 在第三次查询中，我们可以使用 conversions[5]，反向使用 conversions[2]，conversions[1]，然后使用 conversions[4] 将单位 6 转换为 1 个单位的类型 5。
//
// - 在第四次查询中，我们可以反向使用 conversions[3]，反向使用 conversions[1]，conversions[2]，然后使用 conversions[5] 将单位 4 转换为 2 个单位的类型 6。
//
// - 在第五次查询中，我们可以反向使用 conversions[5]，反向使用 conversions[2]，然后使用 conversions[0] 将单位 6 转换为 1/12 个单位的类型 1。我们返回 83333334 因为它是 12 的乘法逆元。
//
// [图示见题面]
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - conversions.length == n - 1
//
// - 0 <= sourceUnit_i, targetUnit_i < n
//
// - 1 <= conversionFactor_i <= 10^9
//
// - 1 <= q <= 10^5
//
// - queries.length == q
//
// - 0 <= unitA_i, unitB_i < n
//
// - 保证 0 单位可以通过正向或反向转换的组合唯一地转换为任何其他单位。
//
// 【算法思路】
// 转换关系构成一棵以 0 为根的有向树。先从根节点 0 出发 DFS 累乘边权，求出 res[i] 表示 1 个单位 0 等于多少个单位 i（对 MOD = 10^9 + 7 取模）。
// 对于任意查询 (unitA, unitB)，1 个 unitA 等于 res[unitB] / res[unitA] 个 unitB。
// 由于 MOD = 10^9 + 7 是质数，根据费马小定理，res[unitA] 的乘法逆元为 res[unitA]^(MOD - 2) % MOD，用快速幂计算即可。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]], queries = [[1, 2], [1, 0]] 为例：
// 1. DFS 求基准转换值：res[0] = 1, res[1] = 2, res[2] = 6
// 2. 查询 [1, 2]：res[2] * inv(res[1]) = 6 * 2^(-1) ≡ 3 (mod 10^9+7)
// 3. 查询 [1, 0]：res[0] * inv(res[1]) = 1 * 2^(-1) ≡ 500000004 (mod 10^9+7)
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，DFS 遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，用于存储邻接表、res 数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;
    private List<int[]>[] g;
    private int[] res;

    public int[] queryConversions(int[][] conversions, int[][] queries) {
        int n = conversions.length + 1;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : conversions) {
            g[e[0]].add(new int[] {e[1], e[2]});
        }

        res = new int[n];
        dfs(0, 1);

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i][0], y = queries[i][1];
            // 查询 (x, y) 答案为 res[y] * inv(res[x]) % mod
            ans[i] = (int) ((long) res[y] * qpow(res[x], mod - 2) % mod);
        }
        return ans;
    }

    private void dfs(int s, long mul) {
        res[s] = (int) mul;
        for (var e : g[s]) {
            // DFS 遍历有向树，累乘边权求各单位基准值
            dfs(e[0], mul * e[1] % mod);
        }
    }

    // 快速幂求模逆元
    private long qpow(long x, int n) {
        long res = 1;
        while (n > 0) {
            if ((n & 1) == 1) {
                res = res * x % mod;
            }
            x = x * x % mod;
            n >>= 1;
        }
        return res;
    }
}
