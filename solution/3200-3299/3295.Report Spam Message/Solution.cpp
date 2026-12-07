// clang-format off
// ============================================================================
// 3295. 举报垃圾信息 - 方法一：哈希表
// 【题目描述】
// 给你一个字符串数组 message 和一个字符串数组 bannedWords。
//
// 如果数组中 至少 存在两个单词与 bannedWords 中的任一单词 完全相同，则该数组被视为 垃圾信息。
//
// 如果数组 message 是垃圾信息，则返回 true；否则返回 false。
//
// 示例 1：
//
// 输入： message = ["hello","world","leetcode"], bannedWords = ["world","hello"]
//
// 输出： true
//
// 解释：
//
// 数组 message 中的 "hello" 和 "world" 都出现在数组 bannedWords 中。
//
// 示例 2：
//
// 输入： message = ["hello","programming","fun"], bannedWords = ["world","programming","leetcode"]
//
// 输出： false
//
// 解释：
//
// 数组 message 中只有一个单词（"programming"）出现在数组 bannedWords 中。
//
// 提示：
//
// - 1 <= message.length, bannedWords.length <= 10^5
//
// - 1 <= message[i].length, bannedWords[i].length <= 15
//
// - message[i] 和 bannedWords[i] 都只由小写英文字母组成。
//
// 【算法思路】
// 将 bannedWords 中的所有禁用词存入哈希集合 s，实现 O(|w|) 平均时间复杂度的成员查询。
// 遍历 message 中的每个单词，每当命中哈希集合时将计数器 cnt 加一，一旦 cnt 达到 2 即提前返回 true，遍历结束仍不足 2 则返回 false。
// 【图示推演】
// bannedWords = [「world」, 「hello」] -> 集合 s = {「world」, 「hello」}
// 遍历 message = [「hello」, 「world」, 「leetcode」]:
//   「hello」 in s -> cnt = 1
//   「world」 in s -> cnt = 2 (>= 2, 提前返回 true)
// 【复杂度分析】
// 时间复杂度：O((n + m) * |w|)，其中 n、m 分别为 message 和 bannedWords 的长度，|w| 为单词最大长度。
// 空间复杂度：O(m * |w|)，用于存储禁用词哈希集合。
// ============================================================================
// clang-format on

class Solution {
public:
    bool reportSpam(vector<string>& message, vector<string>& bannedWords) {
        // 将所有禁用词放入哈希集合，便于快速查找
        unordered_set<string> s(bannedWords.begin(), bannedWords.end());
        int cnt = 0;
        for (const auto& w : message) {
            // 若当前词在禁用集合中且命中次数达到 2，直接返回 true
            if (s.contains(w) && ++cnt >= 2) {
                return true;
            }
        }
        return false;
    }
};
