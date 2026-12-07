// clang-format off
// ============================================================================
// 3309. 连接二进制表示可形成的最大数值 - 方法一：枚举
// 【算法思路】
// 数组 nums 长度固定为 3，所有排列顺序仅有 3! = 6 种，可以直接枚举全部 6 种排列。
// 对每种排列将 3 个数转为无前导零的二进制表示并依次拼接，再解析为十进制整数，取 6 种结果中的最大值。
// 【图示推演】
// nums = [1, 2, 3] -> 二进制分别为 「1」, 「10」, 「11」
// 排列 [3, 1, 2]: 「11」 + 「1」 + 「10」 = 「11110」_2 = 30
// 排列 [3, 2, 1]: 「11」 + 「10」 + 「1」 = 「11101」_2 = 29
// 枚举全部 6 种排列，最大值为 30
// 【复杂度分析】
// 时间复杂度：O(log M)，其中 M = max(nums)，固定枚举 6 种排列。
// 空间复杂度：O(log M)，用于存储二进制位串。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;

    public int maxGoodNumber(int[] nums) {
        this.nums = nums;
        // 枚举 3 个元素的全部 6 种排列并取最大拼接值
        int ans = f(0, 1, 2);
        ans = Math.max(ans, f(0, 2, 1));
        ans = Math.max(ans, f(1, 0, 2));
        ans = Math.max(ans, f(1, 2, 0));
        ans = Math.max(ans, f(2, 0, 1));
        ans = Math.max(ans, f(2, 1, 0));
        return ans;
    }

    private int f(int i, int j, int k) {
        // 将三个数转为无前导零的二进制字符串
        String a = Integer.toBinaryString(nums[i]);
        String b = Integer.toBinaryString(nums[j]);
        String c = Integer.toBinaryString(nums[k]);
        // 拼接后按二进制解析为十进制整数
        return Integer.parseInt(a + b + c, 2);
    }
}
