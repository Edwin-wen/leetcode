// clang-format off
// ============================================================================
// 844. 比较含退格的字符串 - 方法一：逆序双指针
// 【算法思路】
// 退格符 '#' 只影响其左侧的字符，因此从右向左逆序扫描两个字符串，可以在 O(1) 额外空间内逐个找出真正留存的有效字符并进行比较。
// 使用双指针 i、j 分别从 s、t 末尾出发，配合退格计数器 skip：遇到 '#' 则 skip 加 1 并左移；遇到普通字符且 skip > 0 则消费一次退格（skip 减 1 并左移）；直到 skip == 0 找到当前有效字符。
// 若两串均找到有效字符但不同，或一串已耗尽而另一串仍有有效字符，则返回 false；全部比对通过返回 true。
// 【图示推演】
// 以 s = 「ab#c」, t = 「ad#c」 为例：
//   第 1 轮: s 有效字符 'c'(i=3), t 有效字符 'c'(j=3) -> 相等，左移
//   第 2 轮: s 遇 '#' 跳过 'b' 停在 'a'(i=0)；t 遇 '#' 跳过 'd' 停在 'a'(j=0) -> 相等，左移
//   第 3 轮: i=-1, j=-1 均结束 -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为 s 和 t 的长度，每个字符最多访问一次。
// 空间复杂度：O(1)，仅使用常数个指针与计数变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int skip1 = 0, skip2 = 0;
        for (; i >= 0 || j >= 0; --i, --j) {
            // 逆序扫描 s，利用 skip1 跳过被退格删除的字符
            while (i >= 0) {
                if (s.charAt(i) == '#') {
                    ++skip1;
                    --i;
                } else if (skip1 > 0) {
                    --skip1;
                    --i;
                } else {
                    break;
                }
            }
            // 逆序扫描 t，利用 skip2 跳过被退格删除的字符
            while (j >= 0) {
                if (t.charAt(j) == '#') {
                    ++skip2;
                    --j;
                } else if (skip2 > 0) {
                    --skip2;
                    --j;
                } else {
                    break;
                }
            }
            // 比较当前有效字符；若不匹配或长度不一致返回 false
            if (i >= 0 && j >= 0) {
                if (s.charAt(i) != t.charAt(j)) {
                    return false;
                }
            } else if (i >= 0 || j >= 0) {
                return false;
            }
        }
        return true;
    }
}