// ============================================================================
// 3271. 哈希分割字符串 - 方法一：模拟
// 【算法思路】
// 由于字符串长度 n 保证是 k 的倍数，以步长 k 遍历每个长度为 k 的子串。
// 对每个子串累加其中各字符在字母表中的下标（c - 'a'），将总和对 26 取余得到 hashedChar，再转换回小写字母 ('a' + hashedChar) 追加到结果末尾。
// 【图示推演】
// 以 s = 「abcd」, k = 2 为例：
// 第 1 块 「ab」: (0 + 1) % 26 = 1 -> 'b'
// 第 2 块 「cd」: (2 + 3) % 26 = 5 -> 'f'
// 拼接各块哈希字符得到最终结果 「bf」。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回字符串），其中 n 为字符串 s 的长度。
// ============================================================================

function stringHash(s: string, k: number): string {
    const ans: string[] = [];
    const n: number = s.length;

    for (let i = 0; i < n; i += k) {
        let t: number = 0;
        for (let j = i; j < i + k; j++) {
            // 累加当前块内各字符相对 'a' 的偏移量
            t += s.charCodeAt(j) - 97;
        }
        const hashedChar: number = t % 26;
        // 将下标和模 26 映射回小写字母
        ans.push(String.fromCharCode(97 + hashedChar));
    }

    return ans.join('');
}
