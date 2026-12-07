// ============================================================================
// 3585. 树中找到带权中位节点 - 方法一：LCA + 倍增
//
// 【题目描述】
// 给你一个整数 n，以及一棵 无向带权 树，根节点为节点 0，树中共有 n 个节点，编号从 0 到 n - 1。该树由一个长度为 n - 1 的二维数组 edges 表示，其中 edges[i] = [u_i, v_i, w_i] 表示存在一条从节点 u_i 到 v_i 的边，权重为 w_i。
//
// 带权中位节点 定义为从 u_i 到 v_i 路径上的 第一个 节点 x，使得从 u_i 到 x 的边权之和 大于等于 该路径总权值和的一半。
//
// 给你一个二维整数数组 queries。对于每个 queries[j] = [u_j, v_j]，求出从 u_j 到 v_j 路径上的带权中位节点。
//
// 返回一个数组 ans，其中 ans[j] 表示查询 queries[j] 的带权中位节点编号。
//
// 示例 1：
//
// 输入： n = 2, edges = [[0,1,7]], queries = [[1,0],[0,1]]
//
// 输出： [0,1]
//
// 解释：
//
// [图示见题面]
//
// |
//
// | 查询 |
// | 路径 |
// | 边权 |
// | 总路径权值和 |
// | 一半 |
// | 解释 |
// | 答案 |
//
// |
//
// | [1, 0] |
// | 1 → 0 |
// | [7] |
// | 7 |
// | 3.5 |
// | 从 1 → 0 的权重和为 7 >= 3.5，中位节点是 0。 |
// | 0 |
//
// | [0, 1] |
// | 0 → 1 |
// | [7] |
// | 7 |
// | 3.5 |
// | 从 0 → 1 的权重和为 7 >= 3.5，中位节点是 1。 |
// | 1 |
//
// 示例 2：
//
// 输入： n = 3, edges = [[0,1,2],[2,0,4]], queries = [[0,1],[2,0],[1,2]]
//
// 输出： [1,0,2]
//
// 解释：
//
// [图示见题面]
//
// |
//
// | 查询 |
// | 路径 |
// | 边权 |
// | 总路径权值和 |
// | 一半 |
// | 解释 |
// | 答案 |
//
// |
//
// | [0, 1] |
// | 0 → 1 |
// | [2] |
// | 2 |
// | 1 |
// | 从 0 → 1 的权值和为 2 >= 1，中位节点是 1。 |
// | 1 |
//
// | [2, 0] |
// | 2 → 0 |
// | [4] |
// | 4 |
// | 2 |
// | 从 2 → 0 的权值和为 4 >= 2，中位节点是 0。 |
// | 0 |
//
// | [1, 2] |
// | 1 → 0 → 2 |
// | [2, 4] |
// | 6 |
// | 3 |
// | 从 1 → 0 = 2 < 3，
//
// 从 1 → 2 = 6 >= 3，中位节点是 2。 |
// | 2 |
//
// 示例 3：
//
// 输入： n = 5, edges = [[0,1,2],[0,2,5],[1,3,1],[2,4,3]], queries = [[3,4],[1,2]]
//
// 输出： [2,2]
//
// 解释：
//
// [图示见题面]
//
// |
//
// | 查询 |
// | 路径 |
// | 边权 |
// | 总路径权值和 |
// | 一半 |
// | 解释 |
// | 答案 |
//
// |
//
// | [3, 4] |
// | 3 → 1 → 0 → 2 → 4 |
// | [1, 2, 5, 3] |
// | 11 |
// | 5.5 |
// | 从 3 → 1 = 1 < 5.5，
//
// 从 3 → 0 = 3 < 5.5，
//
// 从 3 → 2 = 8 >= 5.5，中位节点是 2。 |
// | 2 |
//
// | [1, 2] |
// | 1 → 0 → 2 |
// | [2, 5] |
// | 7 |
// | 3.5 |
// | 从 1 → 0 = 2 < 3.5，
//
// 从 1 → 2 = 7 >= 3.5，中位节点是 2。 |
// | 2 |
//
// 提示:
//
// - 2 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i] == [u_i, v_i, w_i]
//
// - 0 <= u_i, v_i < n
//
// - 1 <= w_i <= 10^9
//
// - 1 <= queries.length <= 10^5
//
// - queries[j] == [u_j, v_j]
//
// - 0 <= u_j, v_j < n
//
// - 输入保证 edges 表示一棵合法的树。
//
// 【算法思路】
// 以 0 为根通过 BFS 预处理每个节点的深度 depth、父节点 p、到根的带权距离 dist，以及倍增祖先表 f[i][j]。
// 对每次查询 (u, v)：先利用倍增求出最近公共祖先 x = lca(u, v)，路径总权 w = dist[u] + dist[v] - 2 * dist[x]。
// 为避免浮点误差，用 2 * pref >= w 判断：若 u 到 x 的权值满足条件，则从 u 向上倍增找到首个满足 2 * (dist[u] - dist[k]) < w 的最远祖先 cur，答案为 p[cur]；否则中位点在 x 到 v 路径上，从 v 向上倍增找到深度 > depth[x] 且仍满足 2 * (dist[u] + dist[k] - 2 * dist[x]) >= w 的最高节点。
//
// 【图示推演】
// 以 n=3, edges=[[0,1,2],[2,0,4]], query=[1,2] 为例：
// 树形：1 --(2)-- 0 --(4)-- 2，dist = [0, 2, 4]
// lca(1, 2) = 0，总权 w = 2 + 4 - 0 = 6，一半为 3
// u->lca 权值为 2，2*2 = 4 < 6 -> 中位点在 0->2 段
// 从 v=2 向上倍增：仅节点 2 满足深度 > depth[0] 且 2*(2+4-0)=12 >= 6 -> 答案为 2
//
// 【复杂度分析】
// 时间复杂度 O((n + q) log n)，空间复杂度 O(n log n)，其中 n 为节点数，q 为查询数。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn find_median(n: i32, edges: Vec<Vec<i32>>, queries: Vec<Vec<i32>>) -> Vec<i32> {
        let n = n as usize;
        let m = 32 - (n as u32).leading_zeros() as usize;
        let mut g = vec![vec![]; n];
        for e in &edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            let w = e[2] as i64;
            g[u].push((v, w));
            g[v].push((u, w));
        }
        let mut f = vec![vec![0; m]; n];
        let mut p = vec![0; n];
        let mut depth = vec![0; n];
        let mut dist = vec![0i64; n];
        let mut q = VecDeque::new();
        q.push_back(0);
        while let Some(i) = q.pop_front() {
            f[i][0] = p[i];
            for j in 1..m {
                // 倍增递推：计算节点 i 的 2^j 级祖先
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
            for &(j, w) in &g[i] {
                if j != p[i] {
                    p[j] = i;
                    depth[j] = depth[i] + 1;
                    dist[j] = dist[i] + w;
                    q.push_back(j);
                }
            }
        }
        let mut ans = Vec::with_capacity(queries.len());
        for qq in &queries {
            let u = qq[0] as usize;
            let v = qq[1] as usize;
            if u == v {
                ans.push(u as i32);
                continue;
            }
            let (mut x, mut y) = (u, v);
            if depth[x] < depth[y] {
                std::mem::swap(&mut x, &mut y);
            }
            for j in (0..m).rev() {
                // 先将较深节点 x 向上跳至与 y 同深度
                if depth[x] - depth[y] >= (1 << j) {
                    x = f[x][j];
                }
            }
            for j in (0..m).rev() {
                // x 与 y 同步向上倍增，直至到达 LCA 的直接子节点
                if f[x][j] != f[y][j] {
                    x = f[x][j];
                    y = f[y][j];
                }
            }
            if x != y {
                x = p[x];
            }
            // 计算 u 到 v 路径的总边权 w
            let w = dist[u] + dist[v] - 2 * dist[x];
            if 2 * (dist[u] - dist[x]) >= w {
                let mut cur = u;
                for j in (0..m).rev() {
                    let k = f[cur][j];
                    // 中位点在 u->x 上：向上跳到距离仍严格小于 w/2 的最远祖先，其父节点即为答案
                    if depth[k] >= depth[x] && 2 * (dist[u] - dist[k]) < w {
                        cur = k;
                    }
                }
                ans.push(p[cur] as i32);
            } else {
                let mut cur = v;
                for j in (0..m).rev() {
                    let k = f[cur][j];
                    // 中位点在 x->v 上：从 v 向上跳到仍满足累计权值 >= w/2 的最高节点
                    if depth[k] > depth[x] && 2 * (dist[u] + dist[k] - 2 * dist[x]) >= w {
                        cur = k;
                    }
                }
                ans.push(cur as i32);
            }
        }
        ans
    }
}
