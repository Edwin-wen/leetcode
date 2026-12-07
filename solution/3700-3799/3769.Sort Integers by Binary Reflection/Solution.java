// clang-format off
// ============================================================================
// 3769. 二进制反射排序 - 方法一：自定义排序
//
// 【算法思路】
// 定义辅助函数 f(x) 计算正整数 x 的二进制反射值：循环取出 x 的最低位 (x & 1) 追加到结果 y 的最低位（y = (y << 1) | (x & 1)），同时将 x 右移一位，直至 x 为 0。
// 由于前导零在 x 右移结束前已被自然忽略，得到的 y 恰好是反转后的十进制值。
// 对数组 nums 进行自定义排序，以二元组 (f(x), x) 为关键字升序排列即可。
//
// 【图示推演】
// 以 nums = [3, 6, 5, 8] 为例：
//   3 (11)   -> 反转 11   -> f(3) = 3, 键 (3, 3)
//   6 (110)  -> 反转 011  -> f(6) = 3, 键 (3, 6)
//   5 (101)  -> 反转 101  -> f(5) = 5, 键 (5, 5)
//   8 (1000) -> 反转 0001 -> f(8) = 1, 键 (1, 8)
// 按 (f(x), x) 升序排列结果：[8, 3, 6, 5]。
//
// 【复杂度分析】
// 时间复杂度：O(n log n * log M)，其中 n 为数组长度，M 为元素最大值，每次比较计算二进制反射需 O(log M)。
// 空间复杂度：O(log n)，为排序算法所需的栈空间（Java 装箱数组为 O(n)）。
// ============================================================================
// clang-format on

class Solution {
    public int[] sortByReflection(int[] nums) {
        int n = nums.length;
        Integer[] a = new Integer[n];
        Arrays.setAll(a, i -> nums[i]);

        Arrays.sort(a, (u, v) -> {
            int fu = f(u);
            int fv = f(v);
            // 优先按二进制反射值升序排列
            if (fu != fv) {
                return Integer.compare(fu, fv);
            }
            // 反射值相同时按原始数值升序排列
            return Integer.compare(u, v);
        });

        for (int i = 0; i < n; i++) nums[i] = a[i];
        return nums;
    }

    private int f(int x) {
        int y = 0;
        while (x != 0) {
            // 逐位取出 x 的最低二进制位并拼接到 y 的末尾
            y = (y << 1) | (x & 1);
            x >>= 1;
        }
        return y;
    }
}
