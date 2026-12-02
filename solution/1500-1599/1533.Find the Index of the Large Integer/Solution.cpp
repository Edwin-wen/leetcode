// clang-format off
// ============================================================================
// 1533. 找到最大整数的索引 - 方法一：三分查找
// 【算法思路】
// 数组中仅有一个元素更大，其余元素均相等，每次比较两段等长区间的和即可缩小三分之二搜索范围。
// 将当前区间 [left, right] 近似三等分：左段 [t1, t2] 与中段 [t2+1, t3] 长度相等，调用 compareSub(t1, t2, t2+1, t3)。
// 若返回 0 则大数在右段 [t3+1, right]；返回 1 则在左段 [t1, t2]；返回 -1 则在中段 [t2+1, t3]，循环直至 left == right。
// 【图示推演】
// 以 arr = [7,7,7,7,10,7,7,7] (left=0, right=7) 为例：
//   轮 1: t1=0, t2=2, t3=5 -> 比较 [0..2] 与 [3..5] 得 -1 -> 缩小至 [3..5]
//   轮 2: t1=3, t2=3, t3=4 -> 比较 [3..3] 与 [4..4] 得 -1 -> 缩小至 [4..4]
//   left == right == 4 -> 返回 4。
// 【复杂度分析】
// 时间复杂度：O(log_3 n)，每次将区间长度缩小为原来的 1/3，最多调用约 13 次 compareSub。
// 空间复杂度：O(1)，仅使用常数级指针变量。
// ============================================================================
// clang-format on

/**
 * // This is the ArrayReader's API interface.
 * // You should not implement it, or speculate about its implementation
 * class ArrayReader {
 *   public:
 *     // Compares the sum of arr[l..r] with the sum of arr[x..y]
 *     // return 1 if sum(arr[l..r]) > sum(arr[x..y])
 *     // return 0 if sum(arr[l..r]) == sum(arr[x..y])
 *     // return -1 if sum(arr[l..r]) < sum(arr[x..y])
 *     int compareSub(int l, int r, int x, int y);
 *
 *     // Returns the length of the array
 *     int length();
 * };
 */

class Solution {
public:
    int getIndex(ArrayReader& reader) {
        int left = 0, right = reader.length() - 1;
        while (left < right) {
            // 将 [left, right] 近似三等分，保证 [t1, t2] 与 [t2+1, t3] 等长
            int t1 = left, t2 = left + (right - left) / 3, t3 = left + (right - left) / 3 * 2 + 1;
            int cmp = reader.compareSub(t1, t2, t2 + 1, t3);
            if (cmp == 0) {
                // 左右两段和相等，最大整数必在剩余右段 [t3+1, right]
                left = t3 + 1;
            } else if (cmp == 1) {
                // 左段和更大，最大整数在左段 [t1, t2]
                right = t2;
            } else {
                left = t2 + 1;
                right = t3;
            }
        }
        return left;
    }
};