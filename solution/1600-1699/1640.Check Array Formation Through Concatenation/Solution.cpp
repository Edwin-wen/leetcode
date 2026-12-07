// clang-format off
// ============================================================================
// 1640. 能否连接形成数组 - 方法一：暴力枚举
// 【题目描述】
// 给你一个整数数组 arr ，数组中的每个整数 互不相同 。另有一个由整数数组构成的数组 pieces，其中的整数也 互不相同 。请你以 任意顺序 连接 pieces 中的数组以形成 arr 。但是，不允许 对每个数组 pieces[i] 中的整数重新排序。
//
// 如果可以连接 pieces 中的数组形成 arr ，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：arr = [15,88], pieces = [[88],[15]]
// 输出：true
// 解释：依次连接 [15] 和 [88]
//
// 示例 2：
//
// 输入：arr = [49,18,16], pieces = [[16,18,49]]
// 输出：false
// 解释：即便数字相符，也不能重新排列 pieces[0]
//
// 示例 3：
//
// 输入：arr = [91,4,64,78], pieces = [[78],[4,64],[91]]
// 输出：true
// 解释：依次连接 [91]、[4,64] 和 [78]
//
// 提示：
//
// - 1 <= pieces.length <= arr.length <= 100
//
// - sum(pieces[i].length) == arr.length
//
// - 1 <= pieces[i].length <= arr.length
//
// - 1 <= arr[i], pieces[i][j] <= 100
//
// - arr 中的整数 互不相同
//
// - pieces 中的整数 互不相同（也就是说，如果将 pieces 扁平化成一维数组，数组中的所有整数互不相同）
//
// 【算法思路】
// 由于 arr 和 pieces 中所有整数互不相同，且 pieces 内部顺序不可更改，因此 arr 当前待匹配位置的首元素唯一决定了必须使用的子数组。
// 用指针 i 扫描 arr，线性遍历 pieces 找到首元素等于 arr[i] 的子数组；若找不到直接返回 false，否则逐个比对并推进指针 i。
// 【图示推演】
// arr = [91, 4, 64, 78], pieces = [[78], [4, 64], [91]]
// i=0: 查找首元素 91 -> 命中 [91], 匹配后 i=1
// i=1: 查找首元素 4  -> 命中 [4, 64], 依次比对 4, 64, 匹配后 i=3
// i=3: 查找首元素 78 -> 命中 [78], 匹配后 i=4 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为 arr 的长度，最坏情况下每次需线性查找 pieces。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canFormArray(vector<int>& arr, vector<vector<int>>& pieces) {
        for (int i = 0; i < arr.size();) {
            int k = 0;
            // 在 pieces 中线性查找首元素等于 arr[i] 的子数组
            while (k < pieces.size() && pieces[k][0] != arr[i]) {
                ++k;
            }
            // 未找到匹配的子数组，无法拼接
            if (k == pieces.size()) {
                return false;
            }
            int j = 0;
            // 逐个比对当前子数组元素并推进指针 i
            while (j < pieces[k].size() && arr[i] == pieces[k][j]) {
                ++i;
                ++j;
            }
        }
        return true;
    }
};