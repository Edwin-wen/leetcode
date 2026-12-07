// clang-format off
// ============================================================================
// 171. Excel 表列序号 - 方法一：进制转换
//
// 【题目描述】
// 给你一个字符串 columnTitle ，表示 Excel 表格中的列名称。返回 该列名称对应的列序号 。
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
// 示例 1:
//
// 输入: columnTitle = "A"
// 输出: 1
//
// 示例 2:
//
// 输入: columnTitle = "AB"
// 输出: 28
//
// 示例 3:
//
// 输入: columnTitle = "ZY"
// 输出: 701
//
// 提示：
//
// - 1 <= columnTitle.length <= 7
//
// - columnTitle 仅由大写英文组成
//
// - columnTitle 在范围 ["A", "FXSHRXW"] 内
//
// 【算法思路】
// 本题是 168 题的逆运算：Excel 列名将 'A'~'Z' 分别映射为数字 1~26，构成以 26 为基数的数制表示。
// 从左到右扫描字符串 columnTitle 的每一位字符 c，将其映射为数值 (c - 'A' + 1)，
// 按秦九韶算法（霍纳法则）不断迭代 ans = ans * 26 + (c - 'A' + 1)，即可得到对应的十进制列序号。
//
// 【图示推演】
// columnTitle = 「ZY」
//   初始: ans = 0
//   读 'Z' (26): ans = 0 * 26 + 26 = 26
//   读 'Y' (25): ans = 26 * 26 + 25 = 676 + 25 = 701
//   返回 701
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 columnTitle 的长度，需遍历一次。
// 空间复杂度：O(1)，仅用单个累加变量。
// ============================================================================
// clang-format on

class Solution {
    public int titleToNumber(String columnTitle) {
        int ans = 0;
        // 按从左到右（高位到低位）扫描字符串
        for (int i = 0; i < columnTitle.length(); ++i) {
            // 按基数 26 累加当前字符代表的 1~26 数值
            ans = ans * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return ans;
    }
}