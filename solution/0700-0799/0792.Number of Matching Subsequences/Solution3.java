// clang-format off
// ============================================================================
// 792. 匹配子序列的单词数 - 方法三：预处理下标 + 二分查找
// 【题目描述】
// 给定字符串 s 和字符串数组 words, 返回 words[i] 中是s的子序列的单词个数 。
//
// 字符串的 子序列 是从原始字符串中生成的新字符串，可以从中删去一些字符(可以是none)，而不改变其余字符的相对顺序。
//
// - 例如， “ace” 是 “abcde” 的子序列。
//
// 示例 1:
//
// 输入: s = "abcde", words = ["a","bb","acd","ace"]
// 输出: 3
// 解释: 有三个是 s 的子序列的单词: "a", "acd", "ace"。
//
// Example 2:
//
// 输入: s = "dsahjpjauf", words = ["ahjpjau","ja","ahbwzgqnuk","tnmlanowax"]
// 输出: 2
//
// 提示:
//
// - 1 <= s.length <= 5 * 10^4
//
// - 1 <= words.length <= 5000
//
// - 1 <= words[i].length <= 50
//
// - words[i]和 s 都只由小写字母组成。
//
// 【算法思路】
// 先遍历主串 s，将每个字母出现的所有下标按递增顺序存入长度为 26 的列表数组 d 中。
// 对于每个单词 w，维护当前在 s 中匹配到的位置 i（初始为 -1）；依次遍历 w 的每个字符 c，在有序列表 d[c] 中二分查找第一个严格大于 i 的下标。
// 若不存在则说明 w 不是子序列；若全部字符都能找到合法下标，则答案加 1。
// 【图示推演】
// 以 s = 「abcde」 为例，d['a']=[0], d['b']=[1], d['c']=[2], d['d']=[3], d['e']=[4]：
//   检查 「ace」: i=-1 -> 'a' 找 > -1 得 0 -> 'c' 找 > 0 得 2 -> 'e' 找 > 2 得 4 -> 匹配成功
//   检查 「bb」:  i=-1 -> 'b' 找 > -1 得 1 -> 'b' 找 > 1 无结果 -> 匹配失败。
// 【复杂度分析】
// 时间复杂度：O(n + sum(|w_i|) * log n)，预处理 O(n)，每个字符二分查找耗时 O(log n)。
// 空间复杂度：O(n)，用于存储主串 s 中所有字符的下标列表。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] d = new List[26];

    public int numMatchingSubseq(String s, String[] words) {
        Arrays.setAll(d, k -> new ArrayList<>());
        for (int i = 0; i < s.length(); ++i) {
            // 预处理主串 s 中每个字母对应的递增下标列表
            d[s.charAt(i) - 'a'].add(i);
        }
        int ans = 0;
        for (String w : words) {
            if (check(w)) {
                ++ans;
            }
        }
        return ans;
    }

    private boolean check(String w) {
        int i = -1;
        for (int k = 0; k < w.length(); ++k) {
            int c = w.charAt(k) - 'a';
            // 二分查找 d[c] 中第一个严格大于 i 的位置
            int j = search(d[c], i);
            if (j == d[c].size()) {
                return false;
            }
            i = d[c].get(j);
        }
        return true;
    }

    private int search(List<Integer> t, int x) {
        int left = 0, right = t.size();
        while (left < right) {
            int mid = (left + right) >> 1;
            // 寻找第一个大于目标值 x 的下标（upper_bound）
            if (t.get(mid) > x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}