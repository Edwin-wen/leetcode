// clang-format off
// ============================================================================
// 248. 中心对称数 III - 方法一：按长度递归构造并过滤区间
//
// 【题目描述】
// 给定两个字符串 low 和 high 表示两个整数 low 和 high ，其中 low <= high ，返回 范围 [low, high] 内的 「中心对称数」总数 。
//
// 中心对称数 是一个数字在旋转了 180 度之后看起来依旧相同的数字（或者上下颠倒地看）。
//
// 示例 1:
//
// 输入: low = "50", high = "100"
// 输出: 3
//
// 示例 2:
//
// 输入: low = "0", high = "0"
// 输出: 1
//
// 提示:
//
// - 1 <= low.length, high.length <= 15
//
// - low 和 high 只包含数字
//
// - low <= high
//
// - low and high 不包含任何前导零，除了零本身。
//
// 【算法思路】
// 直接遍历 [low, high] 逐一校验中心对称性会超时。利用 247 题的构造方法，枚举目标长度 n ∈ [len(low), len(high)]，递归生成所有长度为 n 的合法中心对称数。
// 对于每个生成的中心对称数字符串 s（不含前导零，除非本身为 「0」），将其转为长整数并与 [low, high] 比较，统计落入闭区间内的个数。
//
// 【图示推演】
// 以 low = 「50」, high = 「100」 为例，长度范围为 a=2 到 b=3：
//   n=2: dfs(2) 生成 [「11」, 「69」, 「88」, 「96」]
//        其中满足 50 <= v <= 100 的有 69, 88, 96（计 3 个）
//   n=3: dfs(3) 生成 「101」, 「808」, 「609」 ... 最小为 101 > 100（计 0 个）
//   累计总数：3
//
// 【复杂度分析】
// 时间复杂度：O(b * 5^(b/2)) 级别，其中 b 为 high 的长度，共生成并解析该数量级的候选串。
// 空间复杂度：O(b * 5^(b/2)) 级别，用于递归栈及存储各长度的中心对称数列表。
// ============================================================================
// clang-format on

class Solution {
    private static final int[][] PAIRS = {{1, 1}, {8, 8}, {6, 9}, {9, 6}};
    private int n;

    public int strobogrammaticInRange(String low, String high) {
        int a = low.length(), b = high.length();
        long l = Long.parseLong(low), r = Long.parseLong(high);
        int ans = 0;
        // 枚举长度 a 到 b，分别生成对应长度的全部中心对称数
        for (n = a; n <= b; ++n) {
            for (String s : dfs(n)) {
                // 解析为 long 整数并判断其是否位于 [l, r] 范围内
                long v = Long.parseLong(s);
                if (l <= v && v <= r) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private List<String> dfs(int u) {
        if (u == 0) {
            return Collections.singletonList("");
        }
        if (u == 1) {
            return Arrays.asList("0", "1", "8");
        }
        List<String> ans = new ArrayList<>();
        // 从长度为 u-2 的结果向两侧对称拼接合法数字对
        for (String v : dfs(u - 2)) {
            for (var p : PAIRS) {
                ans.add(p[0] + v + p[1]);
            }
            // 内层递归可补前导与尾随 0，最外层 u==n 禁止补 0
            if (u != n) {
                ans.add(0 + v + 0);
            }
        }
        return ans;
    }
}