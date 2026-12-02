// clang-format off
// ============================================================================
// 2553. 分割数组中数字的数位 - 方法一：模拟
//
// 【算法思路】
// 按原顺序遍历数组 nums 中的每个正整数 x，通过不断对 10 取模和整除 10 提取出各个数位。
// 由于取模得到的数位是从低位到高位的逆序，先存入临时数组 t，再将 t 反转后依次追加到答案数组中。
//
// 【图示推演】
// 以 nums = [13, 25] 为例：
//   x = 13 -> 取模得 t = [3, 1] -> 反转得 [1, 3] -> ans = [1, 3]
//   x = 25 -> 取模得 t = [5, 2] -> 反转得 [2, 5] -> ans = [1, 3, 2, 5]
// 返回 [1, 3, 2, 5]。
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为数组中的最大值。
// 空间复杂度：O(log M)，不计返回值时临时数组最多存储单个数字的数位。
// ============================================================================
// clang-format on

class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int x : nums) {
            List<Integer> t = new ArrayList<>();
            for (; x > 0; x /= 10) {
                // 从低位到高位拆出当前数字的各位
                t.add(x % 10);
            }
            // 反转临时列表使数位按高位到低位排列
            Collections.reverse(t);
            res.addAll(t);
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < ans.length; ++i) {
            // 将结果列表转换为定长整型数组返回
            ans[i] = res.get(i);
        }
        return ans;
    }
}