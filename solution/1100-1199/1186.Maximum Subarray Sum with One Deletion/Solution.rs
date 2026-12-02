// ============================================================================
// 1186. 删除一次得到子数组最大和 - 方法一：预处理 + 枚举
// 【算法思路】
// 分别从左向右和从右向左运行 Kadane 算法：left[i] 表示以 arr[i] 结尾的最大非空子数组和，right[i] 表示以 arr[i] 开头的最大非空子数组和。
// 若不删除元素，最大和为 max(left)；若删除某个中间元素 arr[i]（1 ≤ i ≤ n - 2），左右两段拼接得到的最大和为 left[i - 1] + right[i + 1]，枚举取最大值即可。
// 【图示推演】
// 以 arr = [1, -2, 0, 3] 为例：
//   left  = [1, -1, 0, 3]（不删最大为 3）
//   right = [2,  1, 3, 3]
//   删 i=1(-2): left[0] + right[2] = 1 + 3 = 4
//   删 i=2(0) : left[1] + right[3] = -1 + 3 = 2 -> 返回 4。
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn maximum_sum(arr: Vec<i32>) -> i32 {
        let n = arr.len();
        let mut left = vec![0; n];
        let mut right = vec![0; n];
        let mut s = 0;
        for i in 0..n {
            // 正向 Kadane 预处理 left[i]
            s = (s.max(0)) + arr[i];
            left[i] = s;
        }
        s = 0;
        for i in (0..n).rev() {
            // 逆向 Kadane 预处理 right[i]
            s = (s.max(0)) + arr[i];
            right[i] = s;
        }
        let mut ans = *left.iter().max().unwrap();
        for i in 1..n - 1 {
            // 枚举删除位置 i，取 left[i-1] + right[i+1] 与不删的最大值
            ans = ans.max(left[i - 1] + right[i + 1]);
        }
        ans
    }
}
