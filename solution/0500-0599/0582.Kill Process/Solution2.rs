// ============================================================================
// 582. 杀掉进程 - 方法二：显式栈（迭代先序遍历）
//
// 【算法思路】
// 先由 pid 与 ppid 构建父到子的邻接表 g[p]。当进程链很长时深搜可能触发递归栈溢出，故改用显式栈迭代遍历。
// 每次从栈顶弹出进程 i 记入答案，并将其子进程列表按逆序压入栈中，以模拟先序遍历收集全部后代。
//
// 【图示推演】
//   g = {0:[3], 3:[1,5], 5:[10]}, kill = 3:
//   stk=[3] -> 弹出 3, 逆序压 5,1 -> stk=[5,1]
//   弹出 1 -> stk=[5] -> 弹出 5, 压 10 -> stk=[10] -> 弹出 10 -> [3,1,5,10]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为进程总数。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn kill_process(pid: Vec<i32>, ppid: Vec<i32>, kill: i32) -> Vec<i32> {
        let mut g: HashMap<i32, Vec<i32>> = HashMap::new();
        let n = pid.len();
        // 构建父进程到子进程集合的映射
        for i in 0..n {
            g.entry(ppid[i]).or_insert(Vec::new()).push(pid[i]);
        }
        let mut ans = Vec::new();
        let mut stk = vec![kill];
        // 用 Vec 作为显式栈循环弹出待杀进程
        while let Some(i) = stk.pop() {
            ans.push(i);
            if let Some(children) = g.get(&i) {
                // 将子进程切片反转后依次入栈
                for &j in children.iter().rev() {
                    stk.push(j);
                }
            }
        }
        ans
    }
}
