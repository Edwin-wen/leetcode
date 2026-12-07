// clang-format off
// ============================================================================
// 1538. 找出隐藏数组中出现次数最多的元素 - 方法一：脑筋急转弯
// 【题目描述】
// 给定一个整数数组 nums，且 nums 中的所有整数都为 0 或 1。你不能直接访问这个数组，你需要使用 API ArrayReader ，该 API 含有下列成员函数：
//
// - int query(int a, int b, int c, int d)：其中 0 <= a < b < c < d < ArrayReader.length() 。此函数查询以这四个参数为下标的元素并返回：
//
// - 4 : 当这四个元素相同（0 或 1）时。
//
// - 2 : 当其中三个元素的值等于 0 且一个元素等于 1 时，或当其中三个元素的值等于 1 且一个元素等于 0 时。
//
// - 0 : 当其中两个元素等于 0 且两个元素等于 1 时。
//
// - int length()：返回数组的长度。
//
// 你可以调用 query() 最多 2 * n 次，其中 n 等于 ArrayReader.length()。
//
// 返回 nums 中出现次数最多的值的任意索引，若所有的值出现次数均相同，返回 -1。
//
// 示例 1：
//
// 输入: nums = [0,0,1,0,1,1,1,1]
// 输出: 5
// 解释: API 的调用情况如下：
// reader.length() // 返回 8，因为隐藏数组中有 8 个元素。
// reader.query(0,1,2,3) // 返回 2，查询元素 nums[0], nums[1], nums[2], nums[3] 间的比较。
//  // 三个元素等于 0 且一个元素等于 1 或出现相反情况。
// reader.query(4,5,6,7) // 返回 4，因为 nums[4], nums[5], nums[6], nums[7] 有相同值。
// 我们可以推断，最常出现的值在最后 4 个元素中。
// 索引 2, 4, 6, 7 也是正确答案。
//
// 示例 2:
//
// 输入: nums = [0,0,1,1,0]
// 输出: 0
//
// 示例 3:
//
// 输入: nums = [1,0,1,0,1,0,1,0]
// 输出: -1
//
// 提示:
//
// - 5 <= nums.length <= 10^5
//
// - 0 <= nums[i] <= 1
//
// 进阶：要找到出现次数最多的元素，需要至少调用 query() 多少次？
//
// 【算法思路】
// 数组仅含 0 和 1，以 nums[3] 为基准类（计数 a = 1），另一类计数 b = 0 并用 k 记录任意一个异类下标。
// 先查询 x = query(0,1,2,3)；对 i = 4..n-1，比较 query(0,1,2,i) 与 x 是否相等即可判断 nums[i] 与 nums[3] 是否同类。
// 同理以 y = query(0,1,2,4) 为基准，分别查询去掉 0、1、2 换入 3 的结果与 y 比较，从而确定下标 0、1、2 与 3 的同类关系；最后比较 a 与 b 返回 3、k 或 -1。
// 【图示推演】
// 以 nums = [0, 0, 1, 0, 1, 1, 1, 1] 为例，基准 nums[3] = 0：
//   x = query(0,1,2,3) = 2; 遍历 i=4..7: 均 != x -> a=1, b=4, k=7
//   y = query(0,1,2,4) = 0; 分别与 3 比较: 下标 0,1 同类(a=3), 下标 2 异类(b=5, k=2)
//   最终 a=3 < b=5 -> 返回异类下标 k=2（对应多数值 1）。
// 【复杂度分析】
// 时间复杂度：O(n)，共调用约 n 次 query，满足 <= 2n 的限制。
// 空间复杂度：O(1)，仅使用常数级计数变量。
// ============================================================================
// clang-format on

/**
 * // This is the ArrayReader's API interface.
 * // You should not implement it, or speculate about its implementation
 * class ArrayReader {
 *   public:
 *     // Compares 4 different elements in the array
 *     // return 4 if the values of the 4 elements are the same (0 or 1).
 *     // return 2 if three elements have a value equal to 0 and one element has value equal to 1 or vice versa.
 *     // return 0 : if two element have a value equal to 0 and two elements have a value equal to 1.
 *     int query(int a, int b, int c, int d);
 *
 *     // Returns the length of the array
 *     int length();
 * };
 */

class Solution {
public:
    int guessMajority(ArrayReader& reader) {
        int n = reader.length();
        // 以 query(0,1,2,3) 为基准判断后续元素与 nums[3] 是否同类
        int x = reader.query(0, 1, 2, 3);
        int a = 1, b = 0;
        int k = 0;
        for (int i = 4; i < n; ++i) {
            // 返回值相同说明 nums[i] 与 nums[3] 同类，否则归入异类并记录下标 k
            if (reader.query(0, 1, 2, i) == x) {
                ++a;
            } else {
                ++b;
                k = i;
            }
        }

        // 以 query(0,1,2,4) 为基准，将下标 0、1、2 逐一替换为 3 来判断同类关系
        int y = reader.query(0, 1, 2, 4);
        if (reader.query(1, 2, 3, 4) == y) {
            ++a;
        } else {
            ++b;
            k = 0;
        }
        if (reader.query(0, 2, 3, 4) == y) {
            ++a;
        } else {
            ++b;
            k = 1;
        }
        if (reader.query(0, 1, 3, 4) == y) {
            ++a;
        } else {
            ++b;
            k = 2;
        }
        if (a == b) {
            return -1;
        }
        return a > b ? 3 : k;
    }
};