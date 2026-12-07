// clang-format off
// ============================================================================
// 3464. 正方形上的点之间的最大距离 - 方法一：二分答案 + 坐标映射 + 贪心
// 【算法思路】
// 1. 将正方形边界上的二维点顺时针映射到一维区间 [0, 4*side) 并升序排序，使边界上的弧长距离转化为一维差值。
// 2. 二分最小距离 mid：验证时枚举每个点作为起点 start，限制终点不超过 start + 4*side - mid 以保证首尾闭环距离，贪心用二分查找连续跳 k-1 步。
// 【图示推演】
// 以 side = 2, points = [[0,2],[2,0],[2,2],[0,0]], k = 4 为例：
//   顺时针映射：[0,0]->0, [0,2]->2, [2,2]->4, [2,0]->6，排序得 nums = [0, 2, 4, 6]
//   验证 lo = 2：start = 0，end = 0 + 8 - 2 = 6
//   贪心跳 3 步：0 -> 2 -> 4 -> 6（均 <= end），可行！
//   二分收敛于最大最小距离 2
// 【复杂度分析】
// 时间复杂度：O(n * k * log n * log(side))，其中 n 为点数；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int side;
    private long[] nums;
    private int k;

    public int maxDistance(int side, int[][] points, int k) {
        this.side = side;
        this.k = k;
        int n = points.length;
        this.nums = new long[n];
        for (int i = 0; i < n; i++) {
            int x = points[i][0];
            int y = points[i][1];
            // 按顺时针方向将正方形四条边上的点映射到 [0, 4*side)
            if (x == 0) {
                nums[i] = (long) y;
            } else if (y == side) {
                nums[i] = (long) side + x;
            } else if (x == side) {
                nums[i] = (long) side * 3 - y;
            } else {
                nums[i] = (long) side * 4 - x;
            }
        }
        Arrays.sort(nums);

        int l = 1, r = side;
        while (l < r) {
            // 二分上界，寻找满足 check(mid) 的最大最小距离
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int lo) {
        long total = (long) side * 4;
        for (int i = 0; i < nums.length; i++) {
            long start = nums[i];
            // 限制终点不超过 start + 4*side - lo，保证末点绕回起点的距离 >= lo
            long end = start + total - lo;
            long cur = start;
            boolean ok = true;
            for (int j = 0; j < k - 1; j++) {
                long target = cur + lo;
                // 贪心二分查找下一个距离当前位置至少为 lo 的点
                int idx = lowerBound(nums, target);
                if (idx == nums.length || nums[idx] > end) {
                    ok = false;
                    break;
                }
                cur = nums[idx];
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }

    private int lowerBound(long[] arr, long target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = (left + right) >>> 1;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
