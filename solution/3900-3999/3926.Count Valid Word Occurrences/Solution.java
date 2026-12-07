// clang-format off
// ============================================================================
// 3926. 有效单词计数 - 方法一：计数
// 【题目描述】
// 给你一个字符串数组 chunks。按顺序将这些字符串拼接起来，形成一个字符串 s。
//
// 另给定一个字符串数组 queries。
//
// 单词 定义为 s 的一个 子串，并满足：
//
// - 由小写英文字母（'a' 到 'z'）组成；
//
// - 可以包含连字符（'-'），但仅当每个连字符两侧都被小写英文字母包围时才允许；
//
// - 它不是某个同样满足上述条件更长子串的一部分。
//
// 任何不是小写英文字母或合法连字符的字符都会作为分隔符。
//
// 返回一个整数数组 ans，其中 ans[i] 表示 queries[i] 作为单词在 s 中出现的次数。
//
// 子串 是字符串中一个连续的 非空 字符序列。
//
// 示例 1：
//
// 输入： chunks = ["hello wor","ld hello"], queries = ["hello","world","wor"]
//
// 输出： [2,1,0]
//
// 解释：
//
// - 将 chunks 中的所有字符串拼接后，得到 s = "hello world hello"。
//
// - s 中的有效单词为 "hello"（出现两次）和 "world"（出现一次）。
//
// - 因此，ans = [2, 1, 0]。
//
// 示例 2：
//
// 输入： chunks = ["a--b a-","-c"], queries = ["a","b","c"]
//
// 输出： [2,1,1]
//
// 解释：
//
// - 将 chunks 中的所有字符串拼接后，得到 s = "a--b a--c"。
//
// - s 中的有效单词为 "a"（出现两次）、"b"（出现一次）和 "c"（出现一次）。
//
// - 因此，ans = [2, 1, 1]。
//
// 示例 3：
//
// 输入： chunks = ["hello"], queries = ["hello","ell"]
//
// 输出： [1,0]
//
// 解释：
//
// - s 中唯一的有效单词是 "hello"，出现一次。
//
// - 因此，ans = [1, 0]。
//
// 提示：
//
// - 1 <= chunks.length <= 10^5
//
// - 1 <= chunks[i].length <= 10^5
//
// - chunks[i] 可以由小写英文字母、空格和连字符组成。
//
// - 所有 chunks 中字符串的总长度不超过 10^5
//
// - 1 <= queries.length <= 10^5
//
// - 1 <= queries[i].length <= 10^5
//
// - queries[i] 是一个有效单词
//
// - 所有 queries 中字符串的总长度不超过 10^5
//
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
