// ============================================================================
// 2296. 设计一个文本编辑器 - 方法一：左右栈
//
// 【算法思路】
// 光标将文本自然划分为左右两部分，使用两个栈（或可变字符串/数组）left 和 right 分别维护光标左侧和右侧的字符（栈顶均紧邻光标）。
// addText 直接追加到 left 末尾；deleteText 从 left 末尾弹出最多 k 个字符；cursorLeft 将 left 栈顶最多 k 个字符依次弹出并压入 right；cursorRight 则反向从 right 移至 left，最后返回 left 末尾最多 10 个字符。
//
// 【图示推演】
// 初始：left = 「」, right = 「」
//   addText(「leetcode」) -> left = 「leetcode」, right = 「」
//   deleteText(4)        -> left = 「leet」, right = 「」 (返回 4)
//   cursorLeft(2)        -> left = 「le」, right = 「te」 (返回 「le」)
//   cursorRight(1)       -> left = 「lee」, right = 「t」 (返回 「lee」)
//
// 【复杂度分析】
// 时间复杂度：addText 为 O(|text|)；deleteText、cursorLeft、cursorRight 均为 O(k)。
// 空间复杂度：O(L)，其中 L 为当前文本总长度。
// ============================================================================

type TextEditor struct {
	left, right []byte
}

func Constructor() TextEditor {
	return TextEditor{}
}

func (this *TextEditor) AddText(text string) {
	this.left = append(this.left, text...)
}

func (this *TextEditor) DeleteText(k int) int {
	k = min(k, len(this.left))
	if k < len(this.left) {
		// 从 left 末尾删除最多 k 个字符
		this.left = this.left[:len(this.left)-k]
	} else {
		this.left = []byte{}
	}
	return k
}

func (this *TextEditor) CursorLeft(k int) string {
	k = min(k, len(this.left))
	for ; k > 0; k-- {
		// 光标左移：将 left 栈顶字符依次转移到 right 栈顶
		this.right = append(this.right, this.left[len(this.left)-1])
		this.left = this.left[:len(this.left)-1]
	}
	return string(this.left[max(len(this.left)-10, 0):])
}

func (this *TextEditor) CursorRight(k int) string {
	k = min(k, len(this.right))
	for ; k > 0; k-- {
		// 光标右移：将 right 栈顶字符依次转移回 left 栈顶
		this.left = append(this.left, this.right[len(this.right)-1])
		this.right = this.right[:len(this.right)-1]
	}
	return string(this.left[max(len(this.left)-10, 0):])
}

/**
 * Your TextEditor object will be instantiated and called as such:
 * obj := Constructor();
 * obj.AddText(text);
 * param_2 := obj.DeleteText(k);
 * param_3 := obj.CursorLeft(k);
 * param_4 := obj.CursorRight(k);
 */