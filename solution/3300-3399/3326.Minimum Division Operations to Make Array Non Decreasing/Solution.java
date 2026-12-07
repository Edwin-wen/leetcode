// clang-format off
// ============================================================================
// 3326. 使数组非递减的最少除法操作次数 - 方法一：预处理 + 贪心
//
// 【算法思路】
// 对于合数 x，其最大真因数为 x / lpf[x]（其中 lpf[x] 为 x 的最小质因数），因此一次操作会将 x 变为 lpf[x]；而质数除以最大真因数 1 后保持不变。故每个元素最多只能有效操作一次（变为其最小质因数）。
// 用筛法预处理 [2, 10^6] 内每个整数的最小质因数 lpf，随后从右向左贪心遍历数组：右侧元素尽量保持较大对左侧最有利，因此仅当 nums[i] > nums[i + 1] 时才必须对 nums[i] 执行一次操作将其变为 lpf[nums[i]]。
// 若操作后仍满足 nums[i] > nums[i + 1]，则无法使数组非递减，返回 -1；否则操作次数加 1。
//
// 【图示推演】
// 以 nums = [25, 7] 为例：
//   预处理最小质因数：lpf[25] = 5, lpf[7] = 7
//   从右往左扫描 i = 0：
//     nums[0] = 25 > nums[1] = 7 -> 操作变为 lpf[25] = 5
//     此时 5 <= 7 合法，ans = 1 -> 返回 1。
//
// 【复杂度分析】
// 时间复杂度：预处理 O(M log log M)，贪心遍历 O(n)，其中 M = 10^6，n 为数组长度。
// 空间复杂度：O(M)，用于存储最小质因数表 lpf。
// ============================================================================
// clang-format on

class Solution {
    private static final int MX = (int) 1e6 + 1;
    private static final int[] LPF = new int[MX + 1];
    static {
        // 静态代码块预处理每个数的最小质因数 LPF
        for (int i = 2; i <= MX; ++i) {
            for (int j = i; j <= MX; j += i) {
                if (LPF[j] == 0) {
                    LPF[j] = i;
                }
            }
        }
    }
    public int minOperations(int[] nums) {
        int ans = 0;
        for (int i = nums.length - 2; i >= 0; i--) {
            // 从右向左贪心：若大于右侧元素则必须缩小为其最小质因数
            if (nums[i] > nums[i + 1]) {
                nums[i] = LPF[nums[i]];
                // 缩小为最小质因数后仍大于右侧，无法达成非递减
                if (nums[i] > nums[i + 1]) {
                    return -1;
                }
                ans++;
            }
        }
        return ans;
    }
}
