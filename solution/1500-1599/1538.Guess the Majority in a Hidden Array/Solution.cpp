// clang-format off
// ============================================================================
// 1538. 找出隐藏数组中出现次数最多的元素 - 方法一：脑筋急转弯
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