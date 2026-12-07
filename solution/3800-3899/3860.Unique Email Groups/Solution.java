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
    public int uniqueEmailGroups(String[] emails) {
        Set<String> st = new HashSet<>();

        for (String email : emails) {
            // 按 @ 拆分为本地名与域名两部分
            String[] parts = email.split("@");
            String local = parts[0];
            String domain = parts[1];

            // 若本地名含 + 则只保留 + 之前的前缀
            int plusIndex = local.indexOf('+');
            if (plusIndex != -1) {
                local = local.substring(0, plusIndex);
            }

            // 去除本地名中的点号并将本地名与域名转为小写
            local = local.replace(".", "").toLowerCase();
            domain = domain.toLowerCase();

            String normalized = local + "@" + domain;
            // 拼接规范化地址并加入哈希集合去重
            st.add(normalized);
        }

        return st.size();
    }
}
