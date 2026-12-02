// ============================================================================
// 2325. 解密消息 - 方法一：数组或哈希表映射
// 【算法思路】
// 遍历密钥 key，跳过空格和已记录的字母，按首次出现的顺序将每个小写字母依次映射到 'a'..'z'，存入字符映射表 d，并保持空格映射为空格。
// 随后遍历加密消息 message，直接查表 d 将每个字符替换为对应的明文字符即可。
// 【图示推演】
// key = 「happy boy」 -> 首次出现顺序: h, a, p, y, b, o
// 映射表 d: h->a, a->b, p->c, y->d, b->e, o->f, ' '->' '
// 按表逐字符查表替换 message 即得解密字符串
// 【复杂度分析】
// 时间复杂度：O(m + n)，m、n 分别为 key 与 message 的长度。
// 空间复杂度：O(|Σ|)，映射表仅存储常数大小字符集（26 或 128）。
// ============================================================================

function decodeMessage(key: string, message: string): string {
    const d = new Map<string, string>();
    for (const c of key) {
        if (c === ' ' || d.has(c)) {
            continue;
        }
        // 利用 Map.size 依次为首次出现的字母分配明文 'a'..'z'
        d.set(c, String.fromCharCode('a'.charCodeAt(0) + d.size));
    }
    d.set(' ', ' ');
    // 逐字符查表映射并拼接为解密消息
    return [...message].map(v => d.get(v)).join('');
}
