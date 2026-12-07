// clang-format off
// ============================================================================
// 2297. 跳跃游戏 VIII - 方法一：单调栈 + 动态规划
//
// 【题目描述】
// 给定一个长度为 n 的下标从 0 开始的整数数组 nums。初始位置为下标 0。当 i < j 时，你可以从下标 i 跳转到下标 j:
//
// - 对于在 i < k < j 范围内的所有下标 k 有 nums[i] <= nums[j] 和 nums[k] < nums[i] , 或者
//
// - 对于在 i < k < j 范围内的所有下标 k 有 nums[i] > nums[j] 和 nums[k] >= nums[i] 。
//
// 你还得到了一个长度为 n 的整数数组 costs，其中 costs[i] 表示跳转到下标 i 的代价。
//
// 返回跳转到下标 n - 1 的最小代价。
//
// 示例 1:
//
// 输入: nums = [3,2,4,4,1], costs = [3,7,6,4,2]
// 输出: 8
// 解释: 从下标 0 开始。
// - 以 costs[2]= 6 的代价跳转到下标 2。
// - 以 costs[4]= 2 的代价跳转到下标 4。
// 总代价是 8。可以证明，8 是所需的最小代价。
// 另外两个可能的路径是:下标 0 -> 1 -> 4 和下标 0 -> 2 -> 3 -> 4。
// 它们的总代价分别为9和12。
//
// 示例 2:
//
// 输入: nums = [0,1,2], costs = [1,1,1]
// 输出: 2
// 解释: 从下标 0 开始。
// - 以 costs[1] = 1 的代价跳转到下标 1。
// - 以 costs[2] = 1 的代价跳转到下标 2。
// 总代价是 2。注意您不能直接从下标 0 跳转到下标 2，因为 nums[0] <= nums[1]。
//
// 解释:
//
// - n == nums.length == costs.length
//
// - 1 <= n <= 10^5
//
// - 0 <= nums[i], costs[i] <= 10^5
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