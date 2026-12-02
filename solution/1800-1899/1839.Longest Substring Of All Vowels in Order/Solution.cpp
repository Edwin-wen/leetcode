// clang-format off
// ============================================================================
// 1839. 所有元音按顺序排布的最长子字符串 - 方法一：双指针分组 + 滑动检查
//
// 【算法思路】
// 1. 使用双指针将原字符串中连续相同的字符压缩为 (字符, 连续长度) 的二元组列表 arr。
// 2. 一个「美丽子字符串」恰好对应 arr 中连续的 5 个分组，且这 5 个分组的字符依次为 'a'、'e'、'i'、'o'、'u'。
// 3. 遍历 arr 中所有长度为 5 的连续窗口，若字符依次匹配 aeiou，则用这 5 段的长度之和更新最大长度 ans。
//
// 【图示推演】
// 以 word = 「aeeeiiiioooauuuaeiou」 为例：
//   压缩分组 arr = [(a,1), (e,3), (i,4), (o,3), (a,1), (u,3), (a,1), (e,1), (i,1), (o,1), (u,1)]
//   窗口 [0..4]: a,e,i,o,a != aeiou
//   窗口 [6..10]: a,e,i,o,u == aeiou -> 长度 = 1+1+1+1+1 = 5
//   最终返回 ans = 5
//
// 【复杂度分析】
// - 时间复杂度：O(n)，双指针压缩和线性扫描分组均为 O(n)，其中 n 为字符串长度。
// - 空间复杂度：O(n)，存储压缩后的分组数组 arr。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestBeautifulSubstring(string word) {
        vector<pair<char, int>> arr;
        int n = word.size();
        for (int i = 0; i < n;) {
            int j = i;
            // 双指针找出当前连续相同字符的右边界
            while (j < n && word[j] == word[i]) ++j;
            // 记录 (字符, 连续出现次数)
            arr.push_back({word[i], j - i});
            i = j;
        }
        int ans = 0;
        for (int i = 0; i < (int) arr.size() - 4; ++i) {
            auto& [a, v1] = arr[i];
            auto& [b, v2] = arr[i + 1];
            auto& [c, v3] = arr[i + 2];
            auto& [d, v4] = arr[i + 3];
            auto& [e, v5] = arr[i + 4];
            // 检查连续 5 段是否依次为 a、e、i、o、u
            if (a == 'a' && b == 'e' && c == 'i' && d == 'o' && e == 'u') {
                // 更新美丽子字符串的最大长度
                ans = max(ans, v1 + v2 + v3 + v4 + v5);
            }
        }
        return ans;
    }
};