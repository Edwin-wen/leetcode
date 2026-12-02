// clang-format off
// ============================================================================
// 1064. 不动点 - 方法一：二分查找
//
// 【算法思路】
// 数组 arr 严格升序且元素为互不相同的整数，因此差值序列 arr[i] - i 随下标 i 单调非递减（因为 arr[i+1] - arr[i] >= 1）。
// 要找最小的不动点 arr[i] == i，等价于二分查找首个满足 arr[mid] >= mid 的位置：若 arr[mid] >= mid，则最小解必在 [left, mid] 中；否则只在 [mid + 1, right] 中。
// 二分收敛到 left 后，检验 arr[left] == left 是否成立，成立则返回 left，否则返回 -1。
//
// 【图示推演】
// arr = [-10, -5, 0, 3, 7] (n = 5), 差值 arr[i]-i = [-10, -6, -2, 0, 3]
// 初始 left=0, right=4:
//   mid=2: arr[2]=0 < 2  -> left = 3
//   mid=3: arr[3]=3 >= 3 -> right = 3
// 循环结束 left=3, 检查 arr[3]==3 成立 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(log n)，二分查找每次减半区间；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int fixedPoint(vector<int>& arr) {
        int left = 0, right = arr.size() - 1;
        while (left < right) {
            int mid = left + right >> 1;
            // 利用 arr[i] - i 的单调性，寻找首个满足 arr[mid] >= mid 的下标
            if (arr[mid] >= mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        // 二分收敛后验证是否真正存在不动点
        return arr[left] == left ? left : -1;
    }
};