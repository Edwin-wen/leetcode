// clang-format off
// ============================================================================
// 2296. 设计一个文本编辑器 - 方法一：左右栈
//
// 【题目描述】
// 请你设计一个带光标的文本编辑器，它可以实现以下功能：
//
// - 添加：在光标所在处添加文本。
//
// - 删除：在光标所在处删除文本（模拟键盘的删除键）。
//
// - 移动：将光标往左或者往右移动。
//
// 当删除文本时，只有光标左边的字符会被删除。光标会留在文本内，也就是说任意时候 0 <= cursor.position <= currentText.length 都成立。
//
// 请你实现 TextEditor 类：
//
// - TextEditor() 用空文本初始化对象。
//
// - void addText(string text) 将 text 添加到光标所在位置。添加完后光标在 text 的右边。
//
// - int deleteText(int k) 删除光标左边 k 个字符。返回实际删除的字符数目。
//
// - string cursorLeft(int k) 将光标向左移动 k 次。返回移动后光标左边 min(10, len) 个字符，其中 len 是光标左边的字符数目。
//
// - string cursorRight(int k) 将光标向右移动 k 次。返回移动后光标左边 min(10, len) 个字符，其中 len 是光标左边的字符数目。
//
// 示例 1：
//
// 输入：
// ["TextEditor", "addText", "deleteText", "addText", "cursorRight", "cursorLeft", "deleteText", "cursorLeft", "cursorRight"]
// [[], ["leetcode"], [4], ["practice"], [3], [8], [10], [2], [6]]
// 输出：
// [null, null, 4, null, "etpractice", "leet", 4, "", "practi"]
//
// 解释：
// TextEditor textEditor = new TextEditor(); // 当前 text 为 "|" 。（'|' 字符表示光标）
// textEditor.addText("leetcode"); // 当前文本为 "leetcode|" 。
// textEditor.deleteText(4); // 返回 4
//  // 当前文本为 "leet|" 。
//  // 删除了 4 个字符。
// textEditor.addText("practice"); // 当前文本为 "leetpractice|" 。
// textEditor.cursorRight(3); // 返回 "etpractice"
//  // 当前文本为 "leetpractice|".
//  // 光标无法移动到文本以外，所以无法移动。
//  // "etpractice" 是光标左边的 10 个字符。
// textEditor.cursorLeft(8); // 返回 "leet"
//  // 当前文本为 "leet|practice" 。
//  // "leet" 是光标左边的 min(10, 4) = 4 个字符。
// textEditor.deleteText(10); // 返回 4
//  // 当前文本为 "|practice" 。
//  // 只有 4 个字符被删除了。
// textEditor.cursorLeft(2); // 返回 ""
//  // 当前文本为 "|practice" 。
//  // 光标无法移动到文本以外，所以无法移动。
//  // "" 是光标左边的 min(10, 0) = 0 个字符。
// textEditor.cursorRight(6); // 返回 "practi"
//  // 当前文本为 "practi|ce" 。
//  // "practi" 是光标左边的 min(10, 6) = 6 个字符。
//
// 提示：
//
// - 1 <= text.length, k <= 40
//
// - text 只含有小写英文字母。
//
// - 调用 addText ，deleteText ，cursorLeft 和 cursorRight 的 总 次数不超过 2 * 10^4 次。
//
// 进阶：你能设计并实现一个每次调用时间复杂度为 O(k) 的解决方案吗？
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
// clang-format on

class TextEditor {
    private StringBuilder left = new StringBuilder();
    private StringBuilder right = new StringBuilder();

    public TextEditor() {
    }

    public void addText(String text) {
        left.append(text);
    }

    public int deleteText(int k) {
        k = Math.min(k, left.length());
        // 缩短 left 长度以删除光标左侧最多 k 个字符
        left.setLength(left.length() - k);
        return k;
    }

    public String cursorLeft(int k) {
        k = Math.min(k, left.length());
        for (int i = 0; i < k; ++i) {
            // 光标左移：将 left 末尾字符依次移至 right 末尾
            right.append(left.charAt(left.length() - 1));
            left.deleteCharAt(left.length() - 1);
        }
        return left.substring(Math.max(left.length() - 10, 0));
    }

    public String cursorRight(int k) {
        k = Math.min(k, right.length());
        for (int i = 0; i < k; ++i) {
            // 光标右移：将 right 末尾字符依次移回 left 末尾
            left.append(right.charAt(right.length() - 1));
            right.deleteCharAt(right.length() - 1);
        }
        return left.substring(Math.max(left.length() - 10, 0));
    }
}

/**
 * Your TextEditor object will be instantiated and called as such:
 * TextEditor obj = new TextEditor();
 * obj.addText(text);
 * int param_2 = obj.deleteText(k);
 * String param_3 = obj.cursorLeft(k);
 * String param_4 = obj.cursorRight(k);
 */