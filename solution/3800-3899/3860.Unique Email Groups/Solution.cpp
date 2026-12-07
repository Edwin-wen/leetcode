// clang-format off
// ============================================================================
// 3860. 不同邮件组 - 方法一：哈希表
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
