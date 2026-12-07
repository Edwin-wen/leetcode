// clang-format off
// ============================================================================
// 1528. 重新排列字符串 - 方法一：模拟
// 【题目描述】
// 给你一个字符串 s 和一个 长度相同 的整数数组 indices 。
//
// 请你重新排列字符串 s ，其中第 i 个字符需要移动到 indices[i] 指示的位置。
//
// 返回重新排列后的字符串。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：s = "codeleet", indices = [4,5,6,7,0,2,1,3]
// 输出："leetcode"
// 解释：如图所示，"codeleet" 重新排列后变为 "leetcode" 。
//
// 示例 2：
//
// 输入：s = "abc", indices = [0,1,2]
// 输出："abc"
// 解释：重新排列后，每个字符都还留在原来的位置上。
//
// 提示：
//
// - s.length == indices.length == n
//
// - 1 <= n <= 100
//
// - s 仅包含小写英文字母
//
// - 0 <= indices[i] < n
//
// - indices 的所有的值都是 唯一 的
//
// 【算法思路】
// 创建一个与 s 等长的字符数组 ans。
// 遍历下标 i，将字符 s[i] 直接写入目标位置 ans[indices[i]]，最后拼接成字符串返回。
// 【图示推演】
// 以 s = 「codeleet」, indices = [4,5,6,7,0,2,1,3] 为例：
//   i=0..3: 'c'->4, 'o'->5, 'd'->6, 'e'->7
//   i=4..7: 'l'->0, 'e'->2, 'e'->1, 't'->3
//   拼接 ans 得 「leetcode」。
// 【复杂度分析】
// 时间复杂度：O(n)，n 为字符串长度，遍历一次即可。
// 空间复杂度：O(n)，用于存储重排后的字符数组。
// ============================================================================
// clang-format on

class Solution {
    public String restoreString(String s, int[] indices) {
        int n = s.length();
        // 预分配等长字符数组存储重排结果
        char[] ans = new char[n];
        for (int i = 0; i < n; ++i) {
            // 将第 i 个字符放到目标下标 indices[i]
            ans[indices[i]] = s.charAt(i);
        }
        return new String(ans);
    }
}
