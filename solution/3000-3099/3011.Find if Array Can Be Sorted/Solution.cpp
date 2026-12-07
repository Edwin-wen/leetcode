// clang-format off
// ============================================================================
// 3011. 判断一个数组是否可以变为有序 - 方法一：分组循环（双指针）
// 【算法思路】
// 仅当相邻两数二进制中 1 的个数（popcount）相同时才允许交换，因此数组被天然划分为若干 popcount 相同的连续段，段内元素可任意重排，段间元素不可跨越。
// 数组能够变为非降序，当且仅当每一段的最小值不小于上一段的最大值；使用双指针逐段扫描维护本段最值 mi、mx 并与上一段最大值 preMx 比较即可。
// 【图示推演】
// 以 nums = [8, 4, 2, 30, 15] 为例：
//   段 1 (popcount=1): [8, 4, 2] -> mi=2, mx=8；preMx(0) <= 2 合法，更新 preMx=8
//   段 2 (popcount=4): [30, 15]  -> mi=15, mx=30；preMx(8) <= 15 合法，更新 preMx=30
// 所有段均满足衔接条件，返回 true。
// 【复杂度分析】
// 时间复杂度 O(n)，双指针线性扫描每个元素一次；空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canSortArray(vector<int>& nums) {
        int preMx = 0;
        int i = 0, n = nums.size();
        while (i < n) {
            int cnt = __builtin_popcount(nums[i]);
            int j = i + 1;
            int mi = nums[i], mx = nums[i];
            // 向右扩展 popcount 相同的连续段，同时记录段内最小值与最大值
            while (j < n && __builtin_popcount(nums[j]) == cnt) {
                mi = min(mi, nums[j]);
                mx = max(mx, nums[j]);
                j++;
            }
            // 若上一段最大值大于当前段最小值，则无法排成非降序
            if (preMx > mi) {
                return false;
            }
            // 更新上一段最大值为当前段最大值，并跳至下一段起点
            preMx = mx;
            i = j;
        }
        return true;
    }
};