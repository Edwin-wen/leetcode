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

struct TextEditor {
    left: String,
    right: String,
}

impl TextEditor {
    fn new() -> Self {
        TextEditor {
            left: String::new(),
            right: String::new(),
        }
    }

    fn add_text(&mut self, text: String) {
        self.left.push_str(&text);
    }

    fn delete_text(&mut self, k: i32) -> i32 {
        let k = k.min(self.left.len() as i32) as usize;
        // 截断 left 末尾最多 k 个字符完成删除
        self.left.truncate(self.left.len() - k);
        k as i32
    }

    fn cursor_left(&mut self, k: i32) -> String {
        let k = k.min(self.left.len() as i32) as usize;
        for _ in 0..k {
            // 光标左移：将 left 末尾字符依次弹出并压入 right
            if let Some(c) = self.left.pop() {
                self.right.push(c);
            }
        }
        self.get_last_10_chars()
    }

    fn cursor_right(&mut self, k: i32) -> String {
        let k = k.min(self.right.len() as i32) as usize;
        for _ in 0..k {
            // 光标右移：将 right 末尾字符依次弹出并压回 left
            if let Some(c) = self.right.pop() {
                self.left.push(c);
            }
        }
        self.get_last_10_chars()
    }

    fn get_last_10_chars(&self) -> String {
        let len = self.left.len();
        self.left[len.saturating_sub(10)..].to_string()
    }
}
