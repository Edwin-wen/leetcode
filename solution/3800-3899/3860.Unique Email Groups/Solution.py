# ============================================================================
# 3860. 不同邮件组 - 方法一：哈希表
#
# 【算法思路】
# 按照题目给定的规范化规则，将每个邮件地址转换为标准形式，再放入哈希集合中去重。
# 具体处理步骤：以「@」为界拆分本地名与域名；对本地名先截断首个「+」及其之后的内容，再删除所有「.」并转为小写；对域名直接转为小写；最后重新拼接「本地名@域名」加入集合，集合大小即为不同邮件组数。
#
# 【图示推演】
# 输入: [「test.email+alex@leetcode.com」, 「test.e.mail+bob@leetcode.com」, 「testemail+david@lee.tcode.com」]
#   1. 「test.email+alex@leetcode.com」 -> 本地名去+去.转小写=「testemail」, 域名=「leetcode.com」 -> 「testemail@leetcode.com」
#   2. 「test.e.mail+bob@leetcode.com」 -> 本地名去+去.转小写=「testemail」, 域名=「leetcode.com」 -> 「testemail@leetcode.com」 (重复)
#   3. 「testemail+david@lee.tcode.com」 -> 本地名=「testemail」, 域名=「lee.tcode.com」 -> 「testemail@lee.tcode.com」
# 哈希集合元素个数 = 2
#
# 【复杂度分析】
# 时间复杂度：O(nm)，其中 n 为邮件数量，m 为单个邮件的平均长度。
# 空间复杂度：O(nm)，哈希集合存储所有规范化后的邮件地址。
# ============================================================================

class Solution:
    def uniqueEmailGroups(self, emails: list[str]) -> int:
        st = set()
        for email in emails:
            # 按 @ 拆分本地名与域名
            local, domain = email.split("@")
            # 截断首个 + 之后的内容，去除点号并转为小写
            local = local.split("+")[0].replace(".", "").lower()
            domain = domain.lower()
            normalized = local + "@" + domain
            # 将规范化后的邮件地址加入集合去重
            st.add(normalized)
        return len(st)
