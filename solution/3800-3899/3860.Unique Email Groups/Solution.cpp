// clang-format off
// ============================================================================
// 3860. 不同邮件组 - 方法一：哈希表
//
// 【题目描述】
// 给定一个字符串数组 emails，其中每个字符串是一个有效的邮件地址。
//
// 如果两个邮件地址的 规范化 本地名称和 规范化 域名名称 都相同，则属于同一组。
//
// 规范化规则如下：
//
// - 本地名称是 '@' 符号 之前 的部分。
//
// - 忽略所有点 '.'。
//
// - 忽略第一个 '+' 之后的所有内容，如果存在的话。
//
// - 转换为小写。
//
// - 域名是 '@' 符号 后面 的部分。
//
// - 转换为小写。
//
// 返回一个整数，表示规范化后的 不同 电子邮件组的数量。
//
// 示例 1：
//
// 输入：emails = ["test.email+alex@leetcode.com", "test.e.mail+bob.cathy@leetcode.com", "testemail+david@lee.tcode.com"]
//
// 输出：2
//
// 示例：
//
// |
//
// | 邮件地址 |
// | 本地名称 |
// | 规范化本地名称 |
// | 域名 |
// | 规范化域名 |
// | 最终邮件地址 |
//
// |
//
// | test.email+alex@leetcode.com |
// | test.email+alex |
// | testemail |
// | leetcode.com |
// | leetcode.com |
// | testemail@leetcode.com |
//
// | test.e.mail+bob.cathy@leetcode.com |
// | test.e.mail+bob.cathy |
// | testemail |
// | leetcode.com |
// | leetcode.com |
// | testemail@leetcode.com |
//
// | testemail+david@lee.tcode.com |
// | testemail+david |
// | testemail |
// | lee.tcode.com |
// | lee.tcode.com |
// | testemail@lee.tcode.com |
//
// 不同的邮件地址是 ["testemail@leetcode.com", "testemail@lee.tcode.com"]。因此，答案是 2。
//
// 示例 2：
//
// 输入：emails = ["A@B.com", "a@b.com", "ab+xy@b.com", "a.b@b.com"]
//
// 输出：2
//
// 示例：
//
// |
//
// | 邮件地址 |
// | 本地名称 |
// | 规范化本地名称 |
// | 域名 |
// | 规范化域名 |
// | 最终邮件地址 |
//
// |
//
// | A@B.com |
// | A |
// | a |
// | B.com |
// | b.com |
// | a@b.com |
//
// | a@b.com |
// | a |
// | a |
// | b.com |
// | b.com |
// | a@b.com |
//
// | ab+xy@b.com |
// | ab+xy |
// | ab |
// | b.com |
// | b.com |
// | ab@b.com |
//
// | a.b@b.com |
// | a.b |
// | ab |
// | b.com |
// | b.com |
// | ab@b.com |
//
// 不同的邮件地址是 ["a@b.com", "ab@b.com"]。因此，答案是 2。
//
// 示例 3：
//
// 输入：emails = ["a.b+c.d+e@DoMain.com", "ab+xyz@domain.com", "ab@domain.com"]
//
// 输出：1
//
// 解释：
//
// |
//
// | 邮件地址 |
// | 本地名称 |
// | 规范化本地名称 |
// | 域名 |
// | 规范化域名 |
// | 最终邮件地址 |
//
// |
//
// | a.b+c.d+e@DoMain.com |
// | a.b+c.d+e |
// | ab |
// | DoMain.com |
// | domain.com |
// | ab@domain.com |
//
// | ab+xyz@domain.com |
// | ab+xyz |
// | ab |
// | domain.com |
// | domain.com |
// | ab@domain.com |
//
// | ab@domain.com |
// | ab |
// | ab |
// | domain.com |
// | domain.com |
// | ab@domain.com |
//
// 所有邮件地址规范化为 "ab@domain.com"。因此，答案是 1。
//
// 提示：
//
// - 1 <= emails.length <= 1000
//
// - 1 <= emails[i].length <= 100
//
// - emails[i] 包含大小写英文字母，数字，以及字符 '.'，'+' 和 '@'。
//
// - 每个 emails[i] 包含 恰好 一个 '@' 字符。
//
// - 所有本地名称和域名都不为空；本地名不能以 '+' 开头。
//
// - 域名以 ".com" 后缀结尾，并且在 ".com" 之前至少包含一个字符。
//
// 【算法思路】
// 按照题目给定的规范化规则，将每个邮件地址转换为标准形式，再放入哈希集合中去重。
// 具体处理步骤：以「@」为界拆分本地名与域名；对本地名先截断首个「+」及其之后的内容，再删除所有「.」并转为小写；对域名直接转为小写；最后重新拼接「本地名@域名」加入集合，集合大小即为不同邮件组数。
//
// 【图示推演】
// 输入: [「test.email+alex@leetcode.com」, 「test.e.mail+bob@leetcode.com」, 「testemail+david@lee.tcode.com」]
//   1. 「test.email+alex@leetcode.com」 -> 本地名去+去.转小写=「testemail」, 域名=「leetcode.com」 -> 「testemail@leetcode.com」
//   2. 「test.e.mail+bob@leetcode.com」 -> 本地名去+去.转小写=「testemail」, 域名=「leetcode.com」 -> 「testemail@leetcode.com」 (重复)
//   3. 「testemail+david@lee.tcode.com」 -> 本地名=「testemail」, 域名=「lee.tcode.com」 -> 「testemail@lee.tcode.com」
// 哈希集合元素个数 = 2
//
// 【复杂度分析】
// 时间复杂度：O(nm)，其中 n 为邮件数量，m 为单个邮件的平均长度。
// 空间复杂度：O(nm)，哈希集合存储所有规范化后的邮件地址。
// ============================================================================
// clang-format on

class Solution {
public:
    int uniqueEmailGroups(vector<string>& emails) {
        unordered_set<string> st;

        for (auto& email : emails) {
            // 以 @ 位置将邮件地址拆分为本地名与域名
            int atPos = email.find('@');
            string local = email.substr(0, atPos);
            string domain = email.substr(atPos + 1);

            // 截断本地名中第一个 + 及其后面的所有字符
            int plusPos = local.find('+');
            if (plusPos != string::npos) {
                local = local.substr(0, plusPos);
            }

            string cleaned;
            for (char c : local) {
                // 过滤本地名中的点号并将字符统一转为小写
                if (c != '.') {
                    cleaned += tolower(c);
                }
            }

            for (char& c : domain) {
                c = tolower(c);
            }

            // 拼接规范化后的邮件地址并加入哈希集合去重
            st.insert(cleaned + "@" + domain);
        }

        return st.size();
    }
};
