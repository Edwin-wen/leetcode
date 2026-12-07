// clang-format off
// ============================================================================
// 3661. 可以被机器人摧毁的最大墙壁数目 - 方法二：动态规划
// 【题目描述】
// 一条无限长的直线上分布着一些机器人和墙壁。给你整数数组 robots ，distance 和 walls：
//
// - robots[i] 是第 i 个机器人的位置。
//
// - distance[i] 是第 i 个机器人的子弹可以行进的 最大 距离。
//
// - walls[j] 是第 j 堵墙的位置。
//
// 每个机器人有 一颗 子弹，可以向左或向右发射，最远距离为 distance[i] 米。
//
// 子弹会摧毁其射程内路径上的每一堵墙。机器人是固定的障碍物：如果子弹在到达墙壁前击中另一个机器人，它会 立即 在该机器人处停止，无法继续前进。
//
// 返回机器人可以摧毁墙壁的 最大 数量。
//
// 注意：
//
// - 墙壁和机器人可能在同一位置；该位置的墙壁可以被该位置的机器人摧毁。
//
// - 机器人不会被子弹摧毁。
//
// 示例 1:
//
// 输入: robots = [4], distance = [3], walls = [1,10]
//
// 输出: 1
//
// 解释:
//
// - robots[0] = 4 向 左 发射，distance[0] = 3，覆盖范围 [1, 4]，摧毁了 walls[0] = 1。
//
// - 因此，答案是 1。
//
// 示例 2:
//
// 输入: robots = [10,2], distance = [5,1], walls = [5,2,7]
//
// 输出: 3
//
// 解释:
//
// - robots[0] = 10 向 左 发射，distance[0] = 5，覆盖范围 [5, 10]，摧毁了 walls[0] = 5 和 walls[2] = 7。
//
// - robots[1] = 2 向 左 发射，distance[1] = 1，覆盖范围 [1, 2]，摧毁了 walls[1] = 2。
//
// - 因此，答案是 3。
//
// 示例 3:
//
// 输入: robots = [1,2], distance = [100,1], walls = [10]
//
// 输出: 0
//
// 解释:
//
// 在这个例子中，只有 robots[0] 能够到达墙壁，但它向 右 的射击被 robots[1] 挡住了，因此答案是 0。
//
// 提示:
//
// - 1 <= robots.length == distance.length <= 10^5
//
// - 1 <= walls.length <= 10^5
//
// - 1 <= robots[i], walls[j] <= 10^9
//
// - 1 <= distance[i] <= 10^5
//
// - robots 中的所有值都是 互不相同 的
//
// - walls 中的所有值都是 互不相同 的
//
// 【算法思路】
// 为避免大规模数据下递归深度达到 n 导致栈溢出，将记忆化搜索改写为自底向上的迭代动态规划。定义 f[i][j] 表示处理完前 i + 1 个机器人、且第 i + 1 个机器人发射方向为 j（0 左 / 1 右）时的最大摧毁墙壁数。
// 按 i 从 0 到 n - 1 依次递推：向左发射时由 f[i - 1][0] 加上 [left, pos[i]] 的墙数转移；向右发射时根据 j 截断右界避免与第 i + 1 个机器人向左射程重叠，由 f[i - 1][1] 加上 [pos[i], right] 的墙数转移，最终返回 f[n - 1][1]。
// 【图示推演】
// 按机器人位置升序迭代填表 f[i][0..1]：
//   i=0: f[0][0] 与 f[0][1] 分别取向左/向右射程内墙数最大值
//   i>0: f[i][j] = max(f[i-1][0] + count(left..pos[i]), f[i-1][1] + count(pos[i]..right(j)))
//   最终答案：f[n-1][1]
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m + n log m)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int maxWalls(int[] robots, int[] distance, int[] walls) {
        int n = robots.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = robots[i];
            arr[i][1] = distance[i];
        }
        Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
        Arrays.sort(walls);
        int[][] f = new int[n][2];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < 2; ++j) {
                int left = arr[i][0] - arr[i][1];
                if (i > 0) {
                    // 向左发射时被左侧相邻机器人阻挡，左界不越过 arr[i-1][0] + 1
                    left = Math.max(left, arr[i - 1][0] + 1);
                }
                int l = lowerBound(walls, left);
                int r = lowerBound(walls, arr[i][0] + 1);
                int ans = (i > 0 ? f[i - 1][0] : 0) + (r - l);
                int right = arr[i][0] + arr[i][1];
                if (i + 1 < n) {
                    if (j == 0) {
                        // 若右侧机器人向左发射(j==0)，截断右界避免重复统计重叠区间的墙
                        right = Math.min(right, arr[i + 1][0] - arr[i + 1][1] - 1);
                    } else {
                        right = Math.min(right, arr[i + 1][0] - 1);
                    }
                }
                l = lowerBound(walls, arr[i][0]);
                r = lowerBound(walls, right + 1);
                // 自底向上递推 f[i][j]，取向左与向右发射的最大值
                ans = Math.max(ans, (i > 0 ? f[i - 1][1] : 0) + (r - l));
                f[i][j] = ans;
            }
        }
        return f[n - 1][1];
    }

    private int lowerBound(int[] arr, int target) {
        int idx = Arrays.binarySearch(arr, target);
        if (idx < 0) {
            return -idx - 1;
        }
        return idx;
    }
}
