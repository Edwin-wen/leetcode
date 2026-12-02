// clang-format off
// ============================================================================
// 2418. 按身高排序 - 方法一：下标数组排序
// 【算法思路】
// 创建一个长度为 n 的下标数组 idx（idx[i] = i），以对应的身高 heights[i] 为关键字对下标数组进行降序排序。
// 排序完成后，依次遍历 idx 中的下标 i，将 names[i] 收集到结果数组中即可。
// 【图示推演】
// 以 names = [「Mary」, 「John」, 「Emma」], heights = [180, 165, 170] 为例：
//   初始下标：idx = [0, 1, 2]
//   按 heights 降序排列 idx：idx = [0(180), 2(170), 1(165)]
//   按 idx 取姓名：[「Mary」, 「Emma」, 「John」]
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序下标数组耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储下标数组 idx。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> sortPeople(vector<string>& names, vector<int>& heights) {
        int n = names.size();
        vector<int> idx(n);
        iota(idx.begin(), idx.end(), 0);
        // 按对应身高降序排列下标数组 idx
        sort(idx.begin(), idx.end(), [&](int i, int j) { return heights[j] < heights[i]; });
        vector<string> ans;
        for (int i : idx) {
            // 按排序后的下标顺序收集姓名
            ans.push_back(names[i]);
        }
        return ans;
    }
};