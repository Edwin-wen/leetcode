// clang-format off
// ============================================================================
// 1031. 两个无重叠子数组的最大和 - 方法一：前缀和 + 枚举
//
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 firstLen 和 secondLen，请你找出并返回两个无重叠 子数组 中元素的最大和，长度分别为 firstLen 和 secondLen 。
//
// 长度为 firstLen 的子数组可以出现在长为 secondLen 的子数组之前或之后，但二者必须是无重叠。
//
// 子数组是数组的一个 连续 部分。
//
// 示例 1：
//
// 输入：nums = [0,6,5,2,2,5,1,9,4], firstLen = 1, secondLen = 2
// 输出：20
// 解释：子数组的一种选择中，[9] 长度为 1，[6,5] 长度为 2。
//
// 示例 2：
//
// 输入：nums = [3,8,1,3,2,1,8,9,0], firstLen = 3, secondLen = 2
// 输出：29
// 解释：子数组的一种选择中，[3,8,1] 长度为 3，[8,9] 长度为 2。
//
// 示例 3：
//
// 输入：nums = [2,1,5,6,0,9,5,0,3,8], firstLen = 4, secondLen = 3
// 输出：31
// 解释：子数组的一种选择中，[5,6,0,9] 长度为 4，[0,3,8] 长度为 3。
//
// 提示：
//
// - 1 <= firstLen, secondLen <= 1000
//
// - 2 <= firstLen + secondLen <= 1000
//
// - firstLen + secondLen <= nums.length <= 1000
//
// - 0 <= nums[i] <= 1000
//
// 【算法思路】
// 先预处理前缀和数组 s，使任意定长子数组和可在 O(1) 时间内求得。两个无重叠子数组的相对位置只有两种：firstLen 在左、secondLen 在右，或反之。
// 分别对两种相对位置扫描右段子数组的左端点 i，同时用变量 t 动态维护 i 左侧所有合法左段子数组的最大和，将 t 与当前右段和相加即可更新全局最大值。
//
// 【图示推演】
// 示例：nums = [0,6,5,2,2,5,1,9,4], firstLen=1, secondLen=2
// 情形 1（长 1 在左，长 2 在右）：扫描右段 [i, i+1]，t 维护左侧最大单元素
// 情形 2（长 2 在左，长 1 在右）：扫描右段 [i]，t 维护左侧最大长 2 子数组
// i=7 时，左侧最大长 2 为 [6,5]=11，右侧长 1 为 [9]=9 => 11+9=20
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组长度，预处理前缀和与两次线性扫描均为 O(n)。
// - 空间复杂度：O(n)，用于存储前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int n = nums.length;
        int[] s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 构建前缀和数组，s[i] 表示前 i 个元素之和
            s[i + 1] = s[i] + nums[i];
        }
        int ans = 0;
        for (int i = firstLen, t = 0; i + secondLen - 1 < n; ++i) {
            // 情形一：t 维护位置 i 左侧长度为 firstLen 的最大子数组和
            t = Math.max(t, s[i] - s[i - firstLen]);
            ans = Math.max(ans, t + s[i + secondLen] - s[i]);
        }
        for (int i = secondLen, t = 0; i + firstLen - 1 < n; ++i) {
            // 情形二：t 维护位置 i 左侧长度为 secondLen 的最大子数组和
            t = Math.max(t, s[i] - s[i - secondLen]);
            ans = Math.max(ans, t + s[i + firstLen] - s[i]);
        }
        return ans;
    }
}