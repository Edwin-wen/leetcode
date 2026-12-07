// clang-format off
// ============================================================================
// 955. 删列造序 II - 方法一：贪心
// 【题目描述】
// 给定由 n 个字符串组成的数组 strs，其中每个字符串长度相等。
//
// 选取一个删除索引序列，对于 strs 中的每个字符串，删除对应每个索引处的字符。
//
// 比如，有 strs = ["abcdef", "uvwxyz"]，删除索引序列 {0, 2, 3}，删除后 strs 为["bef", "vyz"]。
//
// 假设，我们选择了一组删除索引 answer，那么在执行删除操作之后，最终得到的数组的元素是按 字典序（strs[0] ）排列的，然后请你返回 answer.length 的最小可能值。
//
// 示例 1：
//
// 输入：strs = ["ca","bb","ac"]
// 输出：1
// 解释：
// 删除第一列后，strs = ["a", "b", "c"]。
// 现在 strs 中元素是按字典排列的 (即，strs[0] 示例 2：
//
// 输入：strs = ["xc","yb","za"]
// 输出：0
// 解释：
// strs 的列已经是按字典序排列了，所以我们不需要删除任何东西。
// 注意 strs 的行不需要按字典序排列。
// 也就是说，strs[0][0] 示例 3：
//
// 输入：strs = ["zyx","wvu","tsr"]
// 输出：3
// 解释：
// 我们必须删掉每一列。
//
// 提示：
//
// - n == strs.length
//
// - 1
//
// - 1
//
// - strs[i] 由小写英文字母组成
//
// 【算法思路】
// 字典序由从左到右第一个不同字符决定。维护布尔数组 st[i]，表示相邻字符串 strs[i] 与 strs[i+1] 是否已经通过前面的保留列确定了严格递增关系（strs[i] < strs[i+1]）。
// 从左到右扫描每一列 j：若存在某对尚未确定关系的相邻行（!st[i]）在当前列出现逆序（strs[i][j] > strs[i+1][j]），则该列必须删除（ans++）；否则保留该列，并将所有在本列严格递增且未确定的相邻对标记为 st[i] = true。
// 【图示推演】
// 例：strs = [「ca」, 「bb」, 「ac」]，初始 st = [false, false]
// 列 0：c > b 逆序且 !st[0] -> 必须删除列 0（ans = 1），st 不变
// 列 1：a < b 且 b < c，无逆序 -> 保留列 1，更新 st = [true, true]
// 遍历结束，返回 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(n * m)，n 为行数、m 为列数。空间复杂度：O(n)，存储状态数组 st。
// ============================================================================
// clang-format on

class Solution {
public:
    int minDeletionSize(vector<string>& strs) {
        int n = strs.size();
        int m = strs[0].size();
        // st[i] 表示 strs[i] 与 strs[i+1] 是否已确定严格小于关系
        vector<bool> st(n - 1, false);
        int ans = 0;
        for (int j = 0; j < m; ++j) {
            bool must_del = false;
            for (int i = 0; i < n - 1; ++i) {
                // 未确定关系的相邻行出现逆序，当前列必须删除
                if (!st[i] && strs[i][j] > strs[i + 1][j]) {
                    must_del = true;
                    break;
                }
            }
            if (must_del) {
                ++ans;
            } else {
                for (int i = 0; i < n - 1; ++i) {
                    // 保留当前列时，将本列严格升序的相邻行标记为已确定
                    if (!st[i] && strs[i][j] < strs[i + 1][j]) {
                        st[i] = true;
                    }
                }
            }
        }
        return ans;
    }
};
