// clang-format off
// ============================================================================
// 3661. 可以被机器人摧毁的最大墙壁数目 - 方法二：动态规划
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
