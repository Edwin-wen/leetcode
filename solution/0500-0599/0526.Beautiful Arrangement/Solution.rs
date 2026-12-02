// ============================================================================
// 526. 优美的排列 - 方法一：预处理合法候选 + 回溯搜索
//
// 【算法思路】
// 对于第 i 个位置（1 <= i <= n），能填入的数字 j 必须满足 i % j == 0 或 j % i == 0。
// 预先计算每个位置 i 对应的所有合法数字列表 match[i]，然后从位置 1 开始深度优先回溯搜索，配合 vis 数组标记数字 j 是否已被使用。
// 当搜索深度到达 i == n + 1 时，说明 1..n 所有位置均已合法填充，方案数 ans 加 1 并回溯。
//
// 【图示推演】
// 示例：n = 2，预处理 match[1] = [1, 2], match[2] = [1, 2]
// dfs(1) ─┬─ 选 j=1 -> vis[1]=true -> dfs(2): 仅 j=2 未用 -> dfs(3) 命中 ans=1
//         └─ 选 j=2 -> vis[2]=true -> dfs(2): 仅 j=1 未用 -> dfs(3) 命中 ans=2
// 搜索结束，返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(k)，其中 k 为搜索树中合法部分排列的状态总数，远小于 n!（n <= 15 时可高效通过）。
// - 空间复杂度：O(n^2)，预处理邻接表 match 最多存储 n^2 个候选对，递归栈与 vis 数组占 O(n)。
// ============================================================================

impl Solution {
    fn dfs(i: usize, n: usize, mat: &Vec<Vec<usize>>, vis: &mut Vec<bool>, res: &mut i32) {
        // 递归终止：1..=n 均已填入，计数加 1
        if i == n + 1 {
            *res += 1;
            return;
        }
        // 遍历当前位置 i 的合法候选数字 j，未访问则深搜并回溯
        for &j in mat[i].iter() {
            if !vis[j] {
                vis[j] = true;
                Self::dfs(i + 1, n, mat, vis, res);
                vis[j] = false;
            }
        }
    }

    pub fn count_arrangement(n: i32) -> i32 {
        let n = n as usize;
        let mut vis = vec![false; n + 1];
        let mut mat = vec![Vec::new(); n + 1];
        // 预处理各位置满足整除条件的所有候选数字
        for i in 1..=n {
            for j in 1..=n {
                if i % j == 0 || j % i == 0 {
                    mat[i].push(j);
                }
            }
        }

        let mut res = 0;
        Self::dfs(1, n, &mat, &mut vis, &mut res);
        res
    }
}
