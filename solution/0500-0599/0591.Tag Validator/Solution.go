// ============================================================================
// 591. 标签验证器 - 方法一：栈模拟
//
// 【算法思路】
// 用栈维护当前尚未闭合的起始标签名，并从左到右扫描字符串 code：
// 1. 若 i > 0 且栈已空，说明存在顶层闭合标签之外的多余内容，直接返回 false；
// 2. 若遇到 <![CDATA[ 则直接跳到首个配对的 ]]> 之后；若遇到 </TAG> 则校验标签名合法（1~9 个大写字母）且与栈顶一致后弹栈；若遇到 <TAG> 则校验合法后入栈。
// 扫描结束时当且仅当栈为空才返回 true。
//
// 【图示推演】
//   code = 「<DIV>This is <![CDATA[<div>]]></DIV>」
//   <DIV> -> 合法, stk=[「DIV」];  普通文本跳过
//   <![CDATA[...]]> -> 查找 ]]> 并整体跳过内部 <div>
//   </DIV> -> 与栈顶「DIV」匹配弹栈 -> 结束时 stk=[] 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为代码片段字符串长度。
// ============================================================================

func isValid(code string) bool {
	var stk []string
	for i := 0; i < len(code); i++ {
		// 非起始位置时栈为空，说明存在顶层标签之外的游离文本
		if i > 0 && len(stk) == 0 {
			return false
		}
		// 匹配 CDATA 前缀并直接跨越到 ]]> 末尾
		if strings.HasPrefix(code[i:], "<![CDATA[") {
			n := strings.Index(code[i+9:], "]]>")
			if n == -1 {
				return false
			}
			i += n + 11
		// 解析结束标签名并与栈顶未闭合标签进行匹配
		} else if strings.HasPrefix(code[i:], "</") {
			if len(stk) == 0 {
				return false
			}
			j := i + 2
			n := strings.IndexByte(code[j:], '>')
			if n == -1 {
				return false
			}
			t := code[j : j+n]
			last := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			if !check(t) || last != t {
				return false
			}
			i += n + 2
		} else if strings.HasPrefix(code[i:], "<") {
			j := i + 1
			n := strings.IndexByte(code[j:], '>')
			if n == -1 {
				return false
			}
			t := code[j : j+n]
			if !check(t) {
				return false
			}
			stk = append(stk, t)
			i += n + 1
		}
	}
	return len(stk) == 0
}

func check(tag string) bool {
	n := len(tag)
	if n < 1 || n > 9 {
		return false
	}
	for _, c := range tag {
		if c < 'A' || c > 'Z' {
			return false
		}
	}
	return true
}