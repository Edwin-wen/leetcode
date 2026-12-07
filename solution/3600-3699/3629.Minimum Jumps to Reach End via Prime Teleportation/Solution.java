// clang-format off
// ============================================================================
// 3629. 通过质数传送到达终点的最少跳跃次数 - 方法一：预处理 + BFS
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums。
//
// 你从下标 0 开始，目标是到达下标 n - 1。
//
// 在任何下标 i 处，你可以执行以下操作之一：
//
// - 移动到相邻格子：跳到下标 i + 1 或 i - 1，如果该下标在边界内。
//
// - 质数传送：如果 nums[i] 是一个质数 p，你可以立即跳到任何满足 nums[j] % p == 0 的下标 j 处，且下标 j != i 。
//
// 返回到达下标 n - 1 所需的 最少 跳跃次数。
//
// 质数 是一个大于 1 的自然数，只有两个因子，1 和它本身。
//
// 示例 1:
//
// 输入: nums = [1,2,4,6]
//
// 输出: 2
//
// 解释:
//
// 一个最优的跳跃序列是：
//
// - 从下标 i = 0 开始。向相邻下标 1 跳一步。
//
// - 在下标 i = 1，nums[1] = 2 是一个质数。因此，我们传送到索引 i = 3，因为 nums[3] = 6 可以被 2 整除。
//
// 因此，答案是 2。
//
// 示例 2:
//
// 输入: nums = [2,3,4,7,9]
//
// 输出: 2
//
// 解释:
//
// 一个最优的跳跃序列是：
//
// - 从下标 i = 0 开始。向相邻下标 i = 1 跳一步。
//
// - 在下标 i = 1，nums[1] = 3 是一个质数。因此，我们传送到下标 i = 4，因为 nums[4] = 9 可以被 3 整除。
//
// 因此，答案是 2。
//
// 示例 3:
//
// 输入: nums = [4,6,5,8]
//
// 输出: 3
//
// 解释:
//
// - 由于无法进行传送，我们通过 0 → 1 → 2 → 3 移动。因此，答案是 3。
//
// 提示:
//
// - 1 <= n == nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^6
//
// 【算法思路】
// 先用埃氏筛思想预处理出 10^6 以内每个正整数的所有不同质因数列表 factors；随后遍历 nums，将每个下标 i 加入其所有质因数 p 对应的邻接表 g[p] 中。
// 从下标 0 开始做按层广度优先搜索（BFS）：每次从下标 i 可转移到相邻下标 i-1、i+1 以及当 nums[i] 为质数时的传送目标 g[nums[i]]；首次通过质数 nums[i] 传送后立即清空 g[nums[i]]，避免重复遍历，首次到达 n - 1 的层数即为最少跳跃次数。
// 【图示推演】
// 示例 nums = [1, 2, 4, 6]：
//   建表：g[2] = [1, 2, 3], g[3] = [3]
//   第 0 层：q = [0] -> 扩展相邻下标 1
//   第 1 层：q = [1] -> nums[1]=2 触发质数传送 g[2]=[1,2,3] -> 到达终点 3，返回 2
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 M 为数组最大值（不含全局一次筛法预处理）；空间复杂度：O(n log M)。
// ============================================================================
// clang-format on

class Solution {
    private static final int mx = 1000001;
    private static final List<Integer>[] factors = new List[mx];

    static {
        for (int i = 0; i < mx; i++) {
            factors[i] = new ArrayList<>();
        }
        // 预处理 10^6 以内每个数的所有不同质因数
        for (int i = 2; i < mx; i++) {
            if (factors[i].isEmpty()) {
                for (int j = i; j < mx; j += i) {
                    factors[j].add(i);
                }
            }
        }
    }

    public int minJumps(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 按质因数 p 收集所有能被 p 整除的数组下标
            for (int p : factors[x]) {
                g.computeIfAbsent(p, k -> new ArrayList<>()).add(i);
            }
        }
        int ans = 0;
        boolean[] vis = new boolean[n];
        vis[0] = true;
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(0);
        while (true) {
            Deque<Integer> nq = new ArrayDeque<>();
            for (int i : q) {
                if (i == n - 1) {
                    return ans;
                }
                // 获取当前值对应的质数传送列表并加入相邻下标
                List<Integer> idx = g.getOrDefault(nums[i], new ArrayList<>());
                idx.add(i + 1);
                if (i > 0) {
                    idx.add(i - 1);
                }
                for (int j : idx) {
                    if (!vis[j]) {
                        vis[j] = true;
                        nq.offer(j);
                    }
                }
                // 清空该质数的传送列表，确保每个质数至多扩展一次
                idx.clear();
            }
            q = nq;
            ans++;
        }
    }
}
