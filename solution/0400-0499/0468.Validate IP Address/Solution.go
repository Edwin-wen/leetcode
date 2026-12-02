// ============================================================================
// 468. 验证IP地址 - 方法一：分段解析模拟
//
// 【算法思路】
// IPv4 与 IPv6 使用不同分隔符（点号与冒号），可分别编写独立的校验函数 isIPv4 与 isIPv6 依次判断，均不满足则返回 「Neither」。
// IPv4 校验规则：不能以 「.」 结尾（避免 split 忽略末尾空段），按 「.」 分割后必须恰有 4 段；每段非空、长度大于 1 时不能以 「0」 开头，且所有字符均为数字、数值在 [0, 255] 内。
// IPv6 校验规则：不能以 「:」 结尾，按 「:」 分割后必须恰有 8 段；每段长度在 [1, 4] 之间，且所有字符均为合法十六进制字符（0-9, a-f, A-F）。
//
// 【图示推演】
// 例 1: 「172.16.254.1」 -> 按「.」分 4 段 [172, 16, 254, 1]，均无前导零且在 0..255 -> 「IPv4」。
// 例 2: 「2001:0db8:85a3::8A2E:037j:7334」 -> 含空段「」且含非法字符「j」 -> 「Neither」。
// 例 3: 「192.168.01.1」 -> 第 3 段「01」含前导零 -> 既非 IPv4 也非 IPv6 -> 「Neither」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 queryIP 的长度，分割与逐字符校验均为线性时间。
// 空间复杂度：O(n)，用于存储分割后的子串数组。
// ============================================================================

func validIPAddress(queryIP string) string {
	if isIPv4(queryIP) {
		return "IPv4"
	}
	if isIPv6(queryIP) {
		return "IPv6"
	}
	return "Neither"
}

func isIPv4(s string) bool {
	// 排除末尾为点号的情况并按点号拆分为 4 段
	if strings.HasSuffix(s, ".") {
		return false
	}
	ss := strings.Split(s, ".")
	if len(ss) != 4 {
		return false
	}
	for _, t := range ss {
		// 检查空段与前导零，随后转为整数判断值域 [0, 255]
		if len(t) == 0 || (len(t) > 1 && t[0] == '0') {
			return false
		}
		x := convert(t)
		if x < 0 || x > 255 {
			return false
		}
	}
	return true
}

func isIPv6(s string) bool {
	// 排除末尾冒号并拆分 8 段，逐段验证长度 1..4 及十六进制字符集
	if strings.HasSuffix(s, ":") {
		return false
	}
	ss := strings.Split(s, ":")
	if len(ss) != 8 {
		return false
	}
	for _, t := range ss {
		if len(t) < 1 || len(t) > 4 {
			return false
		}
		for _, c := range t {
			if !unicode.IsDigit(c) && !strings.ContainsRune("0123456789abcdefABCDEF", c) {
				return false
			}
		}
	}
	return true
}

func convert(s string) int {
	// 安全转换纯数字字符串，大于 255 时提前返回避免整数溢出
	x := 0
	for _, c := range s {
		if !unicode.IsDigit(c) {
			return -1
		}
		x = x*10 + int(c-'0')
		if x > 255 {
			return x
		}
	}
	return x
}