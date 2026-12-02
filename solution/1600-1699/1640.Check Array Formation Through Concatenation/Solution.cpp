// clang-format off
// ============================================================================
// 1640. 能否连接形成数组 - 方法一：暴力枚举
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