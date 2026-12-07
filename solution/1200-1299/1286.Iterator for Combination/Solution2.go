// ============================================================================
// 1286. 字母组合迭代器 - 方法二：二进制位掩码按需生成
// 【题目描述】
// 请你设计一个迭代器类 CombinationIterator ，包括以下内容：
//
// - CombinationIterator(string characters, int combinationLength) 一个构造函数，输入参数包括：用一个 有序且字符唯一 的字符串 characters（该字符串只包含小写英文字母）和一个数字 combinationLength 。
//
// - 函数 next() ，按 字典序 返回长度为 combinationLength 的下一个字母组合。
//
// - 函数 hasNext() ，只有存在长度为 combinationLength 的下一个字母组合时，才返回 true
//
// 示例 1：
//
// 输入:
// ["CombinationIterator", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
// [["abc", 2], [], [], [], [], [], []]
// 输出：
// [null, "ab", true, "ac", true, "bc", false]
// 解释：
// CombinationIterator iterator = new CombinationIterator("abc", 2); // 创建迭代器 iterator
// iterator.next(); // 返回 "ab"
// iterator.hasNext(); // 返回 true
// iterator.next(); // 返回 "ac"
// iterator.hasNext(); // 返回 true
// iterator.next(); // 返回 "bc"
// iterator.hasNext(); // 返回 false
//
// 提示：
//
// - 1 <= combinationLength <= characters.length <= 15
//
// - characters 中每个字符都 不同
//
// - 每组测试数据最多对 next 和 hasNext 调用 10^4次
//
// - 题目保证每次调用函数 next 时都存在下一个字母组合。
//
// 【算法思路】
// 用长度为 n 的二进制整数 curr 表示每个字符是否被选中：高位对应原串靠前的字符，因此 curr 从 (1 << n) - 1 递减时，对应的组合严格按字典序递增。
// 为方便从低位到高位遍历，先将原字符串反转存入 cs；每次需要获取下一个组合时，递减 curr 直到其二进制中 1 的个数（popcount）恰好等于 combinationLength。
// 按位提取被选中的字符再反转回来即得当前字典序组合，无需预先存储所有组合。
// 【图示推演】
// 示例：characters = 「abc」(反转后 cs = 「cba」), combinationLength = 2
//   curr 从 111(7) 向下扫描，只保留 popcount == 2 的掩码：
//     110 -> 选中 cs[1]='b', cs[2]='a' -> 反转得 「ab」
//     101 -> 选中 cs[0]='c', cs[2]='a' -> 反转得 「ac」
//     011 -> 选中 cs[0]='c', cs[1]='b' -> 反转得 「bc」
// 【复杂度分析】
// 时间复杂度：均摊所有调用总计 O(2^n)；空间复杂度：O(n)，仅存储字符数组与当前掩码。
// ============================================================================

type CombinationIterator struct {
	curr int
	size int
	cs   []byte
}

func Constructor(characters string, combinationLength int) CombinationIterator {
	n := len(characters)
	// 从满掩码开始递减，反转存储字符以便按位还原
	curr := (1 << n) - 1
	size := combinationLength
	cs := make([]byte, n)
	for i := range characters {
		cs[n-i-1] = characters[i]
	}
	return CombinationIterator{curr, size, cs}
}

func (this *CombinationIterator) Next() string {
	// 递减掩码直到二进制中 1 的个数等于目标长度
	for this.curr >= 0 && bits.OnesCount(uint(this.curr)) != this.size {
		this.curr--
	}
	ans := []byte{}
	for i := range this.cs {
		if (this.curr >> i & 1) == 1 {
			ans = append(ans, this.cs[i])
		}
	}
	// 将提取出的字符反转回原始字典序
	for i, j := 0, len(ans)-1; i < j; i, j = i+1, j-1 {
		ans[i], ans[j] = ans[j], ans[i]
	}
	this.curr--
	return string(ans)
}

func (this *CombinationIterator) HasNext() bool {
	for this.curr >= 0 && bits.OnesCount(uint(this.curr)) != this.size {
		this.curr--
	}
	return this.curr >= 0
}

/**
 * Your CombinationIterator object will be instantiated and called as such:
 * obj := Constructor(characters, combinationLength);
 * param_1 := obj.Next();
 * param_2 := obj.HasNext();
 */