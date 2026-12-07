// clang-format off
// ============================================================================
// 2468. 根据限制分割消息 - 方法一：枚举分段数量 + 模拟
// 【题目描述】
// 给你一个字符串 message 和一个正整数 limit 。
//
// 你需要根据 limit 将 message 分割 成一个或多个 部分 。每个部分的结尾都是 "<a/b>" ，其中 "b" 用分割出来的总数 替换， "a" 用当前部分所在的编号 替换 ，编号从 1 到 b 依次编号。除此以外，除了最后一部分长度 小于等于 limit 以外，其他每一部分（包括结尾部分）的长度都应该 等于 limit 。
//
// 你需要确保分割后的结果数组，删掉每部分的结尾并 按顺序 连起来后，能够得到 message 。同时，结果数组越短越好。
//
// 请你返回 message 分割后得到的结果数组。如果无法按要求分割 message ，返回一个空数组。
//
// 示例 1：
//
// 输入：message = "this is really a very awesome message", limit = 9
// 输出：["thi<1/14>","s i<2/14>","s r<3/14>","eal<4/14>","ly <5/14>","a v<6/14>","ery<7/14>"," aw<8/14>","eso<9/14>","me<10/14>"," m<11/14>","es<12/14>","sa<13/14>","ge<14/14>"]
// 解释：
// 前面 9 个部分分别从 message 中得到 3 个字符。
// 接下来的 5 个部分分别从 message 中得到 2 个字符。
// 这个例子中，包含最后一个部分在内，每个部分的长度都为 9 。
// 可以证明没有办法分割成少于 14 个部分。
//
// 示例 2：
//
// 输入：message = "short message", limit = 15
// 输出：["short mess<1/2>","age<2/2>"]
// 解释：
// 在给定限制下，字符串可以分成两个部分：
// - 第一个部分包含 10 个字符，长度为 15 。
// - 第二个部分包含 3 个字符，长度为 8 。
//
// 提示：
//
// - 1 <= message.length <= 10^4
//
// - message 只包含小写英文字母和 ' ' 。
//
// - 1 <= limit <= 10^4
//
// 【算法思路】
// 设消息长度为 n，分段数为 k。由于每段至少包含 1 个正文字符才可能成为最短合法分割，故只需从小到大枚举 k ∈ [1, n]。
// 对于分段数 k，所有后缀 <j/k> 的总长度由三部分组成：编号 j 的数字总长 sa（可 O(1) 累加）、总数 k 的数字总长 sb = len(str(k)) * k、符号 <>/ 总长 sc = 3 * k。
// 若总剩余容量 limit * k - (sa + sb + sc) >= n，则找到最小可行段数 k，按每段 limit - len(tail) 个字符切分正文并拼接后缀返回。
// 【图示推演】
// 后缀 <j/k> 长度拆解 (j = 1..k):
//   sa = len(1) + len(2) + ... + len(k)  (随 k 增量累加)
//   sb = k * len(str(k))                 (k 个分母的总长度)
//   sc = 3 * k                           (k 个「<」「/」「>」)
// 剩余可放正文总容量 = k * limit - (sa + sb + sc)
// 首次满足 容量 >= n 时，依次截取 message 片段 + 「<j/k>」即可。
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为 message 长度，枚举 k 耗时 O(n log n)，构造最终结果耗时 O(n)。
// 空间复杂度：O(1)（不计返回结果所占用的空间）。
// ============================================================================
// clang-format on

class Solution {
    public String[] splitMessage(String message, int limit) {
        int n = message.length();
        int sa = 0;
        String[] ans = new String[0];
        for (int k = 1; k <= n; ++k) {
            int lk = (k + "").length();
            // 累加分子编号 1..k 的总长度 sa
            sa += lk;
            int sb = lk * k;
            int sc = 3 * k;
            // 判断当前分段数 k 的正文总容量是否满足要求
            if (limit * k - (sa + sb + sc) >= n) {
                int i = 0;
                ans = new String[k];
                for (int j = 1; j <= k; ++j) {
                    String tail = String.format("<%d/%d>", j, k);
                    // 截取当前段对应正文并拼接 <j/k> 后缀
                    String t = message.substring(i, Math.min(n, i + limit - tail.length())) + tail;
                    ans[j - 1] = t;
                    i += limit - tail.length();
                }
                break;
            }
        }
        return ans;
    }
}