// clang-format off
// ============================================================================
// 423. 从英文中重建数字 - 方法一：频次统计与特征字母消元
//
// 【题目描述】
// 给你一个字符串 s ，其中包含字母顺序打乱的用英文单词表示的若干数字（0-9）。按 升序 返回原始的数字。
//
// 示例 1：
//
// 输入：s = "owoztneoer"
// 输出："012"
//
// 示例 2：
//
// 输入：s = "fviefuro"
// 输出："45"
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s[i] 为 ["e","g","f","i","h","o","n","s","r","u","t","w","v","x","z"] 这些字符之一
//
// - s 保证是一个符合题目要求的字符串
//
// 【算法思路】
// 数字 0~9 的英文单词（zero, one, two, three, four, five, six, seven, eight, nine）之间存在字母重叠，但部分字母具有唯一性：
// 1. 唯一字母直接确定偶数数字：z->0, w->2, u->4, x->6, g->8；
// 2. 扣除上述数字后，次级唯一字母确定：h->3(扣8), f->5(扣4), s->7(扣6)；
// 3. 最后确定剩余数字：o->1(扣0,2,4), i->9(扣5,6,8)。按 0~9 升序拼接结果即可。
//
// 【图示推演】
// 字母消元依赖顺序：
//   第 1 层（独有字母）: z(0), w(2), u(4), x(6), g(8)
//   第 2 层（减去第1层）: h - cnt[8] = 3, f - cnt[4] = 5, s - cnt[6] = 7
//   第 3 层（减去前2层）: o - cnt[0,2,4] = 1, i - cnt[5,6,8] = 9
//   最终按 0 到 9 重复对应次数拼接。
//
// 【复杂度分析】
// 时间复杂度：O(n + |Σ|)，n 为字符串长度，|Σ| = 26 为小写字母表大小。
// 空间复杂度：O(|Σ|)，统计 26 个字母及 10 个数字频次。
// ============================================================================
// clang-format on

class Solution {
    public String originalDigits(String s) {
        int[] counter = new int[26];
        for (char c : s.toCharArray()) {
            ++counter[c - 'a'];
        }
        int[] cnt = new int[10];
        // 通过唯一特征字母直接统计偶数数字 0, 2, 4, 6, 8
        cnt[0] = counter['z' - 'a'];
        cnt[2] = counter['w' - 'a'];
        cnt[4] = counter['u' - 'a'];
        cnt[6] = counter['x' - 'a'];
        cnt[8] = counter['g' - 'a'];

        // 通过二级特征字母 h, f, s 扣除重叠后得出 3, 5, 7
        cnt[3] = counter['h' - 'a'] - cnt[8];
        cnt[5] = counter['f' - 'a'] - cnt[4];
        cnt[7] = counter['s' - 'a'] - cnt[6];

        // 通过字母 o, i 扣除前面数字占比求出 1 和 9
        cnt[1] = counter['o' - 'a'] - cnt[0] - cnt[2] - cnt[4];
        cnt[9] = counter['i' - 'a'] - cnt[5] - cnt[6] - cnt[8];

        StringBuilder sb = new StringBuilder();
        // 从 0 到 9 升序构造还原结果
        for (int i = 0; i < 10; ++i) {
            for (int j = 0; j < cnt[i]; ++j) {
                sb.append(i);
            }
        }
        return sb.toString();
    }
}