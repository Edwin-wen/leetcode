// clang-format off
// ============================================================================
// 3170. 删除星号以后字典序最小的字符串 - 方法一：按字符记录下标
//
// 【算法思路】
// 为使剩余字符串字典序最小，遇到星号时应删除其左侧字典序最小且下标最靠右的字符（保留靠左的小字符更利于字典序）。
// 使用 26 个栈（或列表）按字母分别存储已出现字符的下标，并用布尔数组 rem 标记被删除的位置。
// 从左到右扫描字符串：非星号字符将其下标压入对应字母栈；遇到星号时标记自身删除，并从小到大找到第一个非空字母栈弹出栈顶下标标记删除。最后按原序拼接未被删除的字符。
//
// 【图示推演】
// 以 s = 「aaba*」 为例：
//   i=0 'a' -> g['a'] = [0]
//   i=1 'a' -> g['a'] = [0, 1]
//   i=2 'b' -> g['b'] = [2]
//   i=3 'a' -> g['a'] = [0, 1, 3]
//   i=4 '*' -> 标记 rem[4]=true，最小非空桶为 'a'，弹出最右下标 3 并标记 rem[3]=true
//   剩余未删除下标 [0, 1, 2] -> 拼接结果 「aab」
//
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|)，空间复杂度：O(n)，其中 n 为字符串长度，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public String clearStars(String s) {
        // 为 26 个小写字母分别创建下标栈
        Deque<Integer>[] g = new Deque[26];
        Arrays.setAll(g, k -> new ArrayDeque<>());
        int n = s.length();
        boolean[] rem = new boolean[n];
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '*') {
                rem[i] = true;
                for (int j = 0; j < 26; ++j) {
                    if (!g[j].isEmpty()) {
                        // 从小到大找到首个非空字母栈，弹出最右下标并标记删除
                        rem[g[j].pop()] = true;
                        break;
                    }
                }
            } else {
                // 将当前字母下标压入对应栈中
                g[s.charAt(i) - 'a'].push(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            if (!rem[i]) {
                // 收集所有未被标记删除的字符
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}