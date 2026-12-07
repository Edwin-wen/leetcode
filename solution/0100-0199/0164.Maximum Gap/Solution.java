// clang-format off
// ============================================================================
// 164. 最大间距 - 方法一：桶排序
//
// 【题目描述】
// 给定一个无序的数组 nums，返回 数组在排序之后，相邻元素之间最大的差值 。如果数组元素个数小于 2，则返回 0 。
//
// 您必须编写一个在「线性时间」内运行并使用「线性额外空间」的算法。
//
// 示例 1:
//
// 输入: nums = [3,6,9,1]
// 输出: 3
// 解释: 排序后的数组是 [1,3,6,9], 其中相邻元素 (3,6) 和 (6,9) 之间都存在最大差值 3。
//
// 示例 2:
//
// 输入: nums = [10]
// 输出: 0
// 解释: 数组元素个数小于 2，因此返回 0。
//
// 提示:
//
// - 1 <= nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^9
//
// 【算法思路】
// 设数组最小值为 mi、最大值为 mx。根据鸽巢原理，n 个数共有 n - 1 个相邻间隔，总跨度 mx - mi 分摊到 n - 1 个间隔中，
// 最大间距必然 >= ceil((mx - mi) / (n - 1)) >= max(1, floor((mx - mi) / (n - 1)))。
// 取桶宽 bucketSize = max(1, (mx - mi) / (n - 1))，同一桶内任意两数之差严格小于 bucketSize，因此最大间距绝不可能出现在同桶内部，
// 只可能出现在「某非空桶的最小值」与「前一个非空桶的最大值」之间。故每个桶只需维护 (min, max) 两个值即可在 O(n) 时间求解。
//
// 【图示推演】
// nums = [3, 6, 9, 1] -> n=4, mi=1, mx=9
//   bucketSize = max(1, (9-1)/(4-1)) = 2, 桶数 = (9-1)/2 + 1 = 5
//   分桶(idx=(v-1)/2): 桶0[1,1], 桶1[3,3], 桶2[6,6], 桶3[空], 桶4[9,9]
//   跨非空桶差值: 桶1.min-桶0.max=2, 桶2.min-桶1.max=3, 桶4.min-桶2.max=3
//   最大间距 ans = 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，计算最值、分配入桶及扫描桶各需线性时间。
// 空间复杂度：O(n)，桶数量为 (mx - mi) / bucketSize + 1 <= n。
// ============================================================================
// clang-format on

class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return 0;
        }
        int inf = 0x3f3f3f3f;
        int mi = inf, mx = -inf;
        for (int v : nums) {
            mi = Math.min(mi, v);
            mx = Math.max(mx, v);
        }
        // 由鸽巢原理得最大间距 >= (mx-mi)/(n-1)，以此设桶宽可排除桶内元素对比
        int bucketSize = Math.max(1, (mx - mi) / (n - 1));
        int bucketCount = (mx - mi) / bucketSize + 1;
        int[][] buckets = new int[bucketCount][2];
        for (var bucket : buckets) {
            bucket[0] = inf;
            bucket[1] = -inf;
        }
        for (int v : nums) {
            // 更新对应桶的最小值与最大值
            int i = (v - mi) / bucketSize;
            buckets[i][0] = Math.min(buckets[i][0], v);
            buckets[i][1] = Math.max(buckets[i][1], v);
        }
        int prev = inf;
        int ans = 0;
        for (var bucket : buckets) {
            // 跳过空桶，利用上一个非空桶的最大值与当前桶最小值求跨桶差
            if (bucket[0] > bucket[1]) {
                continue;
            }
            ans = Math.max(ans, bucket[0] - prev);
            prev = bucket[1];
        }
        return ans;
    }
}