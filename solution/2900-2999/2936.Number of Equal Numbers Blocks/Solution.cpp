// clang-format off
// ============================================================================
// 2936. 包含相等值数字块的数量 - 方法一：二分查找
//
// 【算法思路】
// 所有相同值的元素都是连续相邻的，因此每块在数组中对应一段连续区间。由于数组长度可达 10^15，不能线性遍历，但可以利用二分查找快速跳过整块。
// 从下标 i = 0 出发，每次将块数 ans 加 1，并在区间 [i, n) 内二分查找第一个不等于 nums.at(i) 的下标 j，令 i = j 继续向后跳，直到 i == n。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 3, 9, 9, 9, 2, 10, 10] (n=10) 为例：
//   i=0 (值 1): 二分找到首个 != 1 的下标 3 -> ans=1, i=3
//   i=3 (值 3): 二分找到首个 != 3 的下标 4 -> ans=2, i=4
//   i=4 (值 9): 二分找到首个 != 9 的下标 7 -> ans=3, i=7
//   i=7 (值 2): 跳至 8 (ans=4) -> i=8 (值 10): 跳至 10 (ans=5)，返回 5
//
// 【复杂度分析】
// 时间复杂度：O(m log n)，其中 m 为不同块的个数，n 为数组长度，每块二分耗时 O(log n)。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

/**
 * Definition for BigArray.
 * class BigArray {
 * public:
 *     BigArray(vector<int> elements);
 *     int at(long long index);
 *     long long size();
 * };
 */
class Solution {
public:
    int countBlocks(BigArray* nums) {
        int ans = 0;
        using ll = long long;
        ll n = nums->size();
        auto search = [&](ll l) {
            ll r = n;
            int x = nums->at(l);
            while (l < r) {
                ll mid = (l + r) >> 1;
                // 二分查找区间 [l, n) 中第一个不等于 x 的下标
                if (nums->at(mid) != x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            return l;
        };
        // 每跳过一个相等值块，块数 ans 加一
        for (long long i = 0; i < n; ++ans) {
            // 直接跳转到下一个不同值块的起始下标
            i = search(i);
        }
        return ans;
    }
};