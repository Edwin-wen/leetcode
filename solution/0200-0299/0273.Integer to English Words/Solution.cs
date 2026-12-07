// ============================================================================
// 273. 整数转换英文表示 - 方法一：千分位分组 + 三位数递归转换
//
// 【题目描述】
// 将非负整数 num 转换为其对应的英文表示。
//
// 示例 1：
//
// 输入：num = 123
// 输出："One Hundred Twenty Three"
//
// 示例 2：
//
// 输入：num = 12345
// 输出："Twelve Thousand Three Hundred Forty Five"
//
// 示例 3：
//
// 输入：num = 1234567
// 输出："One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"
//
// 提示：
//
// - 0 <= num <= 2^31 - 1
//
// 【算法思路】
// 英文数字按千分位（每 3 位一组）组织读法，单位依次为 Billion（10^9）、Million（10^6）、Thousand（10^3）和个级（1）。
// 先特判 num == 0 返回 「Zero」。随后从 10^9 开始每次除以 1000 提取当前三位分段 cur：若 cur == 0 则跳过该组（避免读出多余单位）；否则调用辅助函数 transfer(cur) 将不超过 999 的整数转为英文，再拼上对应大单位。
// transfer(n) 内部按 n < 20（直接查 lt20 表）、n < 100（查 tens 表加个位递归）、n >= 100（百位加 Hundred 及余数递归）逐层拼出。
//
// 【图示推演】
// 以 num = 1234567 为例：
//   i=10^9 (Billion):  cur=0 -> 跳过
//   i=10^6 (Million):  cur=1 -> transfer(1)=「One」 + 「Million」
//   i=10^3 (Thousand): cur=234 -> transfer(234)=「Two Hundred Thirty Four」 + 「Thousand」
//   i=1    (个级):     cur=567 -> transfer(567)=「Five Hundred Sixty Seven」
// 拼接结果：「One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven」
//
// 【复杂度分析】
// 时间复杂度：O(log10(num))（针对 32 位整数最多 4 组、每组最多 3 位，视为 O(1) 常数操作）。
// 空间复杂度：O(1)，查表数组与递归深度（最多 3 层）均为常数。
// ============================================================================

public class Solution {
    private readonly string[] lt20 = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight",
        "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
        "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private readonly string[] tens = {
        "", "Ten", "Twenty", "Thirty", "Forty", "Fifty",
        "Sixty", "Seventy", "Eighty", "Ninety"
    };

    private readonly string[] thousands = { "Billion", "Million", "Thousand", "" };

    public string NumberToWords(int num) {
        // 0 单独处理返回 Zero
        if (num == 0) {
            return "Zero";
        }

        string res = "";
        // 自高到低按 1000 为进制拆出每组三位数
        for (int i = 1000000000, j = 0; i > 0; i /= 1000, ++j) {
            int cur = num / i;
            if (cur == 0) {
                continue;
            }
            if (res.Length > 0) {
                res += " ";
            }
            // 拼接三位数字读法与对应千分位量级词
            res += Transfer(cur);
            if (thousands[j].Length > 0) {
                res += " " + thousands[j];
            }
            num %= i;
        }
        return res;
    }

    // 分 <20、<100、>=100 三档递归拼出三位以内英文
    private string Transfer(int num) {
        if (num == 0) {
            return "";
        }
        if (num < 20) {
            return lt20[num];
        }
        if (num < 100) {
            if (num % 10 == 0) {
                return tens[num / 10];
            }
            return tens[num / 10] + " " + Transfer(num % 10);
        }
        if (num % 100 == 0) {
            return lt20[num / 100] + " Hundred";
        }
        return lt20[num / 100] + " Hundred " + Transfer(num % 100);
    }
}
