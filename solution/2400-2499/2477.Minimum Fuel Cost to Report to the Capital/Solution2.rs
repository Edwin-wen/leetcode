// ============================================================================
// 2477. 到达首都的最少油耗 - 方法二：贪心 + 显式栈后序遍历
// 【算法思路】
// 与方法一贪心思想相同：子树 b 的 t 名代表沿边 (b, a) 向上汇合所需最少油耗为 ceil(t / seats)。
// 为防止链状树导致 O(n) 递归深度栈溢出，使用显式栈模拟后序遍历：状态 0 表示首次进入节点，先压入状态 1 的离开标记再压入所有子节点；状态 1 表示子节点已全部处理完毕，此时汇总各子节点人数 t 并累加边油耗。
// 【图示推演】
// 显式栈状态转移 (节点 a, 父节点 fa, 状态 state):
//   state=0 (进入): 压入 (a, fa, 1)，再将所有子节点 b 压入 (b, a, 0)
//   state=1 (离开): 子节点 sz[b] 均已计算完毕
//                   ans += ceil(sz[b] / seats), sz[a] += sz[b]
// 遍历结束后 ans 即为到达首都 0 的最少总油耗。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为城市数，每个节点恰好入栈、出栈两次。
// 空间复杂度：O(n)，邻接表、子树人数数组与显式栈共占用 O(n) 空间。
// ============================================================================

impl Solution {
    pub fn minimum_fuel_cost(roads: Vec<Vec<i32>>, seats: i32) -> i64 {
        let n = roads.len() + 1;
        let mut g: Vec<Vec<usize>> = vec![vec![]; n];
        for road in roads.iter() {
            let a = road[0] as usize;
            let b = road[1] as usize;
            g[a].push(b);
            g[b].push(a);
        }
        let mut ans: i64 = 0;
        let mut sz = vec![1; n];
        let mut stk: Vec<(usize, i32, u8)> = vec![(0, -1, 0)];
        while let Some((a, fa, state)) = stk.pop() {
            // 首次访问压入离开标记 (1) 与各子节点 (0)
            if state == 0 {
                stk.push((a, fa, 1));
                for &b in &g[a] {
                    if b as i32 != fa {
                        stk.push((b, a as i32, 0));
                    }
                }
            } else {
                for &b in &g[a] {
                    if b as i32 != fa {
                        let t = sz[b];
                        // 后序离开时按向上取整累加边油耗
                        ans += ((t + seats - 1) / seats) as i64;
                        // 汇总子节点人数到 sz[a]
                        sz[a] += t;
                    }
                }
            }
        }
        ans
    }
}
