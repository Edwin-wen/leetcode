// clang-format off
// ============================================================================
// 816. 模糊坐标 - 方法一：暴力模拟
// 【算法思路】
// 字符串 s 去掉首尾括号后，首先枚举逗号的分割位置 i，将其拆分为横坐标片段与纵坐标片段。
// 对任意一个数字片段，枚举可选小数点的插入位置 k，将其拆成整数部分 l 和小数部分 r（无小数点时 r 为空）。
// 合法数字需满足：整数部分要么为「0」，要么不以「0」开头；小数部分若非空则不能以「0」结尾。将左右合法候选两两拼接即可。
// 【图示推演】
// 以 s = 「(0123)」 为例，去括号后为 「0123」：
//   分割1: 「0」 和 「123」 -> 左: [0], 右: [123, 1.23, 12.3] -> 3 种组合
//   分割2: 「01」 和 「23」 -> 左: [0.1] (「01」不合法), 右: [23, 2.3] -> 2 种组合
//   分割3: 「012」 和 「3」 -> 左: [0.12], 右: [3] -> 1 种组合
//   共得到 6 个合法模糊坐标
// 【复杂度分析】
// 时间复杂度：O(n^3)，其中 n 为字符串 s 的长度，外层枚举逗号位置 O(n)，内层组合与子串生成共 O(n^2)。
// 空间复杂度：O(n^3)，用于存储所有生成的合法坐标字符串（不计返回值则为 O(n^2)）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> ambiguousCoordinates(String s) {
        int n = s.length();
        List<String> ans = new ArrayList<>();
        // 枚举逗号分割位置 i，将括号内数字分为左右两段
        for (int i = 2; i < n - 1; ++i) {
            for (String x : f(s, 1, i)) {
                for (String y : f(s, i, n - 1)) {
                    ans.add(String.format("(%s, %s)", x, y));
                }
            }
        }
        return ans;
    }

    // 枚举小数点切分长度 k，生成子串 s[i..j) 的全部合法数字形式
    private List<String> f(String s, int i, int j) {
        List<String> res = new ArrayList<>();
        for (int k = 1; k <= j - i; ++k) {
            String l = s.substring(i, i + k);
            String r = s.substring(i + k, j);
            // 判断整数部分无前导 0 且小数部分无尾随 0
            boolean ok = ("0".equals(l) || !l.startsWith("0")) && !r.endsWith("0");
            if (ok) {
                res.add(l + (k < j - i ? "." : "") + r);
            }
        }
        return res;
    }
}