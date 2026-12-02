// clang-format off
// ============================================================================
// 2284. 最多单词数的发件人 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 每条消息不含首尾多余空格且单词间以单个空格分隔，因此单条消息的单词数等于空格数加 1。
// 使用哈希表 cnt 累加每位发件人的总单词数，再遍历哈希表：优先选择单词数更大的发件人，若单词数相同则选择字典序更大的发件人名字。
//
// 【图示推演】
// 以 messages = [「Hello userTwooo」, 「Hi userThree」, 「Wonderful day Alice」, 「Nice day userThree」],
//    senders = [「Alice」, 「userTwo」, 「userThree」, 「Alice」] 为例：
//   累加单词数：cnt[「Alice」]=2+3=5, cnt[「userTwo」]=2, cnt[「userThree」]=3
//   遍历比较：最大值 5 对应 「Alice」 -> 返回 「Alice」。
//
// 【复杂度分析】
// 时间复杂度：O(n + L)，其中 n 为消息条数，L 为所有消息字符串的总长度。
// 空间复杂度：O(n)，用于存储哈希表 cnt。
// ============================================================================
// clang-format on

class Solution {
public:
    string largestWordCount(vector<string>& messages, vector<string>& senders) {
        unordered_map<string, int> cnt;
        for (int i = 0; i < messages.size(); ++i) {
            // 单条消息的单词数等于其中空格数加 1
            int v = count(messages[i].begin(), messages[i].end(), ' ') + 1;
            // 将当前消息的单词数累加到对应发件人名下
            cnt[senders[i]] += v;
        }
        string ans = senders[0];
        for (auto& [k, v] : cnt) {
            // 优先取单词数更多者，若相等则取字典序更大的发件人
            if (cnt[ans] < v || (cnt[ans] == v && ans < k)) {
                ans = k;
            }
        }
        return ans;
    }
};