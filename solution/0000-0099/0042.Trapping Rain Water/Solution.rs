// ============================================================================
// 42. 接雨水 - 方法一：动态规划
//
// 【算法思路】
// 根据木桶短板效应，下标 i 处能承接的雨水量等于其左侧最高柱与右侧最高柱的较小值，减去自身高度 height[i]。
// 用 left[i] 记录下标 i 及左侧（含自身）的最高柱高度，right[i] 记录下标 i 及右侧（含自身）的最高柱高度。
// 先通过一次遍历从左向右递推 left、同时从右向左递推 right，再累加每个位置的 min(left[i], right[i]) - height[i] 即为总雨水量。
//
// 【图示推演】
// 以 height = [4, 2, 0, 3, 2, 5] 为例：
// left  = [4, 4, 4, 4, 4, 5]  （从左向右取前缀最大值）
// right = [5, 5, 5, 5, 5, 5]  （从右向左取后缀最大值）
// water = min(left, right) - height = [0, 2, 4, 1, 2, 0]
// 累加总雨水量：0 + 2 + 4 + 1 + 2 + 0 = 9
//
// 【复杂度分析】
// 时间复杂度 O(n)：预处理前后缀最大值与累加结果各线性扫描一次。
// 空间复杂度 O(n)：需要两个长度为 n 的数组分别存储左右最高柱。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn trap(height: Vec<i32>) -> i32 {
        let n = height.len();
        let mut left: Vec<i32> = vec![0; n];
        let mut right: Vec<i32> = vec![0; n];

        // 初始化首尾位置的前缀与后缀最高柱基准
        left[0] = height[0];
        right[n - 1] = height[n - 1];

        // Initialize the left & right vector
        for i in 1..n {
            // 正向递推左侧最高柱，下一行同步逆向递推右侧最高柱
            left[i] = std::cmp::max(left[i - 1], height[i]);
            right[n - i - 1] = std::cmp::max(right[n - i], height[n - i - 1]);
        }

        let mut ans = 0;

        // Calculate the ans
        for i in 0..n {
            // 依据两侧最高柱中的较矮者确定水位并累加积水
            ans += std::cmp::min(left[i], right[i]) - height[i];
        }

        ans
    }
}
