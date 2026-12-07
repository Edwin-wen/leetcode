// clang-format off
// ============================================================================
// 3991. 使用前缀反转对数组进行排序 - 方法一：BFS
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums，其中 nums 是区间 [0, n - 1] 内整数的一个 排列。
//
// 另给你一个整数数组 pre，其中每个 pre[i] 都是一个合法的 前缀 长度。
//
// 一次操作中，你可以从 pre 中选择任意一个长度 x，并将 nums 的前 x 个元素翻转。
//
// 例如，对数组 [4, 1, 2, 3] 执行一次长度为 3 的前缀翻转后，结果为 [2, 1, 4, 3]。
//
// 返回将 nums 按升序排序所需的最少操作次数。如果无法完成排序，则返回 -1。
//
// 示例 1：
//
// 输入： nums = [2,0,1], pre = [2,3]
//
// 输出： 2
//
// 解释：
//
// - 先翻转前 pre[1] = 3 个元素，得到 nums = [1, 0, 2]。
//
// - 然后翻转前 pre[0] = 2 个元素，得到 nums = [0, 1, 2]。
//
// - 因此，将数组排序所需的最少前缀翻转次数为 2。
//
// 示例 2：
//
// 输入： nums = [1,0,2], pre = [1,3]
//
// 输出： -1
//
// 解释：
//
// 无法仅使用给定的前缀长度对数组进行排序，因此答案为 -1。
//
// 示例 3：
//
// 输入： nums = [0,1], pre = [2]
//
// 输出： 0
//
// 解释：
//
// 由于 nums 已经按升序排列，因此无需进行任何前缀翻转操作，答案为 0。
//
// 约束条件：
//
// - 1 <= n == nums.length <= 8
//
// - 0 <= nums[i] <= n - 1
//
// - 1 <= pre.length <= n
//
// - 1 <= pre[i] <= n
//
// - nums 是由 0 到 n - 1 所有整数组成的一个排列。
//
// - pre 中的所有整数 互不相同。
//
// 【算法思路】
// 由于数组长度 n <= 8，排列的状态总数至多为 8! = 40320，且每次操作代价均为 1，可将每个排列视为图中的一个节点，通过广度优先搜索（BFS）求从初始排列到升序目标排列 [0, 1, ..., n-1] 的最短步数。
// 每次从队列取出当前排列，枚举 pre 中的每个合法前缀长度 x 并翻转前 x 个元素得到新状态；为高效判重，将排列编码为 8 进制整数（或 Python 元组）存入访问集合 vis，首次到达目标状态即返回当前步数，队列为空则返回 -1。
// 【图示推演】
// 示例：nums = [2, 0, 1], pre = [2, 3], target = [0, 1, 2]
// 第 0 层：[2, 0, 1]
// 第 1 层（由 [2, 0, 1] 扩展）：
//   翻转前 2 个 -> [0, 2, 1]（入队）
//   翻转前 3 个 -> [1, 0, 2]（入队）
// 第 2 层（由 [1, 0, 2] 扩展）：
//   翻转前 2 个 -> [0, 1, 2] == target，返回最少操作次数 2。
// 【复杂度分析】
// 时间复杂度 O(n! * m * n)，空间复杂度 O(n! * n)，其中 n 为数组长度，m 为 pre 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int sortArray(int[] nums, int[] pre) {
        int n = nums.length;

        int target = 0;
        for (int i = 0; i < n; i++) {
            // 将目标排列 [0..n-1] 编码为 8 进制整数
            target = target * 8 + i;
        }

        int start = 0;
        for (int x : nums) {
            start = start * 8 + x;
        }

        if (start == target) {
            return 0;
        }

        Set<Integer> vis = new HashSet<>();
        vis.add(start);

        Deque<int[]> q = new ArrayDeque<>();
        Deque<Integer> dist = new ArrayDeque<>();
        q.offer(nums.clone());
        dist.offer(0);

        while (!q.isEmpty()) {
            int[] state = q.poll();
            int d = dist.poll();
            int nd = d + 1;

            for (int x : pre) {
                int[] nxt = state.clone();

                // 双指针原地翻转拷贝数组的前 x 个元素
                int l = 0, r = x - 1;
                while (l < r) {
                    int t = nxt[l];
                    nxt[l] = nxt[r];
                    nxt[r] = t;
                    l++;
                    r--;
                }

                int key = 0;
                for (int v : nxt) {
                    key = key * 8 + v;
                }

                // 到达目标排列，BFS 保证当前步数 nd 最少
                if (key == target) {
                    return nd;
                }

                // 未访问过的状态标记入集合并入队
                if (vis.add(key)) {
                    q.offer(nxt);
                    dist.offer(nd);
                }
            }
        }

        return -1;
    }
}