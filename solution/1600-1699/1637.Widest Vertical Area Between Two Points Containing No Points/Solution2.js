// ============================================================================
// 1637. 两点之间不包含任何点的最宽垂直区域 - 方法二：桶排序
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

/**
 * @param {number[][]} points
 * @return {number}
 */
var maxWidthOfVerticalArea = function (points) {
    const nums = points.map(point => point[0]);
    const inf = 1 << 30;
    const n = nums.length;
    let mi = inf;
    let mx = -inf;
    for (const x of nums) {
        mi = Math.min(mi, x);
        mx = Math.max(mx, x);
    }
    // 由抽屉原理确定桶宽，保证最大间距一定跨桶出现
    const bucketSize = Math.max(1, Math.floor((mx - mi) / (n - 1)));
    const bucketCount = Math.floor((mx - mi) / bucketSize) + 1;
    const buckets = new Array(bucketCount).fill(0).map(() => [inf, -inf]);
    for (const x of nums) {
        // 计算横坐标所属桶号并更新桶内最值
        const i = Math.floor((x - mi) / bucketSize);
        buckets[i][0] = Math.min(buckets[i][0], x);
        buckets[i][1] = Math.max(buckets[i][1], x);
    }
    let prev = inf;
    let ans = 0;
    for (const [left, right] of buckets) {
        if (left > right) {
            continue;
        }
        // 用当前非空桶最小值减去前一非空桶最大值更新答案
        ans = Math.max(ans, left - prev);
        prev = right;
    }
    return ans;
};
