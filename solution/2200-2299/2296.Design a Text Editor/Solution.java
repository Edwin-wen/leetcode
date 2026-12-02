// clang-format off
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