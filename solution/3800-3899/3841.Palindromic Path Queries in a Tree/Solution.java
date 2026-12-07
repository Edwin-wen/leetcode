// clang-format off
// ============================================================================
// 3841. 查询树上回文路径 - 方法一：欧拉序 + 树状数组 + 倍增
//
// 【题目描述】
// 给你一棵包含 n 个节点的无向树，节点编号从 0 到 n - 1。树由一个长度为 n - 1 的二维数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示节点 u_i 和 v_i 之间存在一条无向边。
//
// 另给你一个长度为 n 且由小写英文字母组成的字符串 s，其中 s[i] 表示分配给节点 i 的字符。
//
// 还给你一个字符串数组 queries，其中每个 queries[i] 为以下形式之一：
//
// - "update u_i c"：将节点 u_i 处的字符更改为 c。正式地，更新 s[u_i] = c。
//
// - "query u_i v_i"：判断从 u_i 到 v_i 的 唯一 路径（含两端点）上的字符所组成的字符串，是否可以 重新排列 成一个 回文串。
//
// 返回一个布尔数组 answer，如果第 i 个类型为 "query u_i v_i" 的查询可以重新排列成 回文串 ，则 answer[i] 为 true，否则为 false。
//
// 回文串 是指正读和反读都相同的字符串。
//
// 示例 1：
//
// 输入： n = 3, edges = [[0,1],[1,2]], s = "aac", queries = ["query 0 2","update 1 b","query 0 2"]
//
// 输出： [true,false]
//
// 解释：
//
// - "query 0 2"：路径 0 → 1 → 2 得到的字符串是 "aac"，可以重新排列形成 "aca"，这是一个回文串。因此，answer[0] = true。
//
// - "update 1 b"：将节点 1 更新为 'b'，现在 s = "abc"。
//
// - "query 0 2"：路径上的字符为 "abc"，无法重新排列形成回文串。因此，answer[1] = false。
//
// 因此，answer = [true, false]。
//
// 示例 2：
//
// 输入： n = 4, edges = [[0,1],[0,2],[0,3]], s = "abca", queries = ["query 1 2","update 0 b","query 2 3","update 3 a","query 1 3"]
//
// 输出： [false,false,true]
//
// 解释：
//
// - "query 1 2"：路径 1 → 0 → 2 得到的字符串是 "bac"，无法重新排列形成回文串。因此，answer[0] = false。
//
// - "update 0 b"：将节点 0 更新为 'b'，现在 s = "bbca"。
//
// - "query 2 3"：路径 2 → 0 → 3 得到的字符串是 "cba"，无法重新排列形成回文串。因此，answer[1] = false。
//
// - "update 3 a"：将节点 3 更新为 'a'，s = "bbca"。
//
// - "query 1 3"：路径 1 → 0 → 3 得到的字符串是 "bba"，可以重新排列形成 "bab"，这是一个回文串。因此，answer[2] = true。
//
// 因此，answer = [false, false, true]。
//
// 提示：
//
// - 1 <= n == s.length <= 5 * 10^4
//
// - edges.length == n - 1
//
// - edges[i] = [u_i, v_i]
//
// - 0 <= u_i, v_i <= n - 1
//
// - s 由小写英文字母组成。
//
// - 输入生成的 edges 表示一棵有效的树。
//
// - 1 <= queries.length <= 5 * 10^4
//
// - queries[i] = "update u_i c" 或
//
// - queries[i] = "query u_i v_i"
//
// - 0 <= u_i, v_i <= n - 1
//
// - c 是一个小写英文字母。
//
// 【算法思路】
// 路径字符可重排成回文串，当且仅当路径上各字母出现次数的奇偶位掩码 mask 至多有 1 位为 1，即 (mask & (mask - 1)) == 0。
// 通过 DFS 求出每个节点的进入/离开时间戳 (tin[u], tout[u]) 与倍增祖先表 up：在异或树状数组的 tin[u] 和 tout[u] 两处同时异或 bit[u]，则前缀异或 query(tin[u] + 1) 恰好等于根到 u 的路径掩码 pref(u)（不在该路径上的已离开子树均被异或两次抵消）。
// 更新节点 u 时只需在 tin[u] 和 tout[u] 异或新旧掩码差值 delta；查询路径 (u, v) 时求出 LCA w = lca(u, v)，路径掩码为 pref(u) ^ pref(v) ^ bit[w]，检查是否至多 1 位为 1 即可。
//
// 【图示推演】
// 以树 0('a') - 1('a') - 2('c') 为例：
//   查询 (0, 2): w = lca(0, 2) = 0
//   pref(0) = bit('a'), pref(2) = bit('a')^bit('a')^bit('c') = bit('c')
//   mask = pref(0) ^ pref(2) ^ bit[0] = bit('c') -> mask & (mask-1) == 0 -> true。
//   更新节点 1 为 'b' 后，mask 变为 bit('a')^bit('b')^bit('c') -> 3 位为 1 -> false。
//
// 【复杂度分析】
// - 时间复杂度：O((n + q) log n)，倍增预处理 O(n log n)，每次更新或查询树状数组与 LCA 均为 O(log n)。
// - 空间复杂度：O(n log n)，主要来自倍增祖先表 up。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    int n;
    int[] tree;

    BinaryIndexedTree(int n) {
        this.n = n;
        tree = new int[n + 1];
    }

    void update(int i, int delta) {
        for (i++; i <= n; i += i & -i) {
            tree[i] ^= delta;
        }
    }

    int query(int i) {
        int res = 0;
        for (; i > 0; i -= i & -i) {
            res ^= tree[i];
        }
        return res;
    }
}

