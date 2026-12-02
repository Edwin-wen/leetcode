// ============================================================================
// 535. TinyURL 的加密与解密 - 方法一：自增 ID + 哈希表映射
//
// 【算法思路】
// 题目要求保证每个长链接加密后的短链接能够无歧义地还原回原 URL，且不要求短码不可预测。
// 维护一个自增整数计数器 idx 与哈希表 m：调用 encode 时将 idx 自增 1 作为唯一短码，记录 m[id] = longUrl 并拼接域名前缀返回。
// 调用 decode 时从 shortUrl 中找到最后一个 「/」 的位置提取末尾的唯一 ID，再从哈希表 m 中 O(1) 查回原始 longUrl。
//
// 【图示推演】
// 初始：idx = 0, m = {}
// encode(「https://leetcode.com/problems/design-tinyurl」): idx=1, m[「1」]=原串 -> 返回 「https://tinyurl.com/1」
// decode(「https://tinyurl.com/1」): 截取末段 「1」 -> 查表 m[「1」] 返回原串
//
// 【复杂度分析】
// - 时间复杂度：encode 与 decode 均只需 O(L) 字符串拼接/查找末尾斜杠及 O(1) 哈希表读写，其中 L 为 URL 长度。
// - 空间复杂度：O(N * L)，N 次编码需存储 N 条完整长链接。
// ============================================================================

type Codec struct {
	m   map[int]string
	idx int
}

func Constructor() Codec {
	m := map[int]string{}
	return Codec{m, 0}
}

// Encodes a URL to a shortened URL.
func (this *Codec) encode(longUrl string) string {
	// 自增唯一编号 idx 作为短链标识
	this.idx++
	// 将编号与原始长链接存入映射表并拼接短链返回
	this.m[this.idx] = longUrl
	return "https://tinyurl.com/" + strconv.Itoa(this.idx)
}

// Decodes a shortened URL to its original URL.
func (this *Codec) decode(shortUrl string) string {
	// 查找最后一个斜杠，解析末尾整数 ID 后查表还原长链接
	i := strings.LastIndexByte(shortUrl, '/')
	v, _ := strconv.Atoi(shortUrl[i+1:])
	return this.m[v]
}

/**
 * Your Codec object will be instantiated and called as such:
 * obj := Constructor();
 * url := obj.encode(longUrl);
 * ans := obj.decode(url);
 */