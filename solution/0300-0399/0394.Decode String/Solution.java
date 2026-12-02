// clang-format off
// ============================================================================
// 394. 字符串解码 - 方法一：辅助栈（保存外层前缀与重复倍数）
//
// 【算法思路】
// 形如 k[encoded_string] 的编码可能多层嵌套，需要由内向外依次展开。
// 使用栈记录进入每一层 '[' 之前的外层状态（重复次数 num 与外层已解码前缀 res）：
// 从左到右扫描字符 c：
//   - 数字：按十进制累加到倍数 num = num * 10 + digit（处理多位数倍数如 100[a]）；
//   - 字母：直接追加到当前层正在构建的字符串 res 末尾；
//   - '[' ：把当前外层的 num 与 res 分别压栈保存，随后将 num = 0、res = 「」 清空以进入新的一层；
//   - ']' ：当前层内部字符串 res 已构造完毕，从栈中弹出对应的外层倍数 k 和外层前缀 pre，
//           将 res 重复 k 次并拼接到 pre 后面，作为新的 res 返回外层继续拼接。
//
// 【图示推演】
// 示例 s = 「3[a2[c]]」：
//   '3' -> num=3
//   '[' -> 压栈 (3, 「」), num=0, res=「」
//   'a' -> res=「a」
//   '2' -> num=2
//   '[' -> 压栈 (2, 「a」), num=0, res=「」
//   'c' -> res=「c」
//   ']' -> 弹出 (2, 「a」) -> res = 「a」 + 「c」*2 = 「acc」
//   ']' -> 弹出 (3, 「」) -> res = 「」 + 「acc」*3 = 「accaccacc」。
//
// 【复杂度分析】
// 时间复杂度：O(L + n)，其中 n 为输入长度，L 为解码后输出总长度；空间复杂度：O(L + D)，D 为括号最大嵌套深度。
// ============================================================================
// clang-format on

class Solution {
    public String decodeString(String s) {
        Deque<Integer> s1 = new ArrayDeque<>();
        Deque<String> s2 = new ArrayDeque<>();
        int num = 0;
        String res = "";
        for (char c : s.toCharArray()) {
            if ('0' <= c && c <= '9') {
                // 多位数倍数的十进制累加解析
                num = num * 10 + c - '0';
            } else if (c == '[') {
                // 遇 '[' 将当前层的倍数和已拼接前缀入栈保存，并重置以处理内层
                s1.push(num);
                s2.push(res);
                num = 0;
                res = "";
            } else if (c == ']') {
                // 遇 ']' 弹出外层倍数和前缀，将当前内层串重复拼接回外层
                StringBuilder t = new StringBuilder();
                for (int i = 0, n = s1.pop(); i < n; ++i) {
                    t.append(res);
                }
                res = s2.pop() + t.toString();
            } else {
                res += String.valueOf(c);
            }
        }
        return res;
    }
}