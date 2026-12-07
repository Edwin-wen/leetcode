// clang-format off
// ============================================================================
// 522. 最长特殊序列 II - 方法一：枚举 + 双指针判断子序列
//
// 【题目描述】
// 给定字符串列表 strs ，返回其中 最长的特殊序列 的长度。如果最长特殊序列不存在，返回 -1 。
//
// 特殊序列 定义如下：该序列为某字符串 独有的子序列（即不能是其他字符串的子序列）。
//
// s 的 子序列可以通过删去字符串 s 中的某些字符实现。
//
// - 例如，"abc" 是 "aebdc" 的子序列，因为您可以删除"aebdc"中的下划线字符来得到 "abc" 。"aebdc"的子序列还包括"aebdc"、 "aeb" 和 "" (空字符串)。
//
// 示例 1：
//
// 输入: strs = ["aba","cdc","eae"]
// 输出: 3
//
// 示例 2:
//
// 输入: strs = ["aaa","aaa","aa"]
// 输出: -1
//
// 提示:
//
// - 2 <= strs.length <= 50
//
// - 1 <= strs[i].length <= 10
//
// - strs[i] 只包含小写英文字母
//
// 【算法思路】
// 若某个字符串 s 的一个子序列是「独有」的，那么 s 本身也必然是独有的（因为若 s 是另一串 t 的子序列，则 s 的所有子序列也都是 t 的子序列）。
// 因此最长特殊序列的候选只可能是 strs 中的某个完整字符串；枚举每个串 strs[i]，用双指针检验它是否为任意其他串 strs[j] (j != i) 的子序列。
// 若 strs[i] 不是任何其他串的子序列，则其长度为合法特殊序列长度，取最大值；若全部串都不是独有的，返回 -1。
//
// 【图示推演】
// 示例：strs = [「aba」, 「cdc」, 「eae」]
// i=0 (「aba」): check(「aba」,「cdc」)=false, check(「aba」,「eae」)=false -> 独有，ans = max(-1, 3) = 3
// i=1 (「cdc」): check(「cdc」,「aba」)=false, check(「cdc」,「eae」)=false -> 独有，ans = max(3, 3) = 3
// i=2 (「eae」): check(「eae」,「aba」)=false, check(「eae」,「cdc」)=false -> 独有，ans = 3，最终返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * m)，其中 n 为字符串数组长度，m 为字符串平均长度，两重循环枚举串对并双指针线性判定。
// - 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int findLUSlength(vector<string>& strs) {
        // ans 记录最长独有序列长度，无解时保持 -1
        int ans = -1;
        int n = strs.size();
        // 双指针判定 s 是否为 t 的子序列
        auto check = [&](const string& s, const string& t) {
            int m = s.size(), n = t.size();
            int i = 0;
            for (int j = 0; i < m && j < n; ++j) {
                if (s[i] == t[j]) {
                    ++i;
                }
            }
            return i == m;
        };
        // 枚举每个候选串 strs[i]，假定其长度 x 为独有长度
        for (int i = 0, j; i < n; ++i) {
            int x = strs[i].size();
            for (j = 0; j < n; ++j) {
                // 若 strs[i] 是其他串的子序列，则该串整体不独有，置 -1 并剪枝退出
                if (i != j && check(strs[i], strs[j])) {
                    x = -1;
                    break;
                }
            }
            // 用合法候选串的长度更新全局最大值
            ans = max(ans, x);
        }
        return ans;
    }
};