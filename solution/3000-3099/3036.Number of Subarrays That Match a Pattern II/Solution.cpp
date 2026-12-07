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
// ============================================================================
// clang-format on

int ps[1000001];
class Solution {
public:
    int countMatchingSubarrays(vector<int>& nums, vector<int>& pattern) {
        int N = size(pattern);
        ps[0] = -1;
        ps[1] = 0;
        // 预处理 pattern 的 KMP 失配跳转表 ps
        for (int i = 2, p = 0; i <= N; ++i) {
            int x = pattern[i - 1];
            while (p >= 0 && pattern[p] != x) {
                p = ps[p];
            }
            ps[i] = ++p;
        }

        int res = 0;
        for (int i = 1, p = 0, M = size(nums); i < M; ++i) {
            int t = nums[i] - nums[i - 1];
            // 计算相邻元素大小关系并映射为 1 / 0 / -1
            t = (t > 0) - (t < 0);
            // 失配时沿 ps 跳转回退
            while (p >= 0 && pattern[p] != t) {
                p = ps[p];
            }
            // 完整匹配一次 pattern，累加答案并回退以继续查找重叠匹配
            if (++p == N) {
                ++res, p = ps[p];
            }
        }
        return res;
    }
};
