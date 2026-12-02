// clang-format off
// ============================================================================
// 2297. 跳跃游戏 VIII - 方法一：单调栈 + 动态规划
//
// 【算法思路】
// 题目给出的两种合法跳跃条件等价于：从下标 i 只能跳到右侧「第一个 >= nums[i] 的位置」或「第一个 < nums[i] 的位置」。
// 从右向左扫描两次，分别用单调递减栈和单调递增栈在 O(n) 时间内找出每个 i 的至多两个合法后继，构建有向无环图（邻接表 g）。
// 随后按拓扑序（i 从 0 到 n - 1）做线性 DP：f[0] = 0，对每条边 i -> j 转移 f[j] = min(f[j], f[i] + costs[j])，最终返回 f[n - 1]。
//
// 【图示推演】
// 以 nums = [3, 2, 4, 4, 1], costs = [3, 7, 6, 4, 2] 为例：
//   单调栈建图：0 -> {2, 1}, 1 -> {2, 4}, 2 -> {3, 4}, 3 -> {4}
//   DP 松弛：f[0]=0 -> f[1]=7, f[2]=6
//            i=1: f[2]=min(6,13)=6, f[4]=min(inf,9)=9
//            i=2: f[3]=10, f[4]=min(9, 6+2)=8 -> 返回 f[4] = 8。
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次单调栈建图与一次线性 DP 均为 O(n)（图边数 <= 2n）。
// 空间复杂度：O(n)，用于存储邻接表 g、单调栈 stk 与 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public long minCost(int[] nums, int[] costs) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; --i) {
            // 单调栈求右侧第一个大于等于 nums[i] 的位置并建边
            while (!stk.isEmpty() && nums[stk.peek()] < nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                g[i].add(stk.peek());
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            // 单调栈求右侧第一个严格小于 nums[i] 的位置并建边
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                g[i].add(stk.peek());
            }
            stk.push(i);
        }
        long[] f = new long[n];
        Arrays.fill(f, 1L << 60);
        f[0] = 0;
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                // 按拓扑序松弛 DP，更新到达 j 的最小代价
                f[j] = Math.min(f[j], f[i] + costs[j]);
            }
        }
        return f[n - 1];
    }
}