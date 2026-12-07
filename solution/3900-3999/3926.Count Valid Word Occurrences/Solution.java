// clang-format off
// ============================================================================
// 3926. 有效单词计数 - 方法一：计数
// 【算法思路】
// 先将 chunks 顺序拼接成完整字符串 s，再用双指针从左到右切分所有极大有效单词并用哈希表 cnt 统计频次。
// 扫描时跳过作为分隔符的空格和连字符；遇到小写字母作为单词起点后，向右延伸直到遇到空格或非法连字符（即连字符后无字符或后接空格/连字符），截取 s[i..j) 计入 cnt，最后逐一查表回答 queries。
// 【图示推演】
// 以 chunks = [「a--b a-」, 「-c」] 为例，拼接得 s = 「a--b a--c」：
// i=0('a'): j=1 为 '-' 且 s[2]='-' 不合法 -> 切出 「a」
// 跳过 '--'，i=3('b'): j=4 为 ' ' -> 切出 「b」
// i=5('a'): j=6 为 '-' 且 s[7]='-' 不合法 -> 切出 「a」；跳过 '--' 切出 「c」
// cnt = {'a': 2, 'b': 1, 'c': 1} -> 查询 [「a」, 「b」, 「c」] 得 [2, 1, 1]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为 chunks 总长度，m 为 queries 总长度。
// 空间复杂度：O(n)，用于存储拼接字符串与单词频次哈希表。
// ============================================================================
// clang-format on

class Solution {
    public int[] countWordOccurrences(String[] chunks, String[] queries) {
        StringBuilder sb = new StringBuilder();
        for (String chunk : chunks) {
            sb.append(chunk);
        }
        String s = sb.toString();
        int n = s.length();
        Map<String, Integer> cnt = new HashMap<>();
        int i = 0;
        while (i < n) {
            char c = s.charAt(i);
            // 跳过作为分隔符的空格或前导连字符
            if (c == ' ' || c == '-') {
                i++;
                continue;
            }
            int j = i;
            while (j < n) {
                char cj = s.charAt(j);
                if (cj == ' ') {
                    break;
                }
                // 遇到连字符时检查后继是否为小写字母，否则截断单词
                if (cj == '-') {
                    if (j + 1 < n) {
                        char cnext = s.charAt(j + 1);
                        if (cnext == ' ' || cnext == '-') {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                j++;
            }
            // 截取完整有效单词并累加出现次数
            String word = s.substring(i, j);
            cnt.put(word, cnt.getOrDefault(word, 0) + 1);
            i = j;
        }
        int[] ans = new int[queries.length];
        for (int k = 0; k < queries.length; k++) {
            ans[k] = cnt.getOrDefault(queries[k], 0);
        }
        return ans;
    }
}
