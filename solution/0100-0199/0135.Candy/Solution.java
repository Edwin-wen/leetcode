// clang-format off
// ============================================================================
// 135. 分发糖果 - 方法一：两次遍历
//
// 【算法思路】
// 「相邻评分更高的孩子获得更多糖果」这一约束可拆解为互相独立的左右两个方向：比左邻高则至少比左邻多一颗，比右邻高则至少比右邻多一颗。
// 使用两个长度为 n 的数组 left 和 right（均初始化为 1）：先从左向右扫描，若 ratings[i] > ratings[i-1] 则令 left[i] = left[i-1] + 1；再从右向左扫描，若 ratings[i] > ratings[i+1] 则令 right[i] = right[i+1] + 1。
// 对每个孩子取 max(left[i], right[i]) 即可同时满足左右两侧的严格递增约束且保持最小糖果数，累加即得答案。
//
// 【图示推演】
// 示例：ratings = [1, 0, 2]
// 初态:  left=[1, 1, 1], right=[1, 1, 1]
// 左->右: left=[1, 1, 2]  (2 > 0 -> left[2]=left[1]+1=2)
// 右->左: right=[2, 1, 2] (1 > 0 -> right[0]=right[1]+1=2)
// 取 max: [max(1,2), max(1,1), max(2,2)] = [2, 1, 2] -> 总和 5
//
// 【复杂度分析】
// - 时间复杂度：O(n)，左右两趟遍历及最终求和各为线性时间，n 为孩子数量。
// - 空间复杂度：O(n)，使用长度为 n 的数组 left 和 right。
// ============================================================================
// clang-format on

class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] left = new int[n];
        int[] right = new int[n];
        // 每人基础分得 1 颗糖果
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        // 从左向右处理「比左边评分高」的单侧递增链
        for (int i = 1; i < n; ++i) {
            if (ratings[i] > ratings[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }
        // 从右向左处理「比右边评分高」的单侧递增链
        for (int i = n - 2; i >= 0; --i) {
            if (ratings[i] > ratings[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }
        int ans = 0;
        // 取两者最大值作为该孩子最终最少的糖果数
        for (int i = 0; i < n; ++i) {
            ans += Math.max(left[i], right[i]);
        }
        return ans;
    }
}