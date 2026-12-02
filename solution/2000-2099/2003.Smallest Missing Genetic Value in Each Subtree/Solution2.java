// clang-format off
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
// clang-format on

class Solution {
    public int[] smallestMissingValueSubtree(int[] parents, int[] nums) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        int idx = -1;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                // 构建孩子邻接表并记录基因值为 1 的节点 idx
                g[parents[i]].add(i);
            }
            if (nums[i] == 1) {
                idx = i;
            }
        }
        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        if (idx == -1) {
            return ans;
        }
        boolean[] vis = new boolean[n];
        boolean[] has = new boolean[n + 2];
        // 从 idx 沿父链向根推进，单调递增 i 求每个祖先的答案
        for (int i = 2; idx != -1; idx = parents[idx]) {
            dfs(g, vis, has, nums, idx);
            while (has[i]) {
                ++i;
            }
            ans[idx] = i;
        }
        return ans;
    }

    private void dfs(List<Integer>[] g, boolean[] vis, boolean[] has, int[] nums, int start) {
        // 使用显式栈迭代标记未访问子树，避免深链递归栈溢出
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(start);
        while (!stk.isEmpty()) {
            int i = stk.pop();
            // 已访问过的节点直接跳过，保证总时间复杂度 O(n)
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            if (nums[i] < has.length) {
                has[nums[i]] = true;
            }
            for (int j : g[i]) {
                stk.push(j);
            }
        }
    }
}
