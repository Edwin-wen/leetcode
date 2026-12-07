// clang-format off
// ============================================================================
// 2559. 统计范围内的元音字符串数 - 方法一：预处理 + 二分查找
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串数组 words 以及一个二维整数数组 queries 。
//
// 每个查询 queries[i] = [l_i, r_i] 会要求我们统计在 words 中下标在 l_i 到 r_i 范围内（包含 这两个值）并且以元音开头和结尾的字符串的数目。
//
// 返回一个整数数组，其中数组的第 i 个元素对应第 i 个查询的答案。
//
// 注意：元音字母是 'a'、'e'、'i'、'o' 和 'u' 。
//
// 示例 1：
//
// 输入：words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
// 输出：[2,3,0]
// 解释：以元音开头和结尾的字符串是 "aba"、"ece"、"aa" 和 "e" 。
// 查询 [0,2] 结果为 2（字符串 "aba" 和 "ece"）。
// 查询 [1,4] 结果为 3（字符串 "ece"、"aa"、"e"）。
// 查询 [1,1] 结果为 0 。
// 返回结果 [2,3,0] 。
//
// 示例 2：
//
// 输入：words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
// 输出：[3,2,1]
// 解释：每个字符串都满足这一条件，所以返回 [3,2,1] 。
//
// 提示：
//
// - 1 <= words.length <= 10^5
//
// - 1 <= words[i].length <= 40
//
// - words[i] 仅由小写英文字母组成
//
// - sum(words[i].length) <= 3 * 10^5
//
// - 1 <= queries.length <= 10^5
//
// - 0 <= queries[j][0] <= queries[j][1] < words.length
//
// 【算法思路】
// 多次查询闭区间 [l, r] 内首尾均为元音的字符串数量。
// 先遍历一遍 words，将所有满足首尾字符均为元音的下标按升序收集到数组 nums 中；
// 对每个查询 [l, r]，在有序数组 nums 中二分查找第一个 > r 的位置与第一个 >= l 的位置，
// 两者之差即为落在区间 [l, r] 内的合法下标个数。
//
// 【图示推演】
// 以 words = [「aba」, 「bcb」, 「ece」, 「aa」, 「e」], queries = [[0,2],[1,4],[1,1]] 为例：
//   满足首尾元音的下标列表 nums = [0, 2, 3, 4]
//   查询 [0, 2]：upper_bound(2)=2, lower_bound(0)=0 -> 2 - 0 = 2
//   查询 [1, 4]：upper_bound(4)=4, lower_bound(1)=1 -> 4 - 1 = 3
//   查询 [1, 1]：upper_bound(1)=1, lower_bound(1)=1 -> 1 - 1 = 0。
//
// 【复杂度分析】
// 时间复杂度：O(n + m log n)，其中 n 为 words 长度，m 为 queries 长度。
// 空间复杂度：O(n)，存储满足条件的下标数组 nums。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer> nums = new ArrayList<>();

    public int[] vowelStrings(String[] words, int[][] queries) {
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
        for (int i = 0; i < words.length; ++i) {
            char a = words[i].charAt(0), b = words[i].charAt(words[i].length() - 1);
            // 预处理所有首尾均为元音的字符串下标
            if (vowels.contains(a) && vowels.contains(b)) {
                nums.add(i);
            }
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int l = queries[i][0], r = queries[i][1];
            // 通过 search(r+1) - search(l) 计算区间 [l, r] 内合法个数
            ans[i] = search(r + 1) - search(l);
        }
        return ans;
    }

    private int search(int x) {
        int l = 0, r = nums.size();
        while (l < r) {
            int mid = (l + r) >> 1;
            // 二分查找第一个大于等于 x 的下标位置
            if (nums.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}