// clang-format off
// ============================================================================
// 2559. 统计范围内的元音字符串数 - 方法二：前缀和
//
// 【算法思路】
// 将每个字符串是否首尾均为元音映射为 0 或 1，构建长度为 n + 1 的前缀和数组 s：
// s[i] 表示前 i 个字符串中满足条件的数量（s[0] = 0）。
// 预处理完成后，任意区间查询 [l, r] 的答案均可直接通过 s[r + 1] - s[l] 在 O(1) 时间内得到。
//
// 【图示推演】
// 以 words = [「aba」, 「bcb」, 「ece」, 「aa」, 「e」] 为例：
//   0/1 标记：[1, 0, 1, 1, 1]
//   前缀和 s：[0, 1, 1, 2, 3, 4]
//   查询 [0, 2] -> s[3] - s[0] = 2 - 0 = 2
//   查询 [1, 4] -> s[5] - s[1] = 4 - 1 = 3。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，预处理前缀和 O(n)，每次查询 O(1)。
// 空间复杂度：O(n)，前缀和数组 s 占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> vowelStrings(vector<string>& words, vector<vector<int>>& queries) {
        // 使用哈希集合存放 5 个元音字母
        unordered_set<char> vowels = {'a', 'e', 'i', 'o', 'u'};
        int n = words.size();
        int s[n + 1];
        s[0] = 0;
        for (int i = 0; i < n; ++i) {
            char a = words[i][0], b = words[i].back();
            // 递推构建 0/1 前缀和数组 s
            s[i + 1] = s[i] + (vowels.count(a) && vowels.count(b));
        }
        vector<int> ans;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            // O(1) 计算区间 [l, r] 内的元音字符串数量
            ans.push_back(s[r + 1] - s[l]);
        }
        return ans;
    }
};