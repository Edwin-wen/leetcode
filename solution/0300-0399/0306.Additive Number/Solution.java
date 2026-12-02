// clang-format off
// ============================================================================
// 306. 累加数 - 方法一：枚举前两个加数 + DFS 验证后续串
//
// 【算法思路】
// 累加序列从第 3 项起每一项都等于前两项之和，因此只要确定了前两个数 a 和 b 的切分位置，整条序列的后续拆分方式就完全确定了。
// 用两重循环枚举第一个数的结束下标 i 与第二个数的结束下标 j：若某段长度大于 1 且以 '0' 开头，则因禁止前导零而跳过或提前终止（C++╱Go╱Java 同时限制每段不超过 18 位以防 64 位整数溢出）。
// 随后调用 dfs(a, b, rest) 递归检验剩余字符串 rest：若 rest 为空说明全部匹配成功；否则若 a + b > 0 且 rest 首字符为 '0' 则失败；枚举前缀长度检查是否等于 a + b，匹配则滚动递归 dfs(b, a + b, rest[i:])。
//
// 【图示推演】
// 示例：num = 「199100199」
// 枚举 i=1 (a=1), j=3 (b=99), rest=「100199」
//   dfs(1, 99, 「100199」): a+b=100 匹配前缀「100」
//     dfs(99, 100, 「199」): a+b=199 匹配前缀「199」
//       dfs(100, 199, 「」): 空串 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，枚举前两个数有 O(n^2) 种划分，每种划分的后续验证链长总计为 O(n)。
// - 空间复杂度：O(n)，递归栈深度与子串切片占用线性空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i < Math.min(n - 1, 19); ++i) {
            for (int j = i + 1; j < Math.min(n, i + 19); ++j) {
                // 禁止前两个操作数出现多位数前导零
                if (i > 1 && num.charAt(0) == '0') {
                    break;
                }
                if (j - i > 1 && num.charAt(i) == '0') {
                    continue;
                }
                long a = Long.parseLong(num.substring(0, i));
                long b = Long.parseLong(num.substring(i, j));
                // 解析前两个数 a 和 b，进入 DFS 验证剩余部分
                if (dfs(a, b, num.substring(j))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(long a, long b, String num) {
        if ("".equals(num)) {
            return true;
        }
        // 非零和不能匹配以 '0' 开头的前缀
        if (a + b > 0 && num.charAt(0) == '0') {
            return false;
        }
        for (int i = 1; i < Math.min(num.length() + 1, 19); ++i) {
            // 枚举长度不超过 18 位的子串检查是否等于 a + b
            if (a + b == Long.parseLong(num.substring(0, i))) {
                if (dfs(b, a + b, num.substring(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}