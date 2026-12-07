// clang-format off
// ============================================================================
// 1209. 删除字符串中的所有相邻重复项 II - 方法一：栈（字符 + 连续计数）
// 【题目描述】
// 给你一个字符串 s，「k 倍重复项删除操作」将会从 s 中选择 k 个相邻且相等的字母，并删除它们，使被删去的字符串的左侧和右侧连在一起。
//
// 你需要对 s 重复进行无限次这样的删除操作，直到无法继续为止。
//
// 在执行完所有删除操作后，返回最终得到的字符串。
//
// 本题答案保证唯一。
//
// 示例 1：
//
// 输入：s = "abcd", k = 2
// 输出："abcd"
// 解释：没有要删除的内容。
//
// 示例 2：
//
// 输入：s = "deeedbbcccbdaa", k = 3
// 输出："aa"
// 解释：
// 先删除 "eee" 和 "ccc"，得到 "ddbbbdaa"
// 再删除 "bbb"，得到 "dddaa"
// 最后删除 "ddd"，得到 "aa"
//
// 示例 3：
//
// 输入：s = "pbbcggttciiippooaais", k = 2
// 输出："ps"
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - 2 <= k <= 10^4
//
// - s 中只含有小写英文字母。
//
// 【算法思路】
// 1. 维护一个栈，栈中每个元素记录 (字符, 当前连续出现次数)。遍历字符串 s，若当前字符与栈顶字符相同，则将栈顶计数加 1 并对 k 取模；若归零则弹出栈顶完成一次 k 倍消除。
// 2. 若栈为空或栈顶字符不同，则将 (c, 1) 入栈；遍历结束后按栈中顺序展开剩余字符与次数即得答案。
// 【图示推演】
// s = 「deeedbbcccbdaa」, k = 3
// 读入 d, eee -> e 满 3 弹出 -> stk=[(d,1)]
// 读入 d -> 合并为 (d,2); 读入 bb, ccc(弹出), b -> b 满 3 弹出 -> stk=[(d,2)]
// 读入 d -> d 满 3 弹出 -> 读入 aa -> stk=[(a,2)] -> 结果 「aa」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈出栈一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public String removeDuplicates(String s, int k) {
        Deque<int[]> stk = new ArrayDeque<>();
        for (int i = 0; i < s.length(); ++i) {
            int j = s.charAt(i) - 'a';
            if (!stk.isEmpty() && stk.peek()[0] == j) {
                // 与栈顶字符一致时计数加 1 并对 k 取模
                stk.peek()[1] = (stk.peek()[1] + 1) % k;
                if (stk.peek()[1] == 0) {
                    // 凑满 k 个相邻相同字符时弹出消除
                    stk.pop();
                }
            } else {
                stk.push(new int[] {j, 1});
            }
        }
        StringBuilder ans = new StringBuilder();
        for (var e : stk) {
            char c = (char) (e[0] + 'a');
            for (int i = 0; i < e[1]; ++i) {
                ans.append(c);
            }
        }
        // ArrayDeque 迭代顺序为栈顶到栈底，最后需反转
        ans.reverse();
        return ans.toString();
    }
}