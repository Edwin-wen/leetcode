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
// ============================================================================

class Solution {
    countMatchingSubarrays(nums: number[], pattern: number[]): number {
        // 原地将 nums 改写为相邻元素的 1 / 0 / -1 关系序列
        for (let i = 0; i < nums.length - 1; i++) {
            if (nums[i + 1] > nums[i]) nums[i] = 1;
            else if (nums[i + 1] < nums[i]) nums[i] = -1;
            else nums[i] = 0;
        }
        nums[nums.length - 1] = 2;
        const n = nums.length;
        const m = pattern.length;
        const l: number[] = new Array(m);
        let d = 0;
        l[0] = 0;
        let i = 1;
        // 预处理 pattern 的 KMP 最长前后缀数组 l
        while (i < m) {
            if (pattern[i] === pattern[d]) {
                d++;
                l[i] = d;
                i++;
            } else {
                if (d !== 0) {
                    d = l[d - 1];
                } else {
                    l[i] = 0;
                    i++;
                }
            }
        }
        let res = 0;
        i = 0;
        let j = 0;
        while (n - i >= m - j) {
            if (pattern[j] === nums[i]) {
                j++;
                i++;
            }
            // 完整匹配一次 pattern，累加答案并按 l[j - 1] 回退
            if (j === m) {
                res++;
                j = l[j - 1];
            } else if (i < n && pattern[j] !== nums[i]) {
                if (j !== 0) j = l[j - 1];
                else i++;
            }
        }
        return res;
    }
}
function countMatchingSubarrays(nums: number[], pattern: number[]): number {
    const solution = new Solution();
    return solution.countMatchingSubarrays(nums, pattern);
}
