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

struct BinaryIndexedTree {
    n: usize,
    tree: Vec<i32>,
}

impl BinaryIndexedTree {
    fn new(n: usize) -> Self {
        Self {
            n,
            tree: vec![0; n + 1],
        }
    }

    fn update(&mut self, mut i: usize, delta: i32) {
        i += 1;
        while i <= self.n {
            self.tree[i] ^= delta;
            i += i & i.wrapping_neg();
        }
    }

    fn query(&self, mut i: usize) -> i32 {
        let mut res = 0;
        while i > 0 {
            res ^= self.tree[i];
            i -= i & i.wrapping_neg();
        }
        res
    }
}

impl Solution {
    pub fn palindrome_path(
        n: i32,
        edges: Vec<Vec<i32>>,
        s: String,
        queries: Vec<String>,
    ) -> Vec<bool> {
        let n = n as usize;
        let mut g = vec![vec![]; n];
        for e in &edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            g[u].push(v);
            g[v].push(u);
        }

        let mut parent = vec![0usize; n];
        let mut depth = vec![0usize; n];
        let mut tin = vec![0usize; n];
        let mut tout = vec![0usize; n];
        let mut timer = 0usize;

        fn dfs(
            u: usize,
            p: usize,
            g: &[Vec<usize>],
            parent: &mut [usize],
            depth: &mut [usize],
            tin: &mut [usize],
            tout: &mut [usize],
            timer: &mut usize,
        ) {
            parent[u] = if p == usize::MAX { 0 } else { p };
            tin[u] = *timer;
            *timer += 1;
            for &v in &g[u] {
                if v != p {
                    depth[v] = depth[u] + 1;
                    dfs(v, u, g, parent, depth, tin, tout, timer);
                }
            }
            tout[u] = *timer;
        }
        dfs(
            0,
            usize::MAX,
            &g,
            &mut parent,
            &mut depth,
            &mut tin,
            &mut tout,
            &mut timer,
        );

        let m = (32 - (n as u32).leading_zeros()) as usize;
        let mut up = vec![vec![0usize; n]; m];
        up[0].clone_from(&parent);
        for j in 1..m {
            for i in 0..n {
                up[j][i] = up[j - 1][up[j - 1][i]];
            }
        }

        let lca = |mut u: usize, mut v: usize| -> usize {
            if depth[u] < depth[v] {
                std::mem::swap(&mut u, &mut v);
            }
            let mut d = depth[u] - depth[v];
            let mut j = 0;
            while d > 0 {
                if d & 1 == 1 {
                    u = up[j][u];
                }
                d >>= 1;
                j += 1;
            }
            if u == v {
                return u;
            }
            for j in (0..m).rev() {
                if up[j][u] != up[j][v] {
                    u = up[j][u];
                    v = up[j][v];
                }
            }
            parent[u]
        };

        let bytes = s.as_bytes();
        let mut bit = vec![0i32; n];
        for i in 0..n {
            bit[i] = 1 << (bytes[i] - b'a') as u32;
        }

        let mut tree = BinaryIndexedTree::new(n);
        for i in 0..n {
            // 在进入与离开时刻同时异或 bit[i]，维护根到节点的路径异或掩码
            tree.update(tin[i], bit[i]);
            tree.update(tout[i], bit[i]);
        }

        let mut ans = Vec::new();
        for q in &queries {
            let parts: Vec<&str> = q.split(' ').collect();
            let u: usize = parts[1].parse().unwrap();
            if parts[0] == "update" {
                let x = bit[u];
                let y = 1 << (parts[2].as_bytes()[0] - b'a') as u32;
                if x != y {
                    // 单点修改字符时，在 tin[u] 与 tout[u] 异或新旧掩码差值 delta
                    let delta = x ^ y;
                    tree.update(tin[u], delta);
                    tree.update(tout[u], delta);
                    bit[u] = y;
                }
            } else {
                let v: usize = parts[2].parse().unwrap();
                let w = lca(u, v);
                // 路径掩码 = pref(u) ^ pref(v) ^ bit[lca]，校验是否至多 1 位为 1
                let mask = tree.query(tin[u] + 1) ^ tree.query(tin[v] + 1) ^ bit[w];
                ans.push(mask & (mask - 1) == 0);
            }
        }
        ans
    }
}
