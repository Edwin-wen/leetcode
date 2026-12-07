// clang-format off
// ============================================================================
// 3703. 移除K-平衡子字符串 - 方法一：栈
//
// 【算法思路】
// 1. 使用栈 stk 维护压缩后的字符序列，栈中每个元素为 (ch, count)，表示连续 count 个相同字符 ch。
// 2. 遍历字符串 s，若当前字符与栈顶字符相同则累加栈顶计数，否则新压入 (c, 1)。
// 3. 每当当前字符为 ')' 且栈中至少有两个分段时，检查栈顶是否恰好有 k 个 ')' 且其下方分段至少有 k 个 '('；若满足，则弹出栈顶 k 个 ')' 并将下方 '(' 的计数减去 k（若减为 0 则一并弹出）。最后将栈内剩余分段展开拼接即可。
//
// 【图示推演】
// 示例: s = 「(())」, k = 1
//   读 '(' -> stk=[['(', 1]]
//   读 '(' -> stk=[['(', 2]]
//   读 ')' -> stk=[['(', 2], [')', 1]] -> 触发消除 -> stk=[['(', 1]]
//   读 ')' -> stk=[['(', 1], [')', 1]] -> 触发消除 -> stk=[]
//   返回 「」
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈和出栈一次。
// 空间复杂度：O(n)，栈最多存储 O(n) 个分段。
// ============================================================================
// clang-format on

class Solution {
    public String removeSubstring(String s, int k) {
        // 栈中保存 [字符, 连续出现次数] 的游程编码
        List<int[]> stk = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if (!stk.isEmpty() && stk.get(stk.size() - 1)[0] == c) {
                stk.get(stk.size() - 1)[1] += 1;
            } else {
                stk.add(new int[] {c, 1});
            }
            if (c == ')' && stk.size() > 1) {
                int[] top = stk.get(stk.size() - 1);
                int[] prev = stk.get(stk.size() - 2);
                // 栈顶恰好有 k 个 ')' 且前一段至少有 k 个 '(' 时执行消除
                if (top[1] == k && prev[1] >= k) {
                    stk.remove(stk.size() - 1);
                    prev[1] -= k;
                    if (prev[1] == 0) {
                        stk.remove(stk.size() - 1);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        // 将栈中剩余分段展开拼接为最终结果
        for (int[] pair : stk) {
            for (int i = 0; i < pair[1]; i++) {
                sb.append((char) pair[0]);
            }
        }
        return sb.toString();
    }
}
