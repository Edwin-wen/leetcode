// clang-format off
// ============================================================================
// 557. 反转字符串中的单词 III - 方法一：按空格分割逐词反转
//
// 【题目描述】
// 给定一个字符串 s ，你需要反转字符串中每个单词的字符顺序，同时仍保留空格和单词的初始顺序。
//
// 示例 1：
//
// 输入：s = "Let's take LeetCode contest"
// 输出："s'teL ekat edoCteeL tsetnoc"
//
// 示例 2:
//
// 输入： s = "Mr Ding"
// 输出："rM gniD"
//
// 提示：
//
// - 1 <= s.length <= 5 * 10^4
//
// - s 包含可打印的 ASCII 字符。
//
// - s 不包含任何开头或结尾空格。
//
// - s 里 至少 有一个词。
//
// - s 中的所有单词都用一个空格隔开。
//
// 【算法思路】
// 题目要求保持句子中单词的顺序和空格不变，仅将每个单词内部的字符顺序反转。
// 由于输入字符串不含首尾空格且单词间仅由单个空格分隔，先按空格将字符串切分为单词序列；
// 随后对每个单词独立执行字符串反转操作，最后再以单个空格作为分隔符拼接回完整字符串即可。
//
// 【图示推演】
// 示例：s = 「Let's take LeetCode contest」
// 按空格分割：[「Let's」, 「take」, 「LeetCode」, 「contest」]
// 逐词反转：[「s'teL」, 「ekat」, 「edoCteeL」, 「tsetnoc」]
// 空格拼接：「s'teL ekat edoCteeL tsetnoc」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符在分割、反转与拼接中至多被线性处理常数次，n 为字符串长度。
// - 空间复杂度：O(n)，用于存放切分后的单词列表或拼接结果字符串。
// ============================================================================
// clang-format on

class Solution {
public:
    string reverseWords(string s) {
        stringstream ss(s);
        string t;
        string ans;
        // 利用 stringstream 按空白符逐个提取单词并原地反转后拼入答案
        while (ss >> t) {
            reverse(t.begin(), t.end());
            ans += t;
            ans.push_back(' ');
        }
        ans.pop_back();
        return ans;
    // 弹出最后一次循环额外追加的尾部空格
    }
};
