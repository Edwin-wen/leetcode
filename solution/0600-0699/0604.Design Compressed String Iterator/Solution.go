// ============================================================================
// 604. 迭代压缩字符串 - 方法一：解析存储
//
// 【算法思路】
// 在初始化阶段扫描 compressedString，将每个字母与其后紧跟的多位十进制重复次数解析为 (字符, 次数) 二元组存入数组 d，并维护游标 p 指向当前未耗尽的二元组。
// 调用 next() 时检查 hasNext()，取出 d[p] 的字符并将剩余次数减 1；若次数归零则将游标 p 右移一位。
//
// 【图示推演】
// 输入: 「L1e2t1」, 解析为 d = [('L',1), ('e',2), ('t',1)], p = 0
//   next() -> 取 d[0]='L', 次数 1->0, p 移至 1, 返回 'L'
//   next() -> 取 d[1]='e', 次数 2->1, p 仍为 1, 返回 'e'
//   next() -> 取 d[1]='e', 次数 1->0, p 移至 2, 返回 'e'
//   hasNext() -> p=2 < 3 且 d[2].cnt=1 > 0 => true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，next() 与 hasNext() 均为 O(1)；空间复杂度 O(n)，其中 n 为压缩字符串长度。
// ============================================================================

type pair struct {
	c byte
	x int
}

type StringIterator struct {
	d []pair
	p int
}

func Constructor(compressedString string) StringIterator {
	n := len(compressedString)
	i := 0
	d := []pair{}
	// 线性扫描压缩串，依次解析字符与重复次数
	for i < n {
		c := compressedString[i]
		x := 0
		i++
		// 读取后续连续数字位，还原完整整型计数
		for i < n && compressedString[i] >= '0' && compressedString[i] <= '9' {
			x = x*10 + int(compressedString[i]-'0')
			i++
		}
		d = append(d, pair{c, x})
	}
	return StringIterator{d, 0}
}

func (this *StringIterator) Next() byte {
	// 已全部解压完成时返回空格字符
	if !this.HasNext() {
		return ' '
	}
	ans := this.d[this.p].c
	this.d[this.p].x--
	// 当前字符剩余次数耗尽后将游标后移
	if this.d[this.p].x == 0 {
		this.p++
	}
	return ans
}

func (this *StringIterator) HasNext() bool {
	// 判断游标是否有效且当前项尚余未读次数
	return this.p < len(this.d) && this.d[this.p].x > 0
}

/**
 * Your StringIterator object will be instantiated and called as such:
 * obj := Constructor(compressedString);
 * param_1 := obj.Next();
 * param_2 := obj.HasNext();
 */