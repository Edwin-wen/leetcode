// ============================================================================
// 582. 杀掉进程 - 方法一：DFS（邻接表递归遍历）
//
// 【算法思路】
// 根据平行数组 pid 和 ppid 建立有向邻接表 g，其中 g[p] 存放父进程 p 的所有直接子进程。
// 从待杀进程 kill 出发进行深度优先搜索，将访问到的每个节点及其子树全部加入结果列表。
//
// 【图示推演】
//   pid = [1, 3, 10, 5], ppid = [3, 0, 5, 3], kill = 5
//   建图: 0 -> [3],  3 -> [1, 5],  5 -> [10]
//   DFS(5): 收集 5 -> 遍历子进程 10 -> 收集 10 -> 返回 [5, 10]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为进程总数。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn kill_process(pid: Vec<i32>, ppid: Vec<i32>, kill: i32) -> Vec<i32> {
        let mut g: HashMap<i32, Vec<i32>> = HashMap::new();
        let mut ans: Vec<i32> = Vec::new();

        let n = pid.len();
        // 用哈希表 g 记录每个父进程对应的所有子进程列表
        for i in 0..n {
            g.entry(ppid[i]).or_insert(Vec::new()).push(pid[i]);
        }

        Self::dfs(&mut ans, &g, kill);
        ans
    }

    fn dfs(ans: &mut Vec<i32>, g: &HashMap<i32, Vec<i32>>, i: i32) {
        // 把当前进程加入 ans
        ans.push(i);
        // 若存在子进程则逐个递归收集
        if let Some(children) = g.get(&i) {
            for &j in children {
                Self::dfs(ans, g, j);
            }
        }
    }
}
