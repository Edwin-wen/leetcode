// clang-format off
// ============================================================================
// 2468. 根据限制分割消息 - 方法一：枚举分段数量 + 模拟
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