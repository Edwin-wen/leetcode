// clang-format off
// ============================================================================
// 3661. 可以被机器人摧毁的最大墙壁数目 - 方法一：记忆化搜索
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
// 将机器人按位置升序排序，墙壁位置也升序排序。定义 dfs(i, j) 表示决策前 i + 1 个机器人、且第 i + 1 个机器人发射方向为 j（0 表示向左，1 表示向右）时最多可摧毁的墙壁数。
// 对于第 i 个机器人：若向左发射，有效射程左界被第 i - 1 个机器人阻挡，用二分统计 [left, pos[i]] 内的墙数并加上 dfs(i - 1, 0)；若向右发射，右界不仅被第 i + 1 个机器人阻挡，当 j == 0 时还需扣除第 i + 1 个机器人向左已摧毁的区间避免重复计数，统计 [pos[i], right] 内墙数并加上 dfs(i - 1, 1)，取两者最大值并记忆化。
// 【图示推演】
// 示例 robots=[2,10], dist=[1,5], walls=[2,5,7]：
//   dfs(1, 1): 机器人10 向左射程 [5,10] 毁墙 {5,7}(2面) + dfs(0, 0)
//   dfs(0, 0): 机器人2 向左射程 [1,2] 毁墙 {2}(1面) + dfs(-1, 0) = 1
//   合计 2 + 1 = 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O((n + m) log m + n log n)，排序及每次状态转移在 walls 上二分；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int[][] arr;
    private int[] walls;
    private int n;

    public int maxWalls(int[] robots, int[] distance, int[] walls) {
        n = robots.length;
        arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = robots[i];
            arr[i][1] = distance[i];
        }
        Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
        Arrays.sort(walls);
        this.walls = walls;
        f = new Integer[n][2];
        return dfs(n - 1, 1);
    }

    private int dfs(int i, int j) {
        if (i < 0) {
            return 0;
        }
        if (f[i][j] != null) {
            return f[i][j];
        }

        int left = arr[i][0] - arr[i][1];
        if (i > 0) {
            // 向左发射时被左侧相邻机器人阻挡，左界不越过 arr[i-1][0] + 1
            left = Math.max(left, arr[i - 1][0] + 1);
        }
        int l = lowerBound(walls, left);
        int r = lowerBound(walls, arr[i][0] + 1);
        int ans = dfs(i - 1, 0) + (r - l);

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
        // 在向左发射与向右发射两种选择中取最大摧毁墙数并记忆化
        ans = Math.max(ans, dfs(i - 1, 1) + (r - l));
        return f[i][j] = ans;
    }

    private int lowerBound(int[] arr, int target) {
        int idx = Arrays.binarySearch(arr, target);
        if (idx < 0) {
            return -idx - 1;
        }
        return idx;
    }
}
