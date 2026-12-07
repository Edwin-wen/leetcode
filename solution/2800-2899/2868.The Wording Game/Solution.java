// clang-format off
// ============================================================================
// 2868. 单词游戏 - 方法一：模拟
//
// 【算法思路】
// 双方词表均按字典序递增，每一轮最优策略一定是选择己方词表中最靠前且比当前词 w 紧邻大的单词。
// 使用双指针 i, j 分别指向 Alice 和 Bob 的下一个候选词，k 表示当前回合（1 为 Bob，0 为 Alice）。
// 循环扫描当前玩家的词表，找到首个满足「首字母相同且字典序更大」或「首字母恰好大 1」的词并切换回合；若先耗尽词表则对手获胜。
//
// 【图示推演】
// 示例：a = [「avokado」, 「dabar」], b = [「brazil」]
// 初始：w = 「avokado」, i = 1, j = 0, k = 1 (轮到 Bob)
// Bob 检查 b[0]=「brazil」：'b'-'a'==1 合法 => w=「brazil」, k=0, j=1
// Alice 检查 a[1]=「dabar」：'d'-'b'=2 不合法 => i=2
// Alice 指针 i==len(a) 耗尽，无法出词 => 返回 false
//
// 【复杂度分析】
// - 时间复杂度 O(m + n)，每个单词最多被检查一次。
// - 空间复杂度 O(1)，仅使用常数个指针与状态变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean canAliceWin(String[] a, String[] b) {
        // i、j 分别为 Alice 和 Bob 的词表指针，k 为 true 表示轮到 Bob
        int i = 1, j = 0;
        boolean k = true;
        String w = a[0];
        while (true) {
            if (k) {
                if (j == b.length) {
                    return true;
                }
                // 判断 b[j] 是否比 w 紧邻大（同首字母更大或首字母恰好大 1）
                if ((b[j].charAt(0) == w.charAt(0) && w.compareTo(b[j]) < 0)
                    || b[j].charAt(0) - w.charAt(0) == 1) {
                    w = b[j];
                    k = !k;
                }
                ++j;
            } else {
                if (i == a.length) {
                    return false;
                }
                // 判断 a[i] 是否比 w 紧邻大，合法则更新 w 并切换回合
                if ((a[i].charAt(0) == w.charAt(0) && w.compareTo(a[i]) < 0)
                    || a[i].charAt(0) - w.charAt(0) == 1) {
                    w = a[i];
                    k = !k;
                }
                ++i;
            }
        }
    }
}