# ============================================================================
# 2296. 设计一个文本编辑器 - 方法一：左右栈
#
# 【算法思路】
# 光标将文本自然划分为左右两部分，使用两个栈（或可变字符串/数组）left 和 right 分别维护光标左侧和右侧的字符（栈顶均紧邻光标）。
# addText 直接追加到 left 末尾；deleteText 从 left 末尾弹出最多 k 个字符；cursorLeft 将 left 栈顶最多 k 个字符依次弹出并压入 right；cursorRight 则反向从 right 移至 left，最后返回 left 末尾最多 10 个字符。
#
# 【图示推演】
# 初始：left = 「」, right = 「」
#   addText(「leetcode」) -> left = 「leetcode」, right = 「」
#   deleteText(4)        -> left = 「leet」, right = 「」 (返回 4)
#   cursorLeft(2)        -> left = 「le」, right = 「te」 (返回 「le」)
#   cursorRight(1)       -> left = 「lee」, right = 「t」 (返回 「lee」)
#
# 【复杂度分析】
# 时间复杂度：addText 为 O(|text|)；deleteText、cursorLeft、cursorRight 均为 O(k)。
# 空间复杂度：O(L)，其中 L 为当前文本总长度。
# ============================================================================

class TextEditor:
    def __init__(self):
        self.left = []
        self.right = []

    def addText(self, text: str) -> None:
        self.left.extend(list(text))

    def deleteText(self, k: int) -> int:
        k = min(k, len(self.left))
        for _ in range(k):
            # 从 left 栈顶弹出最多 k 个字符完成删除
            self.left.pop()
        return k

    def cursorLeft(self, k: int) -> str:
        k = min(k, len(self.left))
        for _ in range(k):
            # 光标左移：将 left 栈顶字符依次弹入 right 栈
            self.right.append(self.left.pop())
        return ''.join(self.left[-10:])

    def cursorRight(self, k: int) -> str:
        k = min(k, len(self.right))
        for _ in range(k):
            # 光标右移：将 right 栈顶字符依次弹回 left 栈
            self.left.append(self.right.pop())
        return ''.join(self.left[-10:])


# Your TextEditor object will be instantiated and called as such:
# obj = TextEditor()
# obj.addText(text)
# param_2 = obj.deleteText(k)
# param_3 = obj.cursorLeft(k)
# param_4 = obj.cursorRight(k)
