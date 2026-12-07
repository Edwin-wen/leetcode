// ============================================================================
// 168. Excel 表列名称 - 方法一：偏移 26 进制转换
//
// 【题目描述】
// 给你一个整数 columnNumber ，返回它在 Excel 表中相对应的列名称。
//
// 例如：
//
// A -> 1
// B -> 2
// C -> 3
// ...
// Z -> 26
// AA -> 27
// AB -> 28
// ...
//
// 示例 1：
//
// 输入：columnNumber = 1
// 输出："A"
//
// 示例 2：
//
// 输入：columnNumber = 28
// 输出："AB"
//
// 示例 3：
//
// 输入：columnNumber = 701
// 输出："ZY"
//
// 示例 4：
//
// 输入：columnNumber = 2147483647
// 输出："FXSHRXW"
//
// 提示：
//
// - 1
//
// 【算法思路】
// Excel 列名是用 A~Z 表示 1~26 的「无零」26 进制：普通 26 进制在余数为 0 时写 0，而此处余数为 0 对应 Z（即 26）。
// 因此每轮提取最低位前，先将 columnNumber 减 1，使原本的 [1..26] 整体左移到 [0..25]：
// 此时 columnNumber % 26 恰好对应 'A' + [0..25]，随后令 columnNumber /= 26 处理更高位，最后反转字符顺序即可。
//
// 【图示推演】
// columnNumber = 701 (预期 「ZY」)
//   第1轮: 701 - 1 = 700 -> 700 % 26 = 24 ('Y'), 商 700 / 26 = 26
//   第2轮:  26 - 1 =  25 ->  25 % 26 = 25 ('Z'), 商  25 / 26 = 0
//   结束并反转 「YZ」 -> 「ZY」
//
// 【复杂度分析】
// 时间复杂度：O(log_26(columnNumber))，循环次数等于列名称的字符数。
// 空间复杂度：O(log_26(columnNumber))（或视为结果长度），用于暂存结果字符。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn convert_to_title(column_number: i32) -> String {
        let mut ret = String::from("");
        let mut column_number = column_number;

        while column_number > 0 {
            // 若当前值不超过 26，直接映射为单字母并结束
            if column_number <= 26 {
                ret.push((('A' as u8) + (column_number as u8) - 1) as char);
                break;
            } else {
                let mut left = column_number % 26;
                // 余数为 0 代表该位为 26（即 'Z'），否则为余数本身
                left = if left == 0 { 26 } else { left };
                ret.push((('A' as u8) + (left as u8) - 1) as char);
                // 按 (n - 1) / 26 消除进位后继续向高位分解
                column_number = (column_number - 1) / 26;
            }
        }

        ret.chars().rev().collect()
    }
}
