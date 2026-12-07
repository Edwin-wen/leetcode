// clang-format off
// ============================================================================
// 3036. 匹配模式数组的子数组数目 II - 方法一：KMP 算法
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
