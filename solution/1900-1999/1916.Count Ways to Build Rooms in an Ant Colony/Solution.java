// clang-format off
// ============================================================================
// 1916. 统计为蚁群构筑房间的不同顺序 - 方法一：树形 DFS + 组合数学
//
// 【算法思路】
// 构筑顺序等价于以 0 为根的有根树的拓扑序数目，根节点必须最先构筑，各子树内部顺序相互独立。
// 合并已有的大小为 merged 的子树序列与大小为 cn 的新子树序列时，只需在 merged + cn 个位置中选出 cn 个位置放置新子树节点，方案数乘以组合数 C(merged + cn, cn)。
// 预处理阶乘及其逆元后，通过后序 DFS 返回每个节点的子树大小，并在合并子节点时累乘组合数取模。
//
// 【图示推演】
// 以 prevRoom = [-1, 0, 0, 1, 2] 为例，树结构为：
//       0
//     ╱   ╲
//    1     2
//    |     |
//    3     4
// 节点 1、2 的子树大小均为 2（各 1 种顺序）；在节点 0 合并两棵大小为 2 的子树：
// merged=2 与 cn=2 合并，ans *= C(2+2, 2) = 6，最终返回 6。
//
// 【复杂度分析】
// 时间复杂度：O(n)，预处理阶乘与逆元以及 DFS 遍历整棵树均为线性时间。
// 空间复杂度：O(n)，用于存储邻接表、阶乘/逆元数组及 DFS 递归栈。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = 1_000_000_007;
    private List<Integer>[] g;
    private long[] fact;
    private long[] invFact;
    private long ans = 1;

    public int waysToBuildRooms(int[] prevRoom) {
        int n = prevRoom.length;
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[prevRoom[i]].add(i);
        }
        fact = new long[n + 1];
        invFact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; ++i) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        // 利用费马小定理求 n! 的模逆元，再倒推所有阶乘逆元
        invFact[n] = qpow(fact[n], MOD - 2);
        for (int i = n; i > 0; --i) {
            invFact[i - 1] = invFact[i] * i % MOD;
        }
        dfs(0);
        return (int) ans;
    }

    private int dfs(int u) {
        int merged = 0;
        for (int v : g[u]) {
            // 递归计算子结点 v 的子树大小
            int cn = dfs(v);
            if (merged != 0) {
                // 交错合并两棵子树的构筑顺序，方案数乘以 C(merged + cn, cn)
                ans = ans * comb(merged + cn, cn) % MOD;
            }
            merged += cn;
        }
        return merged + 1;
    }

    private long comb(int n, int k) {
        // O(1) 计算组合数 C(n, k) mod MOD
        return fact[n] * invFact[k] % MOD * invFact[n - k] % MOD;
    }

    private long qpow(long a, long n) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % MOD;
            }
            a = a * a % MOD;
        }
        return ans;
    }
}
