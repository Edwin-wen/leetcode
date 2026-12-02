// ============================================================================
// 2003. 每棵子树内缺失的最小基因值 - 方法二：自底向上显式栈遍历
// 【算法思路】
// 与方法一相同，仅含基因值 1 的节点 idx 到根 0 路径上的节点答案可能大于 1，其余节点答案恒为 1。
// 当树退化为长度为 10^5 的长链时，递归 DFS 可能导致栈溢出；因此改用显式栈迭代遍历尚未访问的子树分支，并用 vis 避免重复访问。
// 沿 idx 向上爬至根节点的过程中，持续向 has 集合补充新出现的基因值，并单调递增指针 i 查找当前子树缺失的最小基因值。
// 【图示推演】
// 以 parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3] 为例：
//   基因 1 在节点 idx=4，路径：4 -> 3 -> 0
//   idx=4：显式栈访问 {4} -> has={1} -> i 递增到 2 -> ans[4]=2
//   idx=3：显式栈补访 {3,5} -> has={1,2,3} -> i 递增到 4 -> ans[3]=4
//   idx=0：显式栈补访 {0,1,2} -> has={1..6} -> i 递增到 7 -> ans[0]=7
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入栈访问一次，指针 i 单调递增。
// 空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn smallest_missing_value_subtree(parents: Vec<i32>, nums: Vec<i32>) -> Vec<i32> {
        let n = nums.len();
        let mut ans = vec![1; n];
        let mut g: Vec<Vec<usize>> = vec![vec![]; n];
        let mut idx = -1;
        for (i, &p) in parents.iter().enumerate() {
            if i > 0 {
                // 建树并寻找基因值为 1 的起始节点 idx
                g[p as usize].push(i);
            }
            if nums[i] == 1 {
                idx = i as i32;
            }
        }
        if idx == -1 {
            return ans;
        }
        let mut vis = vec![false; n];
        let mut has = vec![false; n + 2];
        let mut i = 2;
        while idx != -1 {
            // 用显式栈迭代遍历当前祖先下尚未访问的子树分支
            let mut stk = vec![idx as usize];
            while let Some(u) = stk.pop() {
                // 已访问节点直接跳过，保证线性时间复杂度
                if vis[u] {
                    continue;
                }
                vis[u] = true;
                if nums[u] < has.len() as i32 {
                    has[nums[u] as usize] = true;
                }
                for &j in &g[u] {
                    stk.push(j);
                }
            }
            // 单调递增指针 i 找到当前子树缺失的最小基因值
            while has[i] {
                i += 1;
            }
            ans[idx as usize] = i as i32;
            idx = parents[idx as usize];
        }
        ans
    }
}
