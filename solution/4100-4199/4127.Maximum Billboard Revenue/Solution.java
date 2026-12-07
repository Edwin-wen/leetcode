// clang-format off
// ============================================================================
// 4127. 最大广告牌收益 - 方法一：动态规划 + 二分查找
//
// 【题目描述】
// 给你一个 严格递增 的整数数组 positions，其中 positions[i] 是城市 i 在一条直线上的位置，以及一个整数数组 revenue，其中 revenue[i] 是在城市 i 建造普通广告牌所能获得的收益。
//
// 同时给你两个整数 gap 和 boost。
//
// 你可以在每个城市 最多 建造一个广告牌。任意两个广告牌之间的距离必须 至少 为 gap，其中城市 i 和城市 j 之间的距离为 abs(positions[i] - positions[j])。
//
// 你 最多 可以将其中一个建造的广告牌设为 数字广告牌 。在城市 i 的数字广告牌可以获得 boost * revenue[i] 的收益，而不是 revenue[i]，但它与任何其他广告牌之间的距离必须 至少 为 2 * gap。
//
// 返回所能获得的 最大 总收益。
//
// 如果一个数组的每个元素都 严格大于 它 前一个 元素（如果存在），则称该数组是 严格递增 的。
//
// 示例 1:
//
// 输入: positions = [1,5,9], revenue = [2,3,4], gap = 4, boost = 2
//
// 输出: 10
//
// 解释:
//
// - 在 positions[2] = 9 建造一个数字广告牌，获得收益 boost * revenue[2] = 2 * 4 = 8。
//
// - 其他所有广告牌必须距离它至少 2 * gap = 8：
//
// - positions[2] - positions[1] = 9 - 5 = 4，小于 8，因此不在该城市建广告牌。
//
// - positions[2] - positions[0] = 9 - 1 = 8，可以建造广告牌。
//
// - 在 positions[0] = 1 建造一个普通广告牌，获得收益 revenue[0] = 2。
//
// - 总收益为 8 + 2 = 10。
//
// 示例 2:
//
// 输入: positions = [1,3,5], revenue = [2,6,3], gap = 2, boost = 2
//
// 输出: 12
//
// 解释:
//
// - 在 positions[1] = 3 建造一个数字广告牌，获得收益 boost * revenue[1] = 2 * 6 = 12。
//
// - 其他所有广告牌必须距离它至少 2 * gap = 4：
//
// - positions[1] - positions[0] = 3 - 1 = 2，小于 4，因此不在该城市建广告牌。
//
// - positions[2] - positions[1] = 5 - 3 = 2，小于 4，因此不在该城市建广告牌。
//
// - 总收益为 12，来自这单个广告牌。
//
// 示例 3:
//
// 输入: positions = [1,3,5], revenue = [2,3,2], gap = 2, boost = 2
//
// 输出: 7
//
// 解释:
//
// - 在所有三个城市都建造普通广告牌，这是允许的，因为不需要数字广告牌：
//
// - positions[1] - positions[0] = 3 - 1 = 2，至少为 gap = 2。
//
// - positions[2] - positions[1] = 5 - 3 = 2，至少为 gap = 2。
//
// - 总收益为 2 + 3 + 2 = 7。
//
// 提示:
//
// - 1 <= positions.length == revenue.length <= 10^5
//
// - 1 <= positions[i], revenue[i] <= 10^5
//
// - 1 <= gap, boost <= 10^5
//
// - positions 按严格递增顺序排序
//
// 【算法思路】
// 先只考虑普通广告牌（间距 >= gap）：定义 left[i+1] 为前缀 0..i 的最大收益，right[i] 为后缀 i..n-1 的最大收益。利用 positions 严格递增的性质，二分找到左侧最后一个 <= positions[i] - gap 的位置（即第一个 >= positions[i] - gap + 1 的下标 k）转移 left；对称地二分找到右侧第一个 >= positions[i] + gap 的下标 k 转移 right。
// 不建数字广告牌时答案为 left[n]。若将城市 i 设为数字广告牌（收益 boost * revenue[i]，两侧禁区半径 2 * gap），其左右合法区域相距至少 4 * gap 自动满足普通间距，分别二分出边界 l 和 r，用 left[l] + boost * revenue[i] + right[r] 更新答案。
//
// 【图示推演】
// 以 positions = [1, 5, 9], revenue = [2, 3, 4], gap = 4, boost = 2 为例：
//   普通前缀 DP: left  = [0, 2, 5, 9]（间距 4 均满足，全选得 9）
//   普通后缀 DP: right = [9, 7, 4, 0]
//   枚举数字广告牌：
//     i=2 (pos=9, 2*gap=8): 左侧 <=1 得 l=1(left[1]=2), 右侧 >=17 得 r=3(right[3]=0)
//     总收益 = 2 + 2*4 + 0 = 10 > 9 -> 最终答案 10
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，前缀 DP、后缀 DP 与枚举数字广告牌各进行 O(n) 次二分查找。
// 空间复杂度：O(n)，用于存储前后缀 DP 数组 left 和 right。
// ============================================================================
// clang-format on

class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;
        long[] left = new long[n + 1];
        long[] right = new long[n + 1];

        for (int i = 0; i < n; i++) {
            // 前缀 DP：二分找第一个 >= positions[i] - gap + 1 的下标 k，转移普通广告牌最大收益
            int k = lowerBound(positions, positions[i] - gap + 1);
            left[i + 1] = Math.max(left[i], left[k] + revenue[i]);
        }

        for (int i = n - 1; i >= 0; i--) {
            // 后缀 DP：二分找第一个 >= positions[i] + gap 的下标 k，对称转移右侧最大收益
            int k = lowerBound(positions, positions[i] + gap);
            right[i] = Math.max(right[i + 1], revenue[i] + right[k]);
        }

        long ans = left[n];
        for (int i = 0; i < n; i++) {
            // 枚举城市 i 为数字广告牌，分别二分找出距离至少 2*gap 的左右合法边界 l、r
            int l = lowerBound(positions, positions[i] - gap * 2 + 1);
            int r = lowerBound(positions, positions[i] + gap * 2);
            ans = Math.max(ans, left[l] + (long) boost * revenue[i] + right[r]);
        }
        return ans;
    }

    private int lowerBound(int[] nums, int target) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}