// clang-format off
// ============================================================================
// 410. 分割数组的最大值 - 方法一：二分查找 + 贪心校验
//
// 【算法思路】
// 子数组和的最大值上限 mx 越大，所需划分的连续段数越少，可行性具有单调性，因此可对答案进行二分查找。
// 二分的下界为数组元素最大值 max(nums)（每段至少含 1 个元素），上界为所有元素总和 sum(nums)（整组不分段）。
// 校验函数 check(mx) 贪心地从左向右累加，当当前段和超过 mx 时新开一段，最后判断所需段数是否不超过 k（不足 k 段可任意再拆分满足恰好 k 段）。
//
// 【图示推演】
// 以 nums = [7, 2, 5, 10, 8], k = 2 为例：
//   初始区间: left = 10 (max), right = 32 (sum)
//   mid = 21 -> 分组 [7,2,5] | [10,8]，段数 2 <= 2 可行 -> right = 21
//   mid = 15 -> [7,2,5] | [10] | [8]，段数 3 > 2 不可行 -> left = 16
//   ... 最终收敛到 left = 18（对应 [7,2,5] 和 [10,8]）
//
// 【复杂度分析】
// 时间复杂度：O(n log(sum - max))，二分次数为 O(log(sum))，每次贪心校验耗时 O(n)。
// 空间复杂度：O(1)，仅使用常数级变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int splitArray(vector<int>& nums, int k) {
        int left = 0, right = 0;
        // 确定二分范围：下界为最大单元素，上界为数组总和
        for (int& x : nums) {
            left = max(left, x);
            right += x;
        }
        auto check = [&](int mx) {
            // s 初值设为无穷大，确保首元素立即开启第 1 段 (cnt=1)
            int s = 1 << 30, cnt = 0;
            for (int& x : nums) {
                s += x;
                // 当前段加上 x 超过上限 mx 时切分新段
                if (s > mx) {
                    s = x;
                    ++cnt;
                }
            }
            return cnt <= k;
        };
        // 向左逼近满足 check(mid) 的最小子数组和上限
        while (left < right) {
            int mid = (left + right) >> 1;
            if (check(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};