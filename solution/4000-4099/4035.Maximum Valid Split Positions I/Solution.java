// clang-format off
// ============================================================================
// 4035. 最多有效分割位置 I - 方法一：枚举删除位置 + 前后缀 GCD
// 【算法思路】
// 数组长度 n <= 1000，直接枚举被移除元素的下标 del（del = -1 表示不移除），构造剩余数组 arr 并计算得分取最大值。
// 对给定数组 arr，预处理前缀最大公约数 pre[i] 与后缀最大公约数 suf[i]，统计满足 pre[i] == suf[i + 1] 的分割位置数量即可。
// 【图示推演】
// 示例 nums = [10, 30, 15, 10]：
//   枚举 del = 2（移除 15），得 arr = [10, 30, 10]
//   pre = [10, 10, 10]，suf = [10, 10, 10]
//   i=0: pre[0]=10 == suf[1]=10；i=1: pre[1]=10 == suf[2]=10 -> 得分 2
//   取所有删除方案的最大得分，返回 2
// 【复杂度分析】
// 时间复杂度：O(n^2 log M)，枚举 O(n) 种删除方案，每次前后缀 GCD 耗时 O(n log M)。
// 空间复杂度：O(n)，用于存储剩余数组及前后缀 GCD 数组。
// ============================================================================
// clang-format on

class Solution {
    public int maxValidSplits(int[] nums) {
        int n = nums.length;
        int ans = 0;
        // 枚举被移除元素下标 del（-1 代表不移除）
        for (int del = -1; del < n; ++del) {
            int m = del == -1 ? n : n - 1;
            int[] arr = new int[m];
            for (int i = 0, j = 0; i < n; ++i) {
                if (i != del) {
                    arr[j++] = nums[i];
                }
            }
            ans = Math.max(ans, calc(arr));
        }
        return ans;
    }

    private int calc(int[] arr) {
        int m = arr.length;
        int[] pre = new int[m];
        int[] suf = new int[m];
        pre[0] = arr[0];
        // 计算前缀 GCD 与后缀 GCD 数组
        for (int i = 1; i < m; ++i) {
            pre[i] = gcd(pre[i - 1], arr[i]);
        }
        suf[m - 1] = arr[m - 1];
        for (int i = m - 2; i >= 0; --i) {
            suf[i] = gcd(suf[i + 1], arr[i]);
        }
        int ans = 0;
        for (int i = 0; i < m - 1; ++i) {
            // 判断分割位置 i 两侧 GCD 是否相等并累加得分
            if (pre[i] == suf[i + 1]) {
                ++ans;
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
