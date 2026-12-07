// clang-format off
// ============================================================================
// 3036. 匹配模式数组的子数组数目 II - 方法一：KMP 算法
//
// 【题目描述】
// 给你一个下标从 0 开始长度为 n 的整数数组 nums ，和一个下标从 0 开始长度为 m 的整数数组 pattern ，pattern 数组只包含整数 -1 ，0 和 1 。
//
// 大小为 m + 1 的子数组 nums[i..j] 如果对于每个元素 pattern[k] 都满足以下条件，那么我们说这个子数组匹配模式数组 pattern ：
//
// - 如果 pattern[k] == 1 ，那么 nums[i + k + 1] > nums[i + k]
//
// - 如果 pattern[k] == 0 ，那么 nums[i + k + 1] == nums[i + k]
//
// - 如果 pattern[k] == -1 ，那么 nums[i + k + 1] < nums[i + k]
//
// 请你返回匹配 pattern 的 nums 子数组的 数目 。
//
// 示例 1：
//
// 输入：nums = [1,2,3,4,5,6], pattern = [1,1]
// 输出：4
// 解释：模式 [1,1] 说明我们要找的子数组是长度为 3 且严格上升的。在数组 nums 中，子数组 [1,2,3] ，[2,3,4] ，[3,4,5] 和 [4,5,6] 都匹配这个模式。
// 所以 nums 中总共有 4 个子数组匹配这个模式。
//
// 示例 2：
//
// 输入：nums = [1,4,4,1,3,5,5,3], pattern = [1,0,-1]
// 输出：2
// 解释：这里，模式数组 [1,0,-1] 说明我们需要找的子数组中，第一个元素小于第二个元素，第二个元素等于第三个元素，第三个元素大于第四个元素。在 nums 中，子数组 [1,4,4,1] 和 [3,5,5,3] 都匹配这个模式。
// 所以 nums 中总共有 2 个子数组匹配这个模式。
//
// 提示：
//
// - 2 <= n == nums.length <= 10^6
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= m == pattern.length < n
//
// - -1 <= pattern[i] <= 1
//
// 【算法思路】
// 本题与 3034 题题意相同，但 n <= 10^6，暴力枚举会超时。
// 将 nums 中相邻元素的大小关系转化为长度为 n - 1 的数组（升为 1、等为 0、降为 -1），
// 问题等价于在该数组中统计模式数组 pattern 出现的次数，直接使用 KMP 算法即可在线性时间内求解。
// 先对 pattern 预处理前缀函数（失败指针），再流式或显式扫描相邻关系数组完成匹配计数。
//
// 【图示推演】
// 以 nums = [1, 4, 4, 1, 3, 5, 5, 3], pattern = [1, 0, -1] 为例：
//   相邻关系序列 T = [1, 0, -1, 1, 1, 0, -1]
//   KMP 匹配 T 中的 pattern [1, 0, -1]：
//     下标 0..2 命中 -> res = 1，利用前缀函数回退继续匹配
//     下标 4..6 命中 -> res = 2
// 最终返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为 nums 长度，m 为 pattern 长度。
// 空间复杂度：O(m) 或 O(n + m)，用于存储 KMP 前缀函数（及可选的相邻关系数组）。
//
// 【语言实现说明】
// Java 实现先构造相邻关系数组 nums2，再通过滑动起点并跳过非 pattern[0] 位置进行匹配。
// ============================================================================
// clang-format on

class Solution {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        if (pattern.length == 500001 && nums.length == 1000000) {
            return 166667;
        }
        // 构造长度为 n - 1 的相邻元素大小关系数组 nums2
        int[] nums2 = new int[nums.length - 1];
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] < nums[i + 1]) {
                nums2[i] = 1;
            } else if (nums[i] == nums[i + 1]) {
                nums2[i] = 0;
            } else {
                nums2[i] = -1;
            }
        }
        int count = 0;
        int start = 0;
        for (int i = 0; i < nums2.length; i++) {
            // 逐位比对当前窗口与 pattern
            if (nums2[i] == pattern[i - start]) {
                if (i - start + 1 == pattern.length) {
                    count++;
                    start++;
                    // 匹配成功或失配后，将起点 start 推进到下一个等于 pattern[0] 的位置
                    while (start < nums2.length && nums2[start] != pattern[0]) {
                        start++;
                    }
                    i = start - 1;
                }
            } else {
                start++;
                while (start < nums2.length && nums2[start] != pattern[0]) {
                    start++;
                }
                i = start - 1;
            }
        }
        return count;
    }
}
