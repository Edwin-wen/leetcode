// clang-format off
// ============================================================================
// 555. 分割连接字符串 - 方法一：贪心反转 + 枚举切分串与切点
//
// 【题目描述】
// 给定一个字符串列表 strs，你可以将这些字符串连接成一个循环字符串，对于每个字符串，你可以选择是否翻转它。在所有可能的循环字符串中，你需要分割循环字符串（这将使循环字符串变成一个常规的字符串），然后找到字典序最大的字符串。
//
// 具体来说，要找到字典序最大的字符串，你需要经历两个阶段：
//
// - 将所有字符串连接成一个循环字符串，你可以选择是否翻转某些字符串，并按照给定的顺序连接它们。
//
// - 在循环字符串的某个位置分割它，这将使循环字符串从分割点变成一个常规的字符串。
//
// 你的工作是在所有可能的常规字符串中找到字典序最大的一个。
//
// 示例 1:
//
// 输入: strs = ["abc","xyz"]
// 输出: "zyxcba"
// 解释: 你可以得到循环字符串 "-abcxyz-", "-abczyx-", "-cbaxyz-", "-cbazyx-"，其中 '-' 代表循环状态。
// 答案字符串来自第四个循环字符串， 你可以从中间字符 'a' 分割开然后得到 "zyxcba"。
//
// 示例 2:
//
// 输入: strs = ["abc"]
// 输出: "cba"
//
// 提示:
//
// - 1 <= strs.length <= 1000
//
// - 1 <= strs[i].length <= 1000
//
// - 1 <= sum(strs[i].length) <= 1000
//
// - strs[i] 只包含小写英文字母
//
// 【算法思路】
// 所有字符串依次首尾相接成环，再从某处切开拉直。对于最终没有被切刀划开的其余所有完整字符串，为了使整个结果字符串字典序最大，每个字符串都应该事先取「原串与反转串中字典序更大的那一个」。
// 而切点恰好落在其中的那个字符串 strs[i] 则无法直接贪心决定方向（因为它的后半段在最前面、前半段在最末尾），因此需同时考虑 strs[i] 保持当前方向与再次反转两种情况。
// 先将每个 strs[i] 贪心更新为 max(s, reverse(s))；再枚举被切开的串 i（其余串按环状拼接为 t = strs[i+1:] + strs[:i]），以及串内的每个切分下标 j，取 a + t + b 与 reverse(b) + t + reverse(a) 的最大值。
//
// 【图示推演】
// 示例：strs = [「abc」, 「xyz」]
// 第 1 步各自取最大字典序方向：strs 变为 [「cba」, 「zyx」]
// 第 2 步枚举切点：
//   切在 i=1 「zyx」、j=0 (a=「zyx」, b=「」), t=「cba」 -> 「zyxcba」
//   其余切法如 「xyzcba」 等字典序均更小 -> 最终返回 「zyxcba」
//
// 【复杂度分析】
// - 时间复杂度：O(L^2)，其中 L 为所有字符串的总长度，枚举总计 L 个切分位置，每次拼接与比较耗时 O(L)。
// - 空间复杂度：O(L)，用于存储拼接后的中间字符串 t 和候选结果串。
// ============================================================================
// clang-format on

class Solution {
    public String splitLoopedString(String[] strs) {
        int n = strs.length;
        for (int i = 0; i < n; ++i) {
            String s = strs[i];
            // 每个完整字符串均先贪心取本身与反转后的较大者
            String t = new StringBuilder(s).reverse().toString();
            if (s.compareTo(t) < 0) {
                strs[i] = t;
            }
        }
        String ans = "";
        for (int i = 0; i < n; ++i) {
            String s = strs[i];
            StringBuilder sb = new StringBuilder();
            // 按环形顺序将 i 之后与 i 之前的其余串拼接成中间段 t
            for (int j = i + 1; j < n; ++j) {
                sb.append(strs[j]);
            }
            for (int j = 0; j < i; ++j) {
                sb.append(strs[j]);
            }
            String t = sb.toString();
            for (int j = 0; j < s.length(); ++j) {
                String a = s.substring(j);
                String b = s.substring(0, j);
                // 在串内切点 j 比较不反转拼接 a+t+b 与反转后拼接 rev(b)+t+rev(a)
                String cur = a + t + b;
                if (ans.compareTo(cur) < 0) {
                    ans = cur;
                }
                cur = new StringBuilder(b)
                          .reverse()
                          .append(t)
                          .append(new StringBuilder(a).reverse().toString())
                          .toString();
                if (ans.compareTo(cur) < 0) {
                    ans = cur;
                }
            }
        }
        return ans;
    }
}