class Solution {
    List<Integer>[] g;
    int[] parent, depth, tin, tout, bit;
    int[][] up;
    int timer, m;

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        g = new List[n];
        for (int i = 0; i < n; i++) {
            g[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            g[e[0]].add(e[1]);
            g[e[1]].add(e[0]);
        }

        parent = new int[n];
        depth = new int[n];
        tin = new int[n];
        tout = new int[n];
        timer = 0;
        dfs(0, -1);

        m = 32 - Integer.numberOfLeadingZeros(n);
        up = new int[m][n];
        System.arraycopy(parent, 0, up[0], 0, n);
        for (int j = 1; j < m; j++) {
            for (int i = 0; i < n; i++) {
                up[j][i] = up[j - 1][up[j - 1][i]];
            }
        }

        bit = new int[n];
        for (int i = 0; i < n; i++) {
            bit[i] = 1 << (s.charAt(i) - 'a');
        }

        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (int i = 0; i < n; i++) {
            // 在进入与离开时刻同时异或 bit[i]，维护根到节点的路径异或掩码
            tree.update(tin[i], bit[i]);
            tree.update(tout[i], bit[i]);
        }

        List<Boolean> ans = new ArrayList<>();
        for (String q : queries) {
            String[] parts = q.split(" ");
            int u = Integer.parseInt(parts[1]);
            if (parts[0].equals("update")) {
                int x = bit[u];
                int y = 1 << (parts[2].charAt(0) - 'a');
                if (x != y) {
                    // 单点修改字符时，在 tin[u] 与 tout[u] 异或新旧掩码差值 delta
                    int delta = x ^ y;
                    tree.update(tin[u], delta);
                    tree.update(tout[u], delta);
                    bit[u] = y;
                }
            } else {
                int v = Integer.parseInt(parts[2]);
                int w = lca(u, v);
                // 路径掩码 = pref(u) ^ pref(v) ^ bit[lca]，校验是否至多 1 位为 1
                int mask = tree.query(tin[u] + 1) ^ tree.query(tin[v] + 1) ^ bit[w];
                ans.add((mask & (mask - 1)) == 0);
            }
        }
        return ans;
    }

    void dfs(int u, int p) {
        parent[u] = p == -1 ? 0 : p;
        tin[u] = timer++;
        for (int v : g[u]) {
            if (v != p) {
                depth[v] = depth[u] + 1;
                dfs(v, u);
            }
        }
        tout[u] = timer;
    }

    int lca(int u, int v) {
        if (depth[u] < depth[v]) {
            int t = u;
            u = v;
            v = t;
        }
        int d = depth[u] - depth[v];
        for (int j = 0; d > 0; j++, d >>= 1) {
            if ((d & 1) != 0) {
                u = up[j][u];
            }
        }
        if (u == v) {
            return u;
        }
        for (int j = m - 1; j >= 0; j--) {
            if (up[j][u] != up[j][v]) {
                u = up[j][u];
                v = up[j][v];
            }
        }
        return parent[u];
    }
}