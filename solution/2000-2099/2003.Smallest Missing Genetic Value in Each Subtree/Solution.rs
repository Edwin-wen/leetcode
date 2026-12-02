// ============================================================================
// 2003. 每棵子树内缺失的最小基因值 - 方法一：自底向上链式 DFS
// 【算法思路】
// 由于所有节点的基因值互不相同，只有包含基因值 1 的节点 idx 及其所有祖先（即 idx 到根 0 的路径）的子树答案大于 1，其余节点答案均为 1。
// 先将所有答案初始化为 1；若树中不含基因值 1 则直接返回。否则从 idx 沿父指针一路向上走到根 0。
// 每到达一个祖先节点，用 DFS 遍历其尚未访问过的子树分支并将基因值记入 has 数组（vis 保证每个节点至多访问一次），同时指针 i 从 2 开始单调递增寻找最小未出现的基因值。
// 【图示推演】
// 以 parents = [-1,0,0,2], nums = [1,2,3,4] 为例：
//   树结构：0(1) ─┬─ 1(2)
//                └─ 2(3) ── 3(4)
//   基因 1 在节点 idx=0，其余节点 1,2,3 答案保持 1
//   从 idx=0 做 DFS 标记基因 {1,2,3,4}，i 从 2 递增至 5 ==> ans = [5,1,1,1]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多被 DFS 访问一次，缺失基因值指针 i 单调递增不超过 n + 1。
// 空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn smallest_missing_value_subtree(parents: Vec<i32>, nums: Vec<i32>) -> Vec<i32> {
        fn dfs(
            i: usize,
            vis: &mut Vec<bool>,
            has: &mut Vec<bool>,
            g: &Vec<Vec<usize>>,
            nums: &Vec<i32>,
        ) {
            // 已访问节点直接剪枝，避免重复搜索
            if vis[i] {
                return;
            }
            vis[i] = true;
            if nums[i] < (has.len() as i32) {
                // 记录不超过 n+1 的基因值到 has 数组
                has[nums[i] as usize] = true;
            }
            for &j in &g[i] {
                dfs(j, vis, has, g, nums);
            }
        }

        let n = nums.len();
        let mut ans = vec![1; n];
        let mut g: Vec<Vec<usize>> = vec![vec![]; n];
        let mut idx = -1;
        for (i, &p) in parents.iter().enumerate() {
            if i > 0 {
                g[p as usize].push(i);
            }
            if nums[i] == 1 {
                // 定位基因值为 1 的节点下标 idx
                idx = i as i32;
            }
        }
        if idx == -1 {
            return ans;
        }
        let mut vis = vec![false; n];
        let mut has = vec![false; (n + 2) as usize];
        let mut i = 2;
        let mut idx_mut = idx;
        // 从 idx 向上爬至根，累加未访问子树基因并单调推进 i
        while idx_mut != -1 {
            dfs(idx_mut as usize, &mut vis, &mut has, &g, &nums);
            while has[i] {
                i += 1;
            }
            ans[idx_mut as usize] = i as i32;
            idx_mut = parents[idx_mut as usize];
        }
        ans
    }
}
