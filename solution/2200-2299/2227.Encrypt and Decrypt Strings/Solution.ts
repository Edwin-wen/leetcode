// ============================================================================
// 2227. 加密解密字符串 - 方法一：哈希表（正向预加密）
// 【题目描述】
// 给你一个字符数组 keys ，由若干 互不相同 的字符组成。还有一个字符串数组 values ，内含若干长度为 2 的字符串。另给你一个字符串数组 dictionary ，包含解密后所有允许的原字符串。请你设计并实现一个支持加密及解密下标从 0 开始字符串的数据结构。
//
// 字符串 加密 按下述步骤进行：
//
// - 对字符串中的每个字符 c ，先从 keys 中找出满足 keys[i] == c 的下标 i 。
//
// - 在字符串中，用 values[i] 替换字符 c 。
//
// 请注意，如果 keys 中不存在字符串中的字符，则无法执行加密过程，返回空字符串 ""。
//
// 字符串 解密 按下述步骤进行：
//
// - 将字符串每相邻 2 个字符划分为一个子字符串，对于每个子字符串 s ，找出满足 values[i] == s 的一个下标 i 。如果存在多个有效的 i ，从中选择 任意 一个。这意味着一个字符串解密可能得到多个解密字符串。
//
// - 在字符串中，用 keys[i] 替换 s 。
//
// 实现 Encrypter 类：
//
// - Encrypter(char[] keys, String[] values, String[] dictionary) 用 keys、values 和 dictionary 初始化 Encrypter 类。
//
// - String encrypt(String word1) 按上述加密过程完成对 word1 的加密，并返回加密后的字符串。
//
// - int decrypt(String word2) 统计并返回可以由 word2 解密得到且出现在 dictionary 中的字符串数目。
//
// 示例：
//
// 输入：
// ["Encrypter", "encrypt", "decrypt"]
// [[['a', 'b', 'c', 'd'], ["ei", "zf", "ei", "am"], ["abcd", "acbd", "adbc", "badc", "dacb", "cadb", "cbda", "abad"]], ["abcd"], ["eizfeiam"]]
// 输出：
// [null, "eizfeiam", 2]
//
// 解释：
// Encrypter encrypter = new Encrypter([['a', 'b', 'c', 'd'], ["ei", "zf", "ei", "am"], ["abcd", "acbd", "adbc", "badc", "dacb", "cadb", "cbda", "abad"]);
// encrypter.encrypt("abcd"); // 返回 "eizfeiam"。
//  // 'a' 映射为 "ei"，'b' 映射为 "zf"，'c' 映射为 "ei"，'d' 映射为 "am"。
// encrypter.decrypt("eizfeiam"); // return 2.
//  // "ei" 可以映射为 'a' 或 'c'，"zf" 映射为 'b'，"am" 映射为 'd'。
//  // 因此，解密后可以得到的字符串是 "abad"，"cbad"，"abcd" 和 "cbcd"。
//  // 其中 2 个字符串，"abad" 和 "abcd"，在 dictionary 中出现，所以答案是 2 。
//
// 提示：
//
// - 1 <= keys.length == values.length <= 26
//
// - values[i].length == 2
//
// - 1 <= dictionary.length <= 100
//
// - 1 <= dictionary[i].length <= 100
//
// - 所有 keys[i] 和 dictionary[i] 互不相同
//
// - 1 <= word1.length <= 2000
//
// - 1 <= word2.length <= 200
//
// - 所有 word1[i] 都出现在 keys 中
//
// - word2.length 是偶数
//
// - keys、values[i]、dictionary[i]、word1 和 word2 只含小写英文字母
//
// - 至多调用 encrypt 和 decrypt 总计 200 次
//
// 【算法思路】
// 直接对 word2 逆向解密可能产生大量分支，而 dictionary 规模较小，因此反向思考：预先加密词典中的所有合法原串。
// 构造时用哈希表 mp 记录字符到密文串的映射，并对 dictionary 中每个单词调用 encrypt，用哈希表 cnt 统计各密文出现次数。
// 加密时逐字符查表拼接，遇到未映射字符立即返回空串；解密时直接查询 cnt[word2] 即可 O(1) 返回。
// 【图示推演】
// 设 keys=[a,b,c,d], values=[「ei」,「zf」,「ei」,「am」], dictionary=[「abcd」,「acbd」,「adbc」]：
// mp: a->ei, b->zf, c->ei, d->am
// 预加密词典：encrypt(「abcd」)=「eizfeiam」, encrypt(「acbd」)=「eieizfam」, encrypt(「adbc」)=「eiamzfei」
// cnt 统计各密文频次，调用 decrypt(「eizfeiam」) 直接查表返回 1。
// 【复杂度分析】
// 时间复杂度：初始化 O(n + L)，encrypt O(k)，decrypt O(1)，其中 n 为 keys 长度，L 为词典总字符数，k 为 word1 长度。
// 空间复杂度：O(n + L)，用于存储字符映射表与词典加密计数表。
// ============================================================================

class Encrypter {
    private mp: Map<string, string> = new Map();
    private cnt: Map<string, number> = new Map();

    constructor(keys: string[], values: string[], dictionary: string[]) {
        for (let i = 0; i < keys.length; i++) {
            // 建立字符到密文串的映射表
            this.mp.set(keys[i], values[i]);
        }
        for (const w of dictionary) {
            // 预先加密词典中的单词并统计有效密文的出现次数
            const encrypted = this.encrypt(w);
            if (encrypted !== '') {
                this.cnt.set(encrypted, (this.cnt.get(encrypted) || 0) + 1);
            }
        }
    }

    encrypt(word: string): string {
        let res = '';
        for (const c of word) {
            // 遇未映射字符则无法加密，直接返回空串
            if (!this.mp.has(c)) {
                return '';
            }
            res += this.mp.get(c);
        }
        return res;
    }

    decrypt(word: string): number {
        // 直接查表返回密文对应的合法原串数量
        return this.cnt.get(word) || 0;
    }
}

/**
 * Your Encrypter object will be instantiated and called as such:
 * const obj = new Encrypter(keys, values, dictionary);
 * const param_1 = obj.encrypt(word1);
 * const param_2 = obj.decrypt(word2);
 */
