// clang-format off
// ============================================================================
// 2418. 按身高排序 - 方法二：二元组绑定排序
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
// 将每个人的身高与下标（或姓名）打包为二元组，按身高降序对二元组列表排序。
// 最后按排序后的顺序提取对应姓名组成结果数组返回。
// 【图示推演】
// 以 names = [「Mary」, 「John」, 「Emma」], heights = [180, 165, 170] 为例：
//   打包二元组：[(180, 「Mary」), (165, 「John」), (170, 「Emma」)]
//   按身高降序：[(180, 「Mary」), (170, 「Emma」), (165, 「John」)]
//   提取姓名：[「Mary」, 「Emma」, 「John」]
// 【复杂度分析】
// 时间复杂度：O(n log n)，二元组排序耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储二元组数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> sortPeople(vector<string>& names, vector<int>& heights) {
        int n = names.size();
        vector<pair<int, int>> arr;
        for (int i = 0; i < n; ++i) {
            // 存入 (-身高, 下标) 二元组以便直接升序排序实现身高降序
            arr.emplace_back(-heights[i], i);
        }
        // 对二元组数组排序
        sort(arr.begin(), arr.end());
        vector<string> ans;
        for (int i = 0; i < n; ++i) {
            // 按排好序的下标提取姓名
            ans.emplace_back(names[arr[i].second]);
        }
        return ans;
    }
};