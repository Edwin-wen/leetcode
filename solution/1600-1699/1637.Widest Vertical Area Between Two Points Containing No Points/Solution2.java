// clang-format off
// ============================================================================
// 1637. 两点之间不包含任何点的最宽垂直区域 - 方法二：桶排序
// 【题目描述】
// 给你 n 个二维平面上的点 points ，其中 points[i] = [x_i, y_i] ，请你返回两点之间内部不包含任何点的 最宽垂直区域 的宽度。
//
// 垂直区域 的定义是固定宽度，而 y 轴上无限延伸的一块区域（也就是高度为无穷大）。 最宽垂直区域 为宽度最大的一个垂直区域。
//
// 请注意，垂直区域 边上 的点 不在 区域内。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：points = [[8,7],[9,9],[7,4],[9,7]]
// 输出：1
// 解释：红色区域和蓝色区域都是最优区域。
//
// 示例 2：
//
// 输入：points = [[3,1],[9,0],[1,0],[1,4],[5,3],[8,8]]
// 输出：3
//
// 提示：
//
// - n == points.length
//
// - 2 <= n <= 10^5
//
// - points[i].length == 2
//
// - 0 <= x_i, y_i <= 10^9
//
// 【算法思路】
// 提取所有横坐标并求出最小值 mi 与最大值 mx。由抽屉原理，n 个点的最大相邻间距至少为 d = max(1, floor((mx - mi) / (n - 1)))。
// 以 d 作为桶宽划分若干个桶，每个桶仅维护落入该桶内的最小横坐标和最大横坐标。同一桶内任意两点间距小于 d，因此最大间距必然出现在相邻两个非空桶之间。
// 顺序扫描所有非空桶，用当前桶的最小值减去上一个非空桶的最大值更新答案即可。
// 【图示推演】
// x 序列: [1, 1, 3, 5, 8, 9], n=6, mi=1, mx=9
// bucketSize = max(1, (9-1)/5) = 1, 桶号 i = (x - mi) / bucketSize
// 非空桶区间: [1,1], [3,3], [5,5], [8,8], [9,9]
// 相邻非空桶差值: 3-1=2, 5-3=2, 8-5=3, 9-8=1 -> ans = 3
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为点的数量，求最值、分桶与扫桶均为线性时间。
// 空间复杂度：O(n)，用于存放横坐标与桶数组。
// ============================================================================
// clang-format on

class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {
        int n = points.length;
        int[] nums = new int[n];
        for (int i = 0; i < n; ++i) {
            nums[i] = points[i][0];
        }
        final int inf = 1 << 30;
        int mi = inf, mx = -inf;
        for (int v : nums) {
            mi = Math.min(mi, v);
            mx = Math.max(mx, v);
        }
        // 由抽屉原理确定桶宽，保证最大间距一定跨桶出现
        int bucketSize = Math.max(1, (mx - mi) / (n - 1));
        int bucketCount = (mx - mi) / bucketSize + 1;
        int[][] buckets = new int[bucketCount][2];
        for (var bucket : buckets) {
            bucket[0] = inf;
            bucket[1] = -inf;
        }
        for (int v : nums) {
            // 将横坐标映射到对应桶并维护桶内最小、最大值
            int i = (v - mi) / bucketSize;
            buckets[i][0] = Math.min(buckets[i][0], v);
            buckets[i][1] = Math.max(buckets[i][1], v);
        }
        int prev = inf;
        int ans = 0;
        for (var bucket : buckets) {
            if (bucket[0] > bucket[1]) {
                continue;
            }
            // 计算相邻非空桶的间距并更新最大宽度
            ans = Math.max(ans, bucket[0] - prev);
            prev = bucket[1];
        }
        return ans;
    }
}