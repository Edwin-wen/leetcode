// clang-format off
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
// clang-format on

class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int ans = -(1 << 30);
        for (int i = 0, s = 0; i < n; ++i) {
            // 正向预处理 left[i] 并同步记录不删除时的最大子数组和
            s = Math.max(s, 0) + arr[i];
            left[i] = s;
            ans = Math.max(ans, left[i]);
        }
        for (int i = n - 1, s = 0; i >= 0; --i) {
            // 逆向预处理以 i 开头的最大子数组和 right[i]
            s = Math.max(s, 0) + arr[i];
            right[i] = s;
        }
        for (int i = 1; i < n - 1; ++i) {
            // 枚举删除中间元素 arr[i] 更新最大和
            ans = Math.max(ans, left[i - 1] + right[i + 1]);
        }
        return ans;
    }
}