// ============================================================================
// 2227. 加密解密字符串 - 方法一：哈希表（正向预加密）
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
