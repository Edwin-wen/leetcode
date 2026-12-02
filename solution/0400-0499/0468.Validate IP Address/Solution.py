# ============================================================================
# 468. 验证IP地址 - 方法一：分段解析模拟
#
# 【算法思路】
# IPv4 与 IPv6 使用不同分隔符（点号与冒号），可分别编写独立的校验函数 isIPv4 与 isIPv6 依次判断，均不满足则返回 「Neither」。
# IPv4 校验规则：不能以 「.」 结尾（避免 split 忽略末尾空段），按 「.」 分割后必须恰有 4 段；每段非空、长度大于 1 时不能以 「0」 开头，且所有字符均为数字、数值在 [0, 255] 内。
# IPv6 校验规则：不能以 「:」 结尾，按 「:」 分割后必须恰有 8 段；每段长度在 [1, 4] 之间，且所有字符均为合法十六进制字符（0-9, a-f, A-F）。
#
# 【图示推演】
# 例 1: 「172.16.254.1」 -> 按「.」分 4 段 [172, 16, 254, 1]，均无前导零且在 0..255 -> 「IPv4」。
# 例 2: 「2001:0db8:85a3::8A2E:037j:7334」 -> 含空段「」且含非法字符「j」 -> 「Neither」。
# 例 3: 「192.168.01.1」 -> 第 3 段「01」含前导零 -> 既非 IPv4 也非 IPv6 -> 「Neither」。
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为字符串 queryIP 的长度，分割与逐字符校验均为线性时间。
# 空间复杂度：O(n)，用于存储分割后的子串数组。
# ============================================================================

class Solution:
    def validIPAddress(self, queryIP: str) -> str:
        def is_ipv4(s: str) -> bool:
            # Python 的 split(「.」) 会保留末尾空段，因此可直接按长度校验
            ss = s.split(".")
            if len(ss) != 4:
                return False
            for t in ss:
                # 禁止多位数存在前导零，并验证全为数字且在 0..255 范围内
                if len(t) > 1 and t[0] == "0":
                    return False
                if not t.isdigit() or not 0 <= int(t) <= 255:
                    return False
            return True

        def is_ipv6(s: str) -> bool:
            ss = s.split(":")
            if len(ss) != 8:
                return False
            for t in ss:
                # 校验 IPv6 段落长度在 1..4 且全为合法十六进制字符
                if not 1 <= len(t) <= 4:
                    return False
                if not all(c in "0123456789abcdefABCDEF" for c in t):
                    return False
            return True

        if is_ipv4(queryIP):
            return "IPv4"
        if is_ipv6(queryIP):
            return "IPv6"
        return "Neither"
