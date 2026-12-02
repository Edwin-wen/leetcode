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