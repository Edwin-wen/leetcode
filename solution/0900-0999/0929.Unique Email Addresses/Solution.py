# ============================================================================
# 929. 独特的电子邮件地址 - 方法一：哈希表
#
# 【算法思路】
# 每个邮件地址以 「@」 分隔为本地名 local 与域名 domain，规范化规则仅作用于本地名，域名保持原样。
# 遍历每个地址，切分出 local 与 domain：逐字符扫描 local，遇到 「.」 直接跳过，遇到 「+」 则立即中止本地名扫描（忽略其后全部字符），其余字符按序拼接。
# 将规范化后的本地名与 「@」 + domain 重新拼接，插入哈希集合去重，最终集合的元素个数即为实际收到邮件的不同地址数。
#
# 【图示推演】
# 以 emails = [「test.email+alex@leetcode.com」, 「test.e.mail+bob.cathy@leetcode.com」, 「testemail+david@lee.tcode.com」] 为例：
# 1. 「test.email+alex@leetcode.com」 ──> 本地名去点、截断+：testemail ──> 「testemail@leetcode.com」
# 2. 「test.e.mail+bob.cathy@leetcode.com」 ──> 本地名去点、截断+：testemail ──> 「testemail@leetcode.com」（集合去重）
# 3. 「testemail+david@lee.tcode.com」 ──> 域名中的点保留 ──> 「testemail@lee.tcode.com」
# 最终集合含 2 个不同地址，返回 2。
#
# 【复杂度分析】
# 时间复杂度：O(L)，空间复杂度：O(L)，其中 L 为所有电子邮件地址的总长度，每个字符仅扫描一次，哈希集合最多存储总长度为 L 的规范化地址。
# ============================================================================

class Solution:
    def numUniqueEmails(self, emails: list[str]) -> int:
        s = set()
        for email in emails:
            # 按 「@」 拆分出本地名与域名
            local, domain = email.split("@")
            t = []
            for c in local:
                # 忽略本地名里的 「.」，遇到第一个 「+」 即刻终止读取
                if c == ".":
                    continue
                if c == "+":
                    break
                t.append(c)
            # 拼接规范化本地名与域名加入集合去重
            s.add("".join(t) + "@" + domain)
        return len(s)
