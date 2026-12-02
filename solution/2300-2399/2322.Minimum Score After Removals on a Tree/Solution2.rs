// ============================================================================
// 2322. 从树中删除边的最小分数 - 方法二：显式栈 + 子树异或和
// 【算法思路】
// 整体枚举策略与方法一相同：先求整树异或和 s，再枚举第一条被删边 (i, j)，先算含 i 连通块异或和 s1，再枚举块内第二条被删边更新三块极差。
// 为避免链状树上递归 DFS 栈溢出，使用显式栈模拟后序遍历，栈中存放三元组 (节点, 父节点, 状态)。
// 状态 0 时压入自身退出标记 (状态 1) 及所有子节点；状态 1 时子节点子树异或均已就绪，汇总当前子树异或并更新答案。
// 【图示推演】
// 显式栈后序模拟: 弹出 (i, fa, 0) -> 压入 (i, fa, 1) 与子 (j, i, 0)
// 当 (i, fa, 1) 弹出时，所有子节点 sub[j] 已计算完毕
// 汇总 sub[i] = nums[i] ^ XOR(sub[j])，在第二遍遍历中以 s2 = sub[j] 更新极差
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 2(n-1) 条有向边，每次显式栈遍历 O(n)。
// 空间复杂度：O(n)，邻接表、sub 数组与显式栈均占 O(n) 空间。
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
        let s = nums.iter().fold(0, |acc, &x| acc ^ x);

        fn component_xor(root: usize, ban: usize, g: &[Vec<usize>], nums: &[i32]) -> i32 {
            let n = nums.len();
            let mut sub = vec![0; n];
            let mut stk = vec![(root, ban, 0)];
            while let Some((i, fa, state)) = stk.pop() {
                if state == 0 {
                    // 显式栈后序遍历：先压状态 1 退出标记再压入子节点
                    stk.push((i, fa, 1));
                    for &j in &g[i] {
                        if j != fa {
                            stk.push((j, i, 0));
                        }
                    }
                } else {
                    let mut res = nums[i];
                    for &j in &g[i] {
                        if j != fa {
                            res ^= sub[j];
                        }
                    }
                    sub[i] = res;
                }
            }
            sub[root]
        }

        fn collect(
            root: usize,
            ban: usize,
            g: &[Vec<usize>],
            nums: &[i32],
            s: i32,
            s1: i32,
        ) -> i32 {
            let n = nums.len();
            let mut ans = i32::MAX;
            let mut sub = vec![0; n];
            let mut stk = vec![(root, ban, 0)];
            while let Some((i, fa, state)) = stk.pop() {
                if state == 0 {
                    stk.push((i, fa, 1));
                    for &j in &g[i] {
                        if j != fa {
                            stk.push((j, i, 0));
                        }
                    }
                } else {
                    let mut res = nums[i];
                    for &j in &g[i] {
                        if j != fa {
                            let s2 = sub[j];
                            res ^= s2;
                            // 根据三块异或和 s^s1、s2、s1^s2 更新最小极差
                            let mx = (s ^ s1).max(s2).max(s1 ^ s2);
                            let mn = (s ^ s1).min(s2).min(s1 ^ s2);
                            ans = ans.min(mx - mn);
                        }
                    }
                    sub[i] = res;
                }
            }
            ans
        }

        let mut ans = i32::MAX;
        for i in 0..n {
            for &j in &g[i] {
                // 枚举第一条被删边 (i, j) 并执行两遍显式栈遍历
                let s1 = component_xor(i, j, &g, &nums);
                ans = ans.min(collect(i, j, &g, &nums, s, s1));
            }
        }
        ans
    }
}
