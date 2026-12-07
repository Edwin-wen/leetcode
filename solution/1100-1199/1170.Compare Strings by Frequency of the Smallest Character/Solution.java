// clang-format off
// ============================================================================
// 1170. 比较字符串最小字母出现频次 - 方法一：排序 + 二分查找
//
// 【题目描述】
// 定义一个函数 f(s)，统计 s 中（按字典序比较）最小字母的出现频次 ，其中 s 是一个非空字符串。
//
// 例如，若 s = "dcce"，那么 f(s) = 2，因为字典序最小字母是 "c"，它出现了 2 次。
//
// 现在，给你两个字符串数组待查表 queries 和词汇表 words 。对于每次查询 queries[i] ，需统计 words 中满足 f(queries[i]) f(W) 的 词的数目 ，W 表示词汇表 words 中的每个词。
//
// 请你返回一个整数数组 answer 作为答案，其中每个 answer[i] 是第 i 次查询的结果。
//
// 示例 1：
//
// 输入：queries = ["cbd"], words = ["zaaaz"]
// 输出：[1]
// 解释：查询 f("cbd") = 1，而 f("zaaaz") = 3 所以 f("cbd") 示例 2：
//
// 输入：queries = ["bbb","cc"], words = ["a","aa","aaa","aaaa"]
// 输出：[1,2]
// 解释：第一个查询 f("bbb") f("cc")。
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
// - queries[i][j]、words[i][j] 都由小写英文字母组成
//
// 【算法思路】
// 定义函数 f(s)：用长度为 26 的计数数组统计各小写字母频次，从 「a」 到 「z」 找到第一个非零计数即为最小字母频次。
// 先计算 words 中所有单词的 f(w) 存入数组 nums 并升序排序；随后对每个查询 q 计算 x = f(q)。
// 在有序数组 nums 中二分查找第一个严格大于 x 的位置 l（即 upper_bound），则右侧元素数量 n - l 即为满足 f(q) < f(w) 的词数。
//
// 【图示推演】
// queries = [「bbb」, 「cc」], words = [「a」, 「aa」, 「aaa」, 「aaaa」]
// f(words) = [1, 2, 3, 4] -> 排序后 nums = [1, 2, 3, 4], n = 4
// q=「bbb」: x=f(「bbb」)=3 -> upper_bound(3) 下标 l=3 -> 4 - 3 = 1
// q=「cc」 : x=f(「cc」)=2  -> upper_bound(2) 下标 l=2 -> 4 - 2 = 2
// 最终返回 [1, 2]
//
// 【复杂度分析】
// 时间复杂度 O((n + q) * M + n log n + q log n)，M 为字符串最大长度；空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int n = words.length;
        int[] nums = new int[n];
        // 预处理 words 中每个单词的最小字母频次并排序
        for (int i = 0; i < n; ++i) {
            nums[i] = f(words[i]);
        }
        Arrays.sort(nums);
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int x = f(queries[i]);
            int l = 0, r = n;
            // 二分查找首个严格大于 x 的位置 l，确保 [l, n) 均满足 f(w) > x
            while (l < r) {
                int mid = (l + r) >> 1;
                if (nums[mid] > x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            ans[i] = n - l;
        }
        return ans;
    }

    private int f(String s) {
        // 按字母表顺序扫描计数数组，首个非零项即为最小字母频次
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        for (int x : cnt) {
            if (x > 0) {
                return x;
            }
        }
        return 0;
    }
}