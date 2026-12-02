// clang-format off
// ============================================================================
// 1640. 能否连接形成数组 - 方法二：哈希表
// 【算法思路】
// 由于 pieces 中所有元素互不相同，可先用哈希表建立「子数组首元素 -> 子数组（或其下标）」的映射，将查找时间从 O(n) 降为 O(1)。
// 用指针 i 扫描 arr，若 arr[i] 不在哈希表中直接返回 false；否则取出对应子数组逐位比对，全部匹配成功则返回 true。
// 【图示推演】
// arr = [91, 4, 64, 78], pieces = [[78], [4, 64], [91]]
// 哈希表 d = {78: [78], 4: [4, 64], 91: [91]}
// i=0: d[91]=[91] 匹配 -> i=1
// i=1: d[4]=[4,64] 匹配 -> i=3
// i=3: d[78]=[78] 匹配 -> i=4 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 arr 的长度。
// 空间复杂度：O(n)，用于存储哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canFormArray(vector<int>& arr, vector<vector<int>>& pieces) {
        // 建立子数组首元素到子数组的哈希映射
        unordered_map<int, vector<int>> d;
        for (auto& p : pieces) {
            d[p[0]] = p;
        }
        for (int i = 0; i < arr.size();) {
            // 当前元素无对应子数组，直接返回 false
            if (!d.count(arr[i])) {
                return false;
            }
            for (int& v : d[arr[i]]) {
                // 逐位比对子数组与 arr 对应位置是否一致
                if (arr[i++] != v) {
                    return false;
                }
            }
        }
        return true;
    }
};