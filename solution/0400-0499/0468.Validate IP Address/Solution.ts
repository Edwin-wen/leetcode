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

function validIPAddress(queryIP: string): string {
    if (isIPv4(queryIP)) {
        return 'IPv4';
    }
    if (isIPv6(queryIP)) {
        return 'IPv6';
    }
    return 'Neither';
}

function isIPv4(s: string): boolean {
    // 检查点号结尾并拆分为 4 段，拒绝空段及前导零
    if (s.endsWith('.')) {
        return false;
    }
    const ss = s.split('.');
    if (ss.length !== 4) {
        return false;
    }
    for (const t of ss) {
        if (t.length === 0 || (t.length > 1 && t[0] === '0')) {
            return false;
        }
        const x = convert(t);
        if (x < 0 || x > 255) {
            return false;
        }
    }
    return true;
}

function isIPv6(s: string): boolean {
    // 检查冒号结尾并拆分为 8 段，逐段检查长度与十六进制字符
    if (s.endsWith(':')) {
        return false;
    }
    const ss = s.split(':');
    if (ss.length !== 8) {
        return false;
    }
    for (const t of ss) {
        if (t.length < 1 || t.length > 4) {
            return false;
        }
        for (const c of t) {
            if (!isHexDigit(c)) {
                return false;
            }
        }
    }
    return true;
}

// 纯数字段解析为整数，遇到非数字返回 -1，超 255 提前返回
function convert(s: string): number {
    let x = 0;
    for (const c of s) {
        if (!isDigit(c)) {
            return -1;
        }
        x = x * 10 + (c.charCodeAt(0) - '0'.charCodeAt(0));
        if (x > 255) {
            return x;
        }
    }
    return x;
}

function isDigit(c: string): boolean {
    return c >= '0' && c <= '9';
}

function isHexDigit(c: string): boolean {
    return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f') || (c >= 'A' && c <= 'F');
}
