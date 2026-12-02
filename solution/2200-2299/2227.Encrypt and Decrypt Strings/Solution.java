// clang-format off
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
// clang-format on

class Encrypter {
    private Map<Character, String> mp = new HashMap<>();
    private Map<String, Integer> cnt = new HashMap<>();

    public Encrypter(char[] keys, String[] values, String[] dictionary) {
        for (int i = 0; i < keys.length; ++i) {
            // 建立字符到密文串的映射表
            mp.put(keys[i], values[i]);
        }
        for (String w : dictionary) {
            // 预先加密词典中的每个单词并统计密文频次
            cnt.merge(encrypt(w), 1, Integer::sum);
        }
    }

    public String encrypt(String word1) {
        StringBuilder sb = new StringBuilder();
        for (char c : word1.toCharArray()) {
            // 遇未映射字符则无法加密，直接返回空串
            if (!mp.containsKey(c)) {
                return "";
            }
            sb.append(mp.get(c));
        }
        return sb.toString();
    }

    public int decrypt(String word2) {
        // 直接查询预加密计数表返回解密方案数
        return cnt.getOrDefault(word2, 0);
    }
}

/**
 * Your Encrypter object will be instantiated and called as such:
 * Encrypter obj = new Encrypter(keys, values, dictionary);
 * String param_1 = obj.encrypt(word1);
 * int param_2 = obj.decrypt(word2);
 */
