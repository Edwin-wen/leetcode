// clang-format off
// ============================================================================
// 784. 字母大小写全排列 - 方法二：二进制枚举
//
// 【算法思路】
// 先统计字符串 s 中英文字母的总数 n，则所有大小写组合共有 2^n 种，恰好可以用整数 i ∈ [0, 2^n - 1] 的第 0 到第 n - 1 个二进制位一一对应。
// 遍历每一个整数掩码 i，再按顺序扫描 s 的每个字符：遇到数字直接原样保留，遇到第 j 个字母时查看 (i >> j) & 1，为 1 则取小写、为 0 则取大写，同时将字母下标 j 加 1。
// 每个掩码 i 构造出一个完整字符串并添加到结果集中。
//
// 【图示推演】
// 示例：s = 「a1b2」，字母有 'a', 'b' 共 n = 2 个，枚举 i = 0..3
// i=0 (00_2): j=0取大写'A', j=1取大写'B' -> 「A1B2」
// i=1 (01_2): j=0取小写'a', j=1取大写'B' -> 「a1B2」
// i=2 (10_2): j=0取大写'A', j=1取小写'b' -> 「A1b2」
// i=3 (11_2): j=0取小写'a', j=1取小写'b' -> 「a1b2」
//
// 【复杂度分析】
// - 时间复杂度：O(m * 2^n)，其中 m 为字符串 s 长度，n 为字母个数（n <= m）。
// - 空间复杂度：O(m)，用于构造单次结果字符串的临时缓冲区（不计返回值）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> letterCasePermutation(String s) {
        int n = 0;
        // 统计字母总数 n，以确定枚举掩码的比特位数
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) >= 'A') {
                ++n;
            }
        }
        List<String> ans = new ArrayList<>();
        // 外层枚举 2^n 个比特掩码，内层按字符顺序构造目标字符串
        for (int i = 0; i < 1 << n; ++i) {
            int j = 0;
            StringBuilder t = new StringBuilder();
            for (int k = 0; k < s.length(); ++k) {
                char x = s.charAt(k);
                if (x >= 'A') {
                    // 读取掩码第 j 位，1 对应小写、0 对应大写
                    x = ((i >> j) & 1) == 1 ? Character.toLowerCase(x) : Character.toUpperCase(x);
                    ++j;
                }
                t.append(x);
            }
            ans.add(t.toString());
        }
        return ans;
    }
}