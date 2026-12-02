// clang-format off
// ============================================================================
// 2384. 最大回文数字 - 方法一：统计 + 贪心
// 【算法思路】
// 统计 0~9 每个数字的出现频次。回文串至多允许一个数字出现奇数次并置于正中心，因此从 9 到 0 找到最大的奇数频次数字作为中心字符，并将其频次减 1。
// 将其余数字频次减半后按 0~9（或 9~0）对称拼接到中心两侧，最后去除两端的前导零；若结果为空，说明原串全为 0，返回「0」。
// 【图示推演】
// 以 num = 「444947137」 为例：
//   频次统计：1->1, 3->1, 4->4, 7->2, 9->1
//   选最大奇数中心：mid = 「9」(cnt[9] 减为 0)
//   半边偶次拼接：4 放 2 次，7 放 1 次 -> 左半 「744」，右半 「447」
//   合并去前导零： 「744」 + 「9」 + 「447」 = 「7449447」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 num 的长度，统计频次与构造结果均为线性。
// 空间复杂度：O(n)，用于存储构造的回文字符串（频次数组仅占 O(10) 常数空间）。
// ============================================================================
// clang-format on

class Solution {
    public String largestPalindromic(String num) {
        int[] cnt = new int[10];
        for (char c : num.toCharArray()) {
            // 统计每个数字 0~9 的出现频次
            ++cnt[c - '0'];
        }
        String mid = "";
        for (int i = 9; i >= 0; --i) {
            // 贪心选取最大的奇数频次数字作为中心字符
            if (cnt[i] % 2 == 1) {
                mid += i;
                --cnt[i];
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; ++i) {
            if (cnt[i] > 0) {
                // 频次减半后由小到大追加到右半部分
                cnt[i] >>= 1;
                sb.append(("" + i).repeat(cnt[i]));
            }
        }
        // 移除右半部分末尾的 0（对应左半前导零）
        while (sb.length() > 0 && sb.charAt(sb.length() - 1) == '0') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String t = sb.toString();
        // 反转拼接左半、中心与右半部分
        String ans = sb.reverse().toString() + mid + t;
        return "".equals(ans) ? "0" : ans;
    }
}