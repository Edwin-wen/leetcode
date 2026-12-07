// clang-format off
// ============================================================================
// 929. 独特的电子邮件地址 - 方法一：哈希表
//
// 【题目描述】
// 每个 有效电子邮件地址 都由一个 本地名 和一个 域名 组成，以 '@' 符号分隔。除小写字母之外，电子邮件地址还可以含有一个或多个 '.' 或 '+' 。
//
// - 例如，在 alice@leetcode.com中， alice 是 本地名 ，而 leetcode.com 是 域名 。
//
// 如果在电子邮件地址的 本地名 部分中的某些字符之间添加句点（'.'），则发往那里的邮件将会转发到本地名中没有点的同一地址。请注意，此规则 不适用于域名 。
//
// - 例如，"alice.z@leetcode.com” 和 “alicez@leetcode.com” 会转发到同一电子邮件地址。
//
// 如果在 本地名 中添加加号（'+'），则会忽略第一个加号后面的所有内容。这允许过滤某些电子邮件。同样，此规则 不适用于域名 。
//
// - 例如 m.y+name@email.com 将转发到 my@email.com。
//
// 可以同时使用这两个规则。
//
// 给你一个字符串数组 emails，我们会向每个 emails[i] 发送一封电子邮件。返回实际收到邮件的不同地址数目。
//
// 示例 1：
//
// 输入：emails = ["test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"]
// 输出：2
// 解释：实际收到邮件的是 "testemail@leetcode.com" 和 "testemail@lee.tcode.com"。
//
// 示例 2：
//
// 输入：emails = ["a@leetcode.com","b@leetcode.com","c@leetcode.com"]
// 输出：3
//
// 提示：
//
// - 1 <= emails.length <= 100
//
// - 1 <= emails[i].length <= 100
//
// - emails[i] 由小写英文字母、'+'、'.' 和 '@' 组成
//
// - 每个 emails[i] 都包含有且仅有一个 '@' 字符
//
// - 所有本地名和域名都不为空
//
// - 本地名不会以 '+' 字符作为开头
//
// - 域名以 ".com" 后缀结尾。
//
// - 域名在 ".com" 后缀前至少包含一个字符
//
// 【算法思路】
// 每个邮件地址以 「@」 分隔为本地名 local 与域名 domain，规范化规则仅作用于本地名，域名保持原样。
// 遍历每个地址，切分出 local 与 domain：逐字符扫描 local，遇到 「.」 直接跳过，遇到 「+」 则立即中止本地名扫描（忽略其后全部字符），其余字符按序拼接。
// 将规范化后的本地名与 「@」 + domain 重新拼接，插入哈希集合去重，最终集合的元素个数即为实际收到邮件的不同地址数。
//
// 【图示推演】
// 以 emails = [「test.email+alex@leetcode.com」, 「test.e.mail+bob.cathy@leetcode.com」, 「testemail+david@lee.tcode.com」] 为例：
// 1. 「test.email+alex@leetcode.com」 ──> 本地名去点、截断+：testemail ──> 「testemail@leetcode.com」
// 2. 「test.e.mail+bob.cathy@leetcode.com」 ──> 本地名去点、截断+：testemail ──> 「testemail@leetcode.com」（集合去重）
// 3. 「testemail+david@lee.tcode.com」 ──> 域名中的点保留 ──> 「testemail@lee.tcode.com」
// 最终集合含 2 个不同地址，返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(L)，空间复杂度：O(L)，其中 L 为所有电子邮件地址的总长度，每个字符仅扫描一次，哈希集合最多存储总长度为 L 的规范化地址。
// ============================================================================
// clang-format on

class Solution {
public:
    int numUniqueEmails(vector<string>& emails) {
        unordered_set<string> s;
        for (const string& email : emails) {
            // 查找 「@」 分隔符，拆分出本地名 local 与域名 domain
            size_t atPos = email.find('@');
            string local = email.substr(0, atPos);
            string domain = email.substr(atPos + 1);
            string t;
            for (char c : local) {
                // 本地名规则：忽略所有 「.」，遇到第一个 「+」 立即结束扫描
                if (c == '.') {
                    continue;
                }
                if (c == '+') {
                    break;
                }
                t.push_back(c);
            }
            // 拼接规范化后的本地名与原域名，加入 unordered_set 去重
            s.insert(t + "@" + domain);
        }
        return s.size();
    }
};
