// clang-format off
// ============================================================================
// 722. 删除注释 - 方法一：状态机模拟
//
// 【题目描述】
// 给一个 C++ 程序，删除程序中的注释。这个程序source是一个数组，其中source[i]表示第 i 行源码。 这表示每行源码由 '\n' 分隔。
//
// 在 C++ 中有两种注释风格，行内注释和块注释。
//
// - 字符串// 表示行注释，表示//和其右侧的其余字符应该被忽略。
//
// - 字符串/* 表示一个块注释，它表示直到下一个（非重叠）出现的*/之间的所有字符都应该被忽略。（阅读顺序为从左到右）非重叠是指，字符串/*/并没有结束块注释，因为注释的结尾与开头相重叠。
//
// 第一个有效注释优先于其他注释。
//
// - 如果字符串//出现在块注释中会被忽略。
//
// - 同样，如果字符串/*出现在行或块注释中也会被忽略。
//
// 如果一行在删除注释之后变为空字符串，那么不要输出该行。即，答案列表中的每个字符串都是非空的。
//
// 样例中没有控制字符，单引号或双引号字符。
//
// - 比如，source = "string s = "/* Not a comment. */";" 不会出现在测试样例里。
//
// 此外，没有其他内容（如定义或宏）会干扰注释。
//
// 我们保证每一个块注释最终都会被闭合， 所以在行或块注释之外的/*总是开始新的注释。
//
// 最后，隐式换行符可以通过块注释删除。 有关详细信息，请参阅下面的示例。
//
// 从源代码中删除注释后，需要以相同的格式返回源代码。
//
// 示例 1:
//
// 输入: source = ["/*Test program */", "int main()", "{ ", " // variable declaration ", "int a, b, c;", "/* This is a test", " multiline ", " comment for ", " testing */", "a = b + c;", "}"]
// 输出: ["int main()","{ "," ","int a, b, c;","a = b + c;","}"]
// 解释: 示例代码可以编排成这样:
//  /*Test program */
// int main()
// {
//  // variable declaration
// int a, b, c;
//  /* This is a test
// multiline
// comment for
// testing */
// a = b + c;
// }
// 第 1 行和第 6-9 行的字符串 /* 表示块注释。第 4 行的字符串 // 表示行注释。
// 编排后:
// int main()
// {
//
// int a, b, c;
// a = b + c;
// }
//
// 示例 2:
//
// 输入: source = ["a/*comment", "line", "more_comment*/b"]
// 输出: ["ab"]
// 解释: 原始的 source 字符串是 "a/*comment\nline\nmore_comment*/b", 其中我们用粗体显示了换行符。删除注释后，隐含的换行符被删除，留下字符串 "ab" 用换行符分隔成数组时就是 ["ab"].
//
// 提示:
//
// - 1 <= source.length <= 100
//
// - 0 <= source[i].length <= 80
//
// - source[i] 由可打印的 ASCII 字符组成。
//
// - 每个块注释都会被闭合。
//
// - 给定的源码中不会有单引号、双引号或其他控制字符。
//
// 【算法思路】
// 源码中存在单行注释「//」与可跨行的块注释「/* ... */」，并且块注释可以跨多行删除中间的隐式换行符（使块注释前后的同一有效代码拼接到同一行）。
// 维护两个跨行状态：布尔变量 blockComment 表示当前是否正处于块注释内部（初始 false），以及字符缓冲区 t 保存当前尚未输出的有效代码片段。
// 逐行、逐字符扫描每行源码 s：
// 1) 若处于块注释中（blockComment == true）：只寻找连续两字符「*/」，找到则关闭 blockComment 并额外跳过第二个字符（指针多进 1 位），否则忽略当前字符；
// 2) 若不在块注释中：遇到「/*」则开启 blockComment 并跳过两字符；遇到「//」则本行剩余字符全被忽略直接 break；否则将普通字符 s[i] 追加到 t。
// 每行扫描结束后，只有当「不在块注释内（!blockComment）」且「缓冲区 t 非空」时，才把 t 写入答案并清空 t（仍在块注释内时保留 t，从而自然实现跨行块注释删去换行后的代码拼接）。
//
// 【图示推演】
// 示例：source = [「a/*comment」, 「line*/b」]
// 第 1 行「a/*comment」：
//   'a' -> t=「a」; '/*' -> blockComment=true 跳过; 「comment」全部忽略
//   行末 blockComment==true -> 不输出，保留 t=「a」
// 第 2 行「line*/b」：
//   「line」忽略; '*/' -> blockComment=false 跳过; 'b' -> t=「ab」
//   行末 !blockComment 且 t 非空 -> 输出「ab」，清空 t -> 返回 [「ab」]
//
// 【复杂度分析】
// - 时间复杂度：O(L)，其中 L 为 source 中所有字符串的总字符数，每个字符至多被扫描一次。
// - 空间复杂度：O(L)，有效字符缓冲与结果列表最多占用 O(L) 空间。
// ============================================================================
// clang-format on

class Solution {
    public List<String> removeComments(String[] source) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean blockComment = false;
        for (String s : source) {
            int m = s.length();
            for (int i = 0; i < m; ++i) {
                if (blockComment) {
                    // 块注释内查找结束标记 */，跳过 '/' 避免重叠误判 /*/
                    if (i + 1 < m && s.charAt(i) == '*' && s.charAt(i + 1) == '/') {
                        blockComment = false;
                        ++i;
                    }
                } else {
                    // 检测到 /* 开启块注释状态并跳过 '*'
                    if (i + 1 < m && s.charAt(i) == '/' && s.charAt(i + 1) == '*') {
                        blockComment = true;
                        ++i;
                    // 检测到 // 终止当前行后续扫描
                    } else if (i + 1 < m && s.charAt(i) == '/' && s.charAt(i + 1) == '/') {
                        break;
                    } else {
                        sb.append(s.charAt(i));
                    }
                }
            }
            // 仅当处于块注释外且缓冲非空时才生成有效输出行
            if (!blockComment && sb.length() > 0) {
                ans.add(sb.toString());
                sb.setLength(0);
            }
        }
        return ans;
    }
}