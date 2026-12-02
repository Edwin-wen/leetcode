// clang-format off
// ============================================================================
// 1190. 反转每对括号间的子串 - 方法二：脑筋急转弯（括号跳转）
// 【算法思路】
// 1. 预先用栈求出每对匹配括号的配对下标数组 d，使得 d[i] 与 d[j] 互为配对括号的位置。
// 2. 从下标 0 以步长 x = 1 出发遍历：每遇到括号 ( 或 )，立刻跳转到其配对位置 d[i] 并将方向取反 x = -x；遇到字母则直接加入答案。
// 【图示推演】
// s = 「(u(love)i)」, 配对 d: 0<->9, 2<->7
// i=0 '(' -> 跳至 9, x=-1 -> i=8 'i' -> i=7 ')' -> 跳至 2, x=+1
// i=3..6 依次读 'l','o','v','e' -> i=7 ')' -> 跳至 2, x=-1
// i=1 'u' -> i=0 '(' -> 跳至 9, x=+1 -> i=10 越界结束，答案 「iloveu」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多被访问一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String reverseParentheses(String s) {
        int n = s.length();
        int[] d = new int[n];
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '(') {
                stk.push(i);
            } else if (s.charAt(i) == ')') {
                int j = stk.pop();
                // 预处理记录每对括号的双向跳转下标
                d[i] = j;
                d[j] = i;
            }
        }
        StringBuilder ans = new StringBuilder();
        int i = 0, x = 1;
        while (i < n) {
            if (s.charAt(i) == '(' || s.charAt(i) == ')') {
                // 遇括号跳转到配对位置并反转遍历方向
                i = d[i];
                x = -x;
            } else {
                ans.append(s.charAt(i));
            }
            // 按当前步长 x 移动下标
            i += x;
        }
        return ans.toString();
    }
}
