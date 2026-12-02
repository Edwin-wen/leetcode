// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法一：DFS + 子树异或和
// 【算法思路】
// 先计算整棵树的异或和 s。枚举每个节点 i 及其邻接点 j，将边 (i, j) 作为第一条被删除的边，把树分成两个连通块。
// 先用 dfs(i, j) 求出包含 i 且不经过 j 的连通块异或和 s1（则另一块异或和为 s ^ s1）。
// 再用 dfs2(i, j) 遍历该连通块，对块内每棵子树异或和 s2（对应删除该子树与父节点的边），三块异或和为 s ^ s1、s2、s1 ^ s2，更新极差最小值。
// 【图示推演】
// nums = [1, 5, 5, 4, 11], 整树异或 s = 1^5^5^4^11 = 14
// 删第一条边 (1, 0): 含 1 的块 {1,2,3,4} 异或 s1 = 15, 另一块 {0} 异或 s^s1 = 1
// 在 {1,2,3,4} 中删边 (1, 2): 子树 {2} 异或 s2 = 5, 剩余 {1,3,4} 异或 s1^s2 = 10
// 三块异或 {1, 5, 10} -> 分数 = 10 - 1 = 9
// 【复杂度分析】
// 时间复杂度：O(n^2)，树有 n-1 条边，枚举有向边 2(n-1) 次，每次 DFS 遍历 O(n)。
// 空间复杂度：O(n)，邻接表与递归栈空间均为 O(n)。
// ============================================================================

impl Solution {
    pub fn minimum_score(nums: Vec<i32>, edges: Vec<Vec<i32>>) -> i32 {
        let n = nums.len();
        let mut g = vec![vec![]; n];
        for e in edges.iter() {
            let a = e[0] as usize;
            let b = e[1] as usize;
            g[a].push(b);
            g[b].push(a);
        }
        let mut s1 = 0;
        let mut ans = i32::MAX;
        // 计算整棵树的异或和 s
        let s = nums.iter().fold(0, |acc, &x| acc ^ x);

        fn dfs(i: usize, fa: usize, g: &Vec<Vec<usize>>, nums: &Vec<i32>) -> i32 {
            let mut res = nums[i];
            for &j in &g[i] {
                if j != fa {
                    res ^= dfs(j, i, g, nums);
                }
            }
            res
        }

        fn dfs2(
            i: usize,
            fa: usize,
            g: &Vec<Vec<usize>>,
            nums: &Vec<i32>,
            s: i32,
            s1: i32,
            ans: &mut i32,
        ) -> i32 {
            let mut res = nums[i];
            for &j in &g[i] {
                if j != fa {
                    let s2 = dfs2(j, i, g, nums, s, s1, ans);
                    res ^= s2;
                    // 由三块异或和计算极差并更新最小分数
                    let mx = (s ^ s1).max(s2).max(s1 ^ s2);
                    let mn = (s ^ s1).min(s2).min(s1 ^ s2);
                    *ans = (*ans).min(mx - mn);
                }
            }
            res
        }

        for i in 0..n {
            for &j in &g[i] {
                // 枚举第一条被删边 (i, j) 并调用两次 DFS
                s1 = dfs(i, j, &g, &nums);
                dfs2(i, j, &g, &nums, s, s1, &mut ans);
            }
        }
        ans
    }
}
