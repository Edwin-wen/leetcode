// clang-format off
// ============================================================================
// 2284. 最多单词数的发件人 - 方法一：哈希表 + 枚举
//
// 【题目描述】
// 给你一个聊天记录，共包含 n 条信息。给你两个字符串数组 messages 和 senders ，其中 messages[i] 是 senders[i] 发出的一条 信息 。
//
// 一条 信息 是若干用单个空格连接的 单词 ，信息开头和结尾不会有多余空格。发件人的 单词计数 是这个发件人总共发出的 单词数 。注意，一个发件人可能会发出多于一条信息。
//
// 请你返回发出单词数 最多 的发件人名字。如果有多个发件人发出最多单词数，请你返回 字典序 最大的名字。
//
// 注意：
//
// - 字典序里，大写字母小于小写字母。
//
// - "Alice" 和 "alice" 是不同的名字。
//
// 示例 1：
//
// 输入：messages = ["Hello userTwooo","Hi userThree","Wonderful day Alice","Nice day userThree"], senders = ["Alice","userTwo","userThree","Alice"]
// 输出："Alice"
// 解释：Alice 总共发出了 2 + 3 = 5 个单词。
// userTwo 发出了 2 个单词。
// userThree 发出了 3 个单词。
// 由于 Alice 发出单词数最多，所以我们返回 "Alice" 。
//
// 示例 2：
//
// 输入：messages = ["How is leetcode for everyone","Leetcode is useful for practice"], senders = ["Bob","Charlie"]
// 输出："Charlie"
// 解释：Bob 总共发出了 5 个单词。
// Charlie 总共发出了 5 个单词。
// 由于最多单词数打平，返回字典序最大的名字，也就是 Charlie 。
//
// 提示：
//
// - n == messages.length == senders.length
//
// - 1 <= n <= 10^4
//
// - 1 <= messages[i].length <= 100
//
// - 1 <= senders[i].length <= 10
//
// - messages[i] 包含大写字母、小写字母和 ' ' 。
//
// - messages[i] 中所有单词都由 单个空格 隔开。
//
// - messages[i] 不包含前导和后缀空格。
//
// - senders[i] 只包含大写英文字母和小写英文字母。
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
    public String largestWordCount(String[] messages, String[] senders) {
        Map<String, Integer> cnt = new HashMap<>(senders.length);
        for (int i = 0; i < messages.length; ++i) {
            int v = 1;
            for (int j = 0; j < messages[i].length(); ++j) {
                if (messages[i].charAt(j) == ' ') {
                    // 每遇到一个空格，当前消息的单词数加 1
                    ++v;
                }
            }
            // 将当前消息单词数累加到对应发件人的计数中
            cnt.merge(senders[i], v, Integer::sum);
        }
        String ans = senders[0];
        for (var e : cnt.entrySet()) {
            String k = e.getKey();
            int v = e.getValue();
            // 优先取单词数更多者，若相等则取字典序更大者
            if (cnt.get(ans) < v || (cnt.get(ans) == v && ans.compareTo(k) < 0)) {
                ans = k;
            }
        }
        return ans;
    }
}