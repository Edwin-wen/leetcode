// clang-format off
// ============================================================================
// 1717. 删除子字符串的最大得分 - 方法一：贪心 + 计数模拟栈
//
// 【算法思路】
// 若 x < y，交换字符「a」「b」与分值 x、y，统一假设删除「ab」的得分 x >= 删除「ba」的得分 y。
// 非「a」「b」字符会将字符串划分为若干独立的仅含「a」「b」的子段；在任意子段内，总删除次数固定为 min(a个数, b个数)，因此贪心地优先消除高分对「ab」必然最优。
// 遍历子段时用 cnt1、cnt2 记录未匹配的「a」「b」数量：遇「b」且 cnt1 > 0 时立即消除「ab」得 x 分；遇到分隔字符或遍历结束时，用 min(cnt1, cnt2) 结算剩余的「ba」得 y 分。
//
// 【图示推演】
// 例：s = 「cdbcbbaaabab」, x = 4, y = 5
// 因 x < y，交换得 a='b', b='a', x=5(删ba), y=4(删ab)
// 仅含 a/b 的子段 「bbaaabab」 扫描过程（优先匹配 a='b' 后接 b='a'）：
//   b(cnt1=1) -> b(cnt1=2) -> a(匹配+5, cnt1=1) -> a(匹配+5, cnt1=0)
//   -> a(cnt2=1) -> b(cnt1=1) -> a(匹配+5, cnt1=0) -> b(cnt1=1)
//   段尾结算低分对：min(cnt1=1, cnt2=1) * 4 = 4，总计 15 + 4 = 19
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 s 的长度，仅需一次线性遍历。
// - 空间复杂度：O(1)，仅维护常数个计数器变量。
// ============================================================================
// clang-format on

class Solution {
    public int maximumGain(String s, int x, int y) {
        char a = 'a', b = 'b';
        // 保证 x >= y，统一优先消除高分对 ab
        if (x < y) {
            int t = x;
            x = y;
            y = t;
            char c = a;
            a = b;
            b = c;
        }
        int ans = 0, cnt1 = 0, cnt2 = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            if (c == a) {
                cnt1++;
            } else if (c == b) {
                if (cnt1 > 0) {
                    // 匹配高分对 ab 并累加得分 x
                    ans += x;
                    cnt1--;
                } else {
                    cnt2++;
                }
            } else {
                // 遇到分隔字符，结算剩余低分对 ba 并重置计数
                ans += Math.min(cnt1, cnt2) * y;
                cnt1 = 0;
                cnt2 = 0;
            }
        }
        // 结算字符串末尾剩余的低分对
        ans += Math.min(cnt1, cnt2) * y;
        return ans;
    }
}