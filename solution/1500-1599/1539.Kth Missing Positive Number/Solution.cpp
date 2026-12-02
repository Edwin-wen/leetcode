// clang-format off
// ============================================================================
// 1539. 第 k 个缺失的正整数 - 方法一：二分查找
//
// 【算法思路】
// 1. 数组 arr 严格升序，对于下标 i，若无缺失则应为 i + 1，因此 arr[i] 之前缺失的正整数个数为 arr[i] - i - 1，该值随 i 单调不减。
// 2. 若 arr[0] > k，说明第 k 个缺失的正整数在 arr[0] 之前，直接返回 k；否则二分查找第一个满足 arr[mid] - mid - 1 >= k 的位置 left。
// 3. 此时 arr[left - 1] 之前缺失了 m = arr[left - 1] - (left - 1) - 1 个正整数（m < k），答案即为 arr[left - 1] + (k - m)。
//
// 【图示推演】
// arr = [2, 3, 4, 7, 11], k = 5
// 下标 i      : 0  1  2  3  4
// arr[i]      : 2  3  4  7  11
// 缺失数      : 1  1  1  3  6   (arr[i] - i - 1)
// 二分过程    : left=0, right=5 -> mid=2(缺失1<5) -> left=3 -> mid=4(缺失6>=5) -> right=4 -> mid=3(缺失3<5) -> left=4
// 计算答案    : arr[3] + 5 - (7 - 3 - 1) = 7 + 5 - 3 = 9
//
// 【复杂度分析】
// - 时间复杂度：O(log n)，其中 n 为数组 arr 的长度，二分查找只需对数次迭代。
// - 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int findKthPositive(vector<int>& arr, int k) {
        // 特判：若首元素已大于 k，则第 k 个缺失正整数即为 k
        if (arr[0] > k) return k;
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = (left + right) >> 1;
            // arr[mid] - mid - 1 为 arr[mid] 之前缺失的正整数个数，单调不减
            if (arr[mid] - mid - 1 >= k)
                right = mid;
            else
                left = mid + 1;
        }
        // 在 arr[left - 1] 基础上补齐剩余缺少的 k - (arr[left - 1] - (left - 1) - 1) 个数
        return arr[left - 1] + k - (arr[left - 1] - (left - 1) - 1);
    }
};