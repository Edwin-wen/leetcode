// clang-format off
// ============================================================================
// 929. 独特的电子邮件地址 - 方法一：哈希表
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
    public int numUniqueEmails(String[] emails) {
        Set<String> s = new HashSet<>();
        for (String email : emails) {
            // 使用 split 拆分本地名与域名，域名部分保持原样
            String[] parts = email.split("@");
            String local = parts[0];
            String domain = parts[1];
            StringBuilder t = new StringBuilder();
            for (char c : local.toCharArray()) {
                // 遍历本地名字符，跳过 「.」 并在首次遇到 「+」 时终止拼接
                if (c == '.') {
                    continue;
                }
                if (c == '+') {
                    break;
                }
                t.append(c);
            }
            // 将规范化后的完整邮箱写入 HashSet 去重
            s.add(t.toString() + "@" + domain);
        }
        return s.size();
    }
}
