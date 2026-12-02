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

type Encrypter struct {
	mp  map[byte]string
	cnt map[string]int
}

func Constructor(keys []byte, values []string, dictionary []string) Encrypter {
	mp := map[byte]string{}
	cnt := map[string]int{}
	for i, k := range keys {
		// 建立字符到密文串的映射表
		mp[k] = values[i]
	}
	e := Encrypter{mp, cnt}
	for _, v := range dictionary {
		// 预先加密词典中的每个单词并统计密文频次
		e.cnt[e.Encrypt(v)]++
	}
	return e
}

func (this *Encrypter) Encrypt(word1 string) string {
	var ans strings.Builder
	for _, c := range word1 {
		// 逐字符查表拼接密文，遇缺失字符返回空串
		if v, ok := this.mp[byte(c)]; ok {
			ans.WriteString(v)
		} else {
			return ""
		}
	}
	return ans.String()
}

func (this *Encrypter) Decrypt(word2 string) int {
	// 直接查询预加密计数表返回解密方案数
	return this.cnt[word2]
}

/**
 * Your Encrypter object will be instantiated and called as such:
 * obj := Constructor(keys, values, dictionary);
 * param_1 := obj.Encrypt(word1);
 * param_2 := obj.Decrypt(word2);
 */