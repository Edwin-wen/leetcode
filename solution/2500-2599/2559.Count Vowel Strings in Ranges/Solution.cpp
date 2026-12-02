// clang-format off
// ============================================================================
// 2559. 统计范围内的元音字符串数 - 方法一：预处理 + 二分查找
//
// 【算法思路】
// 多次查询闭区间 [l, r] 内首尾均为元音的字符串数量。
// 先遍历一遍 words，将所有满足首尾字符均为元音的下标按升序收集到数组 nums 中；
// 对每个查询 [l, r]，在有序数组 nums 中二分查找第一个 > r 的位置与第一个 >= l 的位置，
// 两者之差即为落在区间 [l, r] 内的合法下标个数。
//
// 【图示推演】
// 以 words = [「aba」, 「bcb」, 「ece」, 「aa」, 「e」], queries = [[0,2],[1,4],[1,1]] 为例：
//   满足首尾元音的下标列表 nums = [0, 2, 3, 4]
//   查询 [0, 2]：upper_bound(2)=2, lower_bound(0)=0 -> 2 - 0 = 2
//   查询 [1, 4]：upper_bound(4)=4, lower_bound(1)=1 -> 4 - 1 = 3
//   查询 [1, 1]：upper_bound(1)=1, lower_bound(1)=1 -> 1 - 1 = 0。
//
// 【复杂度分析】
// 时间复杂度：O(n + m log n)，其中 n 为 words 长度，m 为 queries 长度。
// 空间复杂度：O(n)，存储满足条件的下标数组 nums。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> vowelStrings(vector<string>& words, vector<vector<int>>& queries) {
        unordered_set<char> vowels = {'a', 'e', 'i', 'o', 'u'};
        vector<int> nums;
        for (int i = 0; i < words.size(); ++i) {
            char a = words[i][0], b = words[i].back();
            // 筛选首尾均为元音的字符串并记录其有序下标
            if (vowels.count(a) && vowels.count(b)) {
                nums.push_back(i);
            }
        }
        vector<int> ans;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            // 用 upper_bound(r) 与 lower_bound(l) 之差统计区间内合法下标数
            int cnt = upper_bound(nums.begin(), nums.end(), r) - lower_bound(nums.begin(), nums.end(), l);
            // 保存当前查询结果
            ans.push_back(cnt);
        }
        return ans;
    }
};