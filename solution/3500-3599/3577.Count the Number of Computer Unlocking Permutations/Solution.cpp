// clang-format off
// ============================================================================
// 3577. 统计计算机解锁顺序排列数 - 方法一：脑筋急转弯
//
// 【算法思路】
// 计算机 0 初始已解锁，任意计算机 i (> 0) 只能由编号 j < i 且 complexity[j] < complexity[i] 的已解锁计算机解锁。
// 若存在某个 i > 0 满足 complexity[i] <= complexity[0]，则该计算机永远无法被解锁（因为无法从 0 推导到严格小于等于它的复杂度），直接返回 0。
// 否则所有 i > 0 均满足 complexity[0] < complexity[i]，计算机 0 可以直接解锁其余所有计算机，故 {1, ..., n-1} 的任意排列均合法，共有 (n - 1)! 种，边遍历边取模累乘即可。
//
// 【图示推演】
// 以 complexity = [1, 2, 3] 为例：
// 初始：0 已解锁，complexity[0] = 1, ans = 1
// i = 1: complexity[1] = 2 > 1 -> ans = 1 * 1 = 1
// i = 2: complexity[2] = 3 > 1 -> ans = 1 * 2 = 2
// 合法解锁排列：[0, 1, 2] 与 [0, 2, 1]，共 2! = 2 种
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPermutations(vector<int>& complexity) {
        const int mod = 1e9 + 7;
        long long ans = 1;
        for (int i = 1; i < complexity.size(); ++i) {
            // 若存在复杂度不大于 0 号机器的计算机，则无法解锁，直接返回 0
            if (complexity[i] <= complexity[0]) {
                return 0;
            }
            // 累乘计算 (n - 1)! 并对 10^9 + 7 取模
            ans = ans * i % mod;
        }
        return ans;
    }
};