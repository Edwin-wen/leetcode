// clang-format off
// ============================================================================
// 2059. 转化数字的最小运算数 - 方法二：BFS（分层）
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums ，该数组由 互不相同 的数字组成。另给你两个整数 start 和 goal 。
//
// 整数 x 的值最开始设为 start ，你打算执行一些运算使 x 转化为 goal 。你可以对数字 x 重复执行下述运算：
//
// 如果 0 <= x <= 1000 ，那么，对于数组中的任一下标 i（0 <= i < nums.length），可以将 x 设为下述任一值：
//
// - x + nums[i]
//
// - x - nums[i]
//
// - x ^ nums[i]（按位异或 XOR）
//
// 注意，你可以按任意顺序使用每个 nums[i] 任意次。使 x 越过 0 <= x <= 1000 范围的运算同样可以生效，但该该运算执行后将不能执行其他运算。
//
// 返回将 x = start 转化为 goal 的最小操作数；如果无法完成转化，则返回 -1 。
//
// 示例 1：
//
// 输入：nums = [2,4,12], start = 2, goal = 12
// 输出：2
// 解释：
// 可以按 2 → 14 → 12 的转化路径进行，只需执行下述 2 次运算：
// - 2 + 12 = 14
// - 14 - 2 = 12
//
// 示例 2：
//
// 输入：nums = [3,5,7], start = 0, goal = -4
// 输出：2
// 解释：
// 可以按 0 → 3 → -4 的转化路径进行，只需执行下述 2 次运算：
// - 0 + 3 = 3
// - 3 - 7 = -4
// 注意，最后一步运算使 x 超过范围 0 <= x <= 1000 ，但该运算仍然可以生效。
//
// 示例 3：
//
// 输入：nums = [2,8,16], start = 0, goal = 1
// 输出：-1
// 解释：
// 无法将 0 转化为 1
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - -10^9 <= nums[i], goal <= 10^9
//
// - 0 <= start <= 1000
//
// - start != goal
//
// - nums 中的所有整数互不相同
//
// 【算法思路】
// 与方法一相同，有效中间状态限于 [0, 1000]，但改为按层进行 BFS：每进入新一轮外层循环即令步数 ans 加 1，一次性弹出当前层的所有节点进行扩展。
// 队列中仅需存储节点值 x 而无需携带步数，辅助函数 next(x) 统一生成 x+num、x-num、x^num 所有后继状态。
// 【图示推演】
// 示例：nums = [2, 4, 12], start = 2, goal = 12
//   ans=1（第 1 层）：弹出 2 -> 生成 14 等入队
//   ans=2（第 2 层）：弹出 14 -> 生成 14-2=12 == goal -> 返回 2。
//   若队列清空仍未命中 goal，返回 -1。
// 【复杂度分析】
// 时间复杂度：O(M * n)，其中 M = 1001，n 为 nums 长度。
// 空间复杂度：O(M + n)，用于访问标记、队列及单次后继列表。
// ============================================================================
// clang-format on

class Solution {
    public int minimumOperations(int[] nums, int start, int goal) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(start);
        boolean[] vis = new boolean[1001];
        int ans = 0;
        while (!q.isEmpty()) {
            // 按层扩展队列，每层步数 ans 递增 1
            ++ans;
            for (int n = q.size(); n > 0; --n) {
                int x = q.poll();
                for (int y : next(nums, x)) {
                    // 命中 goal 直接返回当前操作数
                    if (y == goal) {
                        return ans;
                    }
                    // 仅将 [0, 1000] 内未访问状态入队继续搜索
                    if (y >= 0 && y <= 1000 && !vis[y]) {
                        vis[y] = true;
                        q.offer(y);
                    }
                }
            }
        }
        return -1;
    }

    private List<Integer> next(int[] nums, int x) {
        List<Integer> res = new ArrayList<>();
        for (int num : nums) {
            res.add(x + num);
            res.add(x - num);
            res.add(x ^ num);
        }
        return res;
    }
}