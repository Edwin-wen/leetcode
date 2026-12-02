// clang-format off
// ============================================================================
// 423. 从英文中重建数字 - 方法一：频次统计与特征字母消元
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
public:
    string originalDigits(string s) {
        vector<int> counter(26);
        for (char c : s) ++counter[c - 'a'];
        vector<int> cnt(10);
        // 利用各自独有的特征字母 z/w/u/x/g 直接确定 0/2/4/6/8 的数量
        cnt[0] = counter['z' - 'a'];
        cnt[2] = counter['w' - 'a'];
        cnt[4] = counter['u' - 'a'];
        cnt[6] = counter['x' - 'a'];
        cnt[8] = counter['g' - 'a'];

        // 扣除已确定数字的共享字母，依次解出 3、5、7 的数量
        cnt[3] = counter['h' - 'a'] - cnt[8];
        cnt[5] = counter['f' - 'a'] - cnt[4];
        cnt[7] = counter['s' - 'a'] - cnt[6];

        // 利用剩余的 o 和 i 分别解出 1 与 9 的数量
        cnt[1] = counter['o' - 'a'] - cnt[0] - cnt[2] - cnt[4];
        cnt[9] = counter['i' - 'a'] - cnt[5] - cnt[6] - cnt[8];

        string ans;
        // 按数字 0~9 升序拼接出最终字符串
        for (int i = 0; i < 10; ++i)
            for (int j = 0; j < cnt[i]; ++j)
                ans += char(i + '0');
        return ans;
    }
};