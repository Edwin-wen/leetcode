// clang-format off
// ============================================================================
// 2418. 按身高排序 - 方法一：下标数组排序
// 【题目描述】
// 给你一个字符串数组 names ，和一个由 互不相同 的正整数组成的数组 heights 。两个数组的长度均为 n 。
//
// 对于每个下标 i，names[i] 和 heights[i] 表示第 i 个人的名字和身高。
//
// 请按身高 降序 顺序返回对应的名字数组 names 。
//
// 示例 1：
//
// 输入：names = ["Mary","John","Emma"], heights = [180,165,170]
// 输出：["Mary","Emma","John"]
// 解释：Mary 最高，接着是 Emma 和 John 。
//
// 示例 2：
//
// 输入：names = ["Alice","Bob","Bob"], heights = [155,185,150]
// 输出：["Bob","Alice","Bob"]
// 解释：第一个 Bob 最高，然后是 Alice 和第二个 Bob 。
//
// 提示：
//
// - n == names.length == heights.length
//
// - 1 <= n <= 10^3
//
// - 1 <= names[i].length <= 20
//
// - 1 <= heights[i] <= 10^5
//
// - names[i] 由大小写英文字母组成
//
// - heights 中的所有值互不相同
//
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