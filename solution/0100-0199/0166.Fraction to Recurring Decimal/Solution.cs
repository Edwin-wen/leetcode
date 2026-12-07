// ============================================================================
// 166. 分数到小数 - 方法一：数学 + 哈希表
//
// 【题目描述】
// 给定两个整数，分别表示分数的分子 numerator 和分母 denominator，以 字符串形式返回小数 。
//
// 如果小数部分为循环小数，则将循环的部分括在括号内。
//
// 如果存在多个答案，只需返回 任意一个 。
//
// 对于所有给定的输入，保证 答案字符串的长度小于 10^4 。
//
// 注意，如果分数可以表示为有限长度的字符串，则 必须 返回它。
//
// 示例 1：
//
// 输入：numerator = 1, denominator = 2
// 输出："0.5"
//
// 示例 2：
//
// 输入：numerator = 2, denominator = 1
// 输出："2"
//
// 示例 3：
//
// 输入：numerator = 4, denominator = 333
// 输出："0.(012)"
//
// 提示：
//
// - -2^31 <= numerator, denominator <= 2^31 - 1
//
// - denominator != 0
//
// 【算法思路】
// 模拟长除法过程：先特判分子为 0 返回 「0」，再用异或判断商的符号，并将分子分母转为 64 位整数取绝对值以防 -2^31 溢出。
// 先计算整数部分 a / b 与初始余数 a %= b；若余数为 0 说明可整除，直接返回；否则追加小数点并进入小数长除法。
// 使用哈希表记录「每个非零余数首次出现时结果字符串的长度（下标）」。每轮将余数乘 10 除以 b 得到下一位小数并更新余数，
// 一旦某个余数再次出现，说明从它首次出现的位置到当前末尾形成无限循环节，在记录位置插入 '(' 并于末尾追加 ')' 即可。
//
// 【图示推演】
// numerator = 4, denominator = 333
//   整数部分: 4/333 = 0, 余数 a = 4 -> 结果 「0.」
//   步骤1: d[4]=2, 40/333=0, a=40  -> 「0.0」
//   步骤2: d[40]=3, 400/333=1, a=67 -> 「0.01」
//   步骤3: d[67]=4, 670/333=2, a=4  -> 「0.012」, 余数 4 已在 d[4]=2 出现!
//   插入括号: 在下标 2 插入 '(' 并在末尾加 ')' -> 「0.(012)」
//
// 【复杂度分析】
// 时间复杂度：O(l)，其中 l 为最终输出字符串长度（除每步 O(1) 哈希操作外，插入 '(' 至多一次 O(l)）。
// 空间复杂度：O(l)，哈希表最多存储小数部分中出现的所有不同余数。
// ============================================================================

﻿public class Solution {
    public string FractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        // 分子分母异号时结果带负号
        bool neg = (numerator > 0) ^ (denominator > 0);
        sb.Append(neg ? "-" : "");
        // 强转为 long 后取绝对值以防 int.MinValue 溢出
        long a = Math.Abs((long)numerator), b = Math.Abs((long)denominator);
        sb.Append(a / b);
        a %= b;
        if (a == 0) {
            return sb.ToString();
        }
        sb.Append(".");
        Dictionary<long, int> d = new Dictionary<long, int>();
        while (a != 0) {
            // 在扩展该位商之前记录当前余数对应的下标
            d[a] = sb.Length;
            a *= 10;
            sb.Append(a / b);
            a %= b;
            // 余数重复出现即定位循环节起点，插入左括号并闭合右括号
            if (d.ContainsKey(a)) {
                sb.Insert(d[a], "(");
                sb.Append(")");
                break;
            }
        }
        return sb.ToString();
    }
}