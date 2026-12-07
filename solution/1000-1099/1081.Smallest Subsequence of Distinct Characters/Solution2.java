// clang-format off
// ============================================================================
// 1081. 不同字符的最小子序列 - 方法二：单调栈 + 位掩码优化
// 【题目描述】
// 返回 s 字典序最小的子序列，该子序列包含 s 的所有不同字符，且只包含一次。
//
// 示例 1：
//
// 输入：s = "bcabc"
// 输出："abc"
//
// 示例 2：
//
// 输入：s = "cbacdcbc"
// 输出："acdb"
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - s 由小写英文字母组成
//
// 注意：该题与 316 https://leetcode.cn/problems/remove-duplicate-letters/ 相同
//
// 【算法思路】
// 与方法一相同的贪心单调栈思路：先预处理每个字符最后一次出现的下标 last。
// 由于仅包含 26 个小写英文字母，使用一个 32 位整数 mask 的第 (c - 'a') 位代替布尔数组或哈希集合，记录字符是否在栈中，弹出时通过异或清除对应位。
// 【图示推演】
// 以 s = 「bcabc」 为例，mask 用二进制位表示栈内字符集合：
//   i=0 「b」: 栈=[b], mask=010(2)
//   i=1 「c」: 栈=[b,c], mask=110(2)
//   i=2 「a」: 依次弹出 c,b 并异或清除对应位，入a -> 栈=[a], mask=001(2)
//   i=3,4 依次入 b,c -> 栈=[a,b,c]，返回 「abc」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符最多入栈、出栈各一次；空间复杂度：O(|Σ|)，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public String smallestSubsequence(String s) {
        int n = s.length();
        int[] last = new int[26];
        for (int i = 0; i < n; ++i) {
            // 预处理每个字符最后一次出现的下标
            last[s.charAt(i) - 'a'] = i;
        }
        Deque<Character> stk = new ArrayDeque<>();
        int mask = 0;
        for (int i = 0; i < n; ++i) {
            char c = s.charAt(i);
            if (((mask >> (c - 'a')) & 1) == 1) {
                continue;
            }
            // 栈顶大于当前字符且后方仍会出现时弹出，并异或清除对应掩码位
            while (!stk.isEmpty() && stk.peek() > c && last[stk.peek() - 'a'] > i) {
                mask ^= 1 << (stk.pop() - 'a');
            }
            stk.push(c);
            mask |= 1 << (c - 'a');
        }
        StringBuilder ans = new StringBuilder();
        for (char c : stk) {
            ans.append(c);
        }
        // Deque 头插方式使遍历顺序为逆序，反转后得到正确子序列
        return ans.reverse().toString();
    }
}