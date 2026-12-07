// ============================================================================
// 925. 长按键入 - 方法一：双指针
//
// 【题目描述】
// 你的朋友正在使用键盘输入他的名字 name。偶尔，在键入字符 c 时，按键可能会被长按，而字符可能被输入 1 次或多次。
//
// 你将会检查键盘输入的字符 typed。如果它对应的可能是你的朋友的名字（其中一些字符可能被长按），那么就返回 True。
//
// 示例 1：
//
// 输入：name = "alex", typed = "aaleex"
// 输出：true
// 解释：'alex' 中的 'a' 和 'e' 被长按。
//
// 示例 2：
//
// 输入：name = "saeed", typed = "ssaaedd"
// 输出：false
// 解释：'e' 一定需要被键入两次，但在 typed 的输出中不是这样。
//
// 提示：
//
// - 1 <= name.length, typed.length <= 1000
//
// - name 和 typed 的字符都是小写字母
//
// 【算法思路】
// 1. 长按键入意味着 name 中每一段连续相同字符，在 typed 中对应的字符必须相同且连续长度不短于 name 中的长度。
// 2. 使用双指针 i, j 分别指向 name 与 typed 的当前段起点：先检查 name[i] == typed[j]，不等则直接返回 false。
// 3. 分别向后扫描统计两串当前连续相同字符的结束位置 x 和 y；若 x - i > y - j（typed 该段更短），返回 false；否则令 i = x, j = y 继续下一段。
// 4. 循环结束后，必须两串同时到达末尾（i == m && j == n）才返回 true。
//
// 【图示推演】
// 以 name = 「saeed」, typed = 「ssaaedd」 为例：
//   段 1: 's' (1 <= 2) ✓ -> i=1, j=2
//   段 2: 'a' (1 <= 2) ✓ -> i=2, j=4
//   段 3: 'e' (2 > 1)  ✗ -> typed 中 'e' 数量不足，返回 false。
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，双指针各遍历一次字符串。
// - 空间复杂度：O(1)（Rust 转为 Vec<char> 为 O(m + n)）。
// ============================================================================

impl Solution {
    pub fn is_long_pressed_name(name: String, typed: String) -> bool {
        let (m, n) = (name.len(), typed.len());
        let (mut i, mut j) = (0, 0);
        let s: Vec<char> = name.chars().collect();
        let t: Vec<char> = typed.chars().collect();

        while i < m && j < n {
            // 当前段首字符不匹配，直接返回 false
            if s[i] != t[j] {
                return false;
            }
            let mut x = i + 1;
            // 统计 name 与 typed 当前连续相同字符的段长
            while x < m && s[x] == s[i] {
                x += 1;
            }
            let mut y = j + 1;
            while y < n && t[y] == t[j] {
                y += 1;
            }
            // typed 该字符连续次数少于 name，不可能是长按得到
            if x - i > y - j {
                return false;
            }
            i = x;
            j = y;
        }

        // 两字符串必须同时恰好匹配完毕
        i == m && j == n
    }
}
