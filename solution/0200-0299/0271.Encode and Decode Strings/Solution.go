// ============================================================================
// 271. 字符串的编码与解码 - 方法一：定长长度前缀编码
//
// 【算法思路】
// 字符串中可能包含任意字符（甚至空串或特殊符号），因此不能简单使用特殊分隔符切分。
// 采用「长度前缀 + 原文」的帧格式进行序列化：编码时，将每个字符串的长度以固定长度的头部（如 4 位十进制字符串、4 字节二进制整数或 16 位字符）写入结果，紧接着拼接字符串本体。
// 解码时，循环读取固定长度的头部解析出当前字符串长度 size，再精确向后截取 size 个字符作为还原字符串并移动游标，直至到达末尾。
//
// 【图示推演】
// 以 strs = [「Hello」, 「World」] 为例（采用 4 位长度前缀格式）：
//   编码：
//     「Hello」(长度 5) -> 「0005Hello」
//     「World」(长度 5) -> 「0005World」
//     拼接输出：「0005Hello0005World」
//   解码：
//     i=0 读 4 位「0005」-> size=5 -> 截取 [4..9)=「Hello」, i=9
//     i=9 读 4 位「0005」-> size=5 -> 截取 [13..18)=「World」, i=18 结束
//
// 【复杂度分析】
// 时间复杂度：O(L)，编码与解码均线性扫描所有字符一次，其中 L 为所有字符串总长度。
// 空间复杂度：O(L)，用于构造编码串或解码列表。
//
// 【语言实现说明】
// Go 实现将每个字符串长度格式化为 4 位补零十进制数 %04d 作为定长前缀。
// ============================================================================

type Codec struct {
}

// Encodes a list of strings to a single string.
func (codec *Codec) Encode(strs []string) string {
	ans := &bytes.Buffer{}
	for _, s := range strs {
		// 将字符串长度格式化为固定 4 位十进制前缀
		t := fmt.Sprintf("%04d", len(s))
		ans.WriteString(t)
		ans.WriteString(s)
	}
	return ans.String()
}

// 读取 4 位长度头并解析出后续正文长度 size
// Decodes a single string to a list of strings.
func (codec *Codec) Decode(strs string) []string {
	ans := []string{}
	i, n := 0, len(strs)
	for i < n {
		t := strs[i : i+4]
		i += 4
		size, _ := strconv.Atoi(t)
		// 截取对应长度的子串加入结果并移动游标
		ans = append(ans, strs[i:i+size])
		i += size
	}
	return ans
}

// Your Codec object will be instantiated and called as such:
// var codec Codec
// codec.Decode(codec.Encode(strs));