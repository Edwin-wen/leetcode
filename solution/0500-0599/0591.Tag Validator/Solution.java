// clang-format off
// ============================================================================
// 591. 标签验证器 - 方法一：栈模拟
//
// 【算法思路】
// 用栈维护当前尚未闭合的起始标签名，并从左到右扫描字符串 code：
// 1. 若 i > 0 且栈已空，说明存在顶层闭合标签之外的多余内容，直接返回 false；
// 2. 若遇到 <![CDATA[ 则直接跳到首个配对的 ]]> 之后；若遇到 </TAG> 则校验标签名合法（1~9 个大写字母）且与栈顶一致后弹栈；若遇到 <TAG> 则校验合法后入栈。
// 扫描结束时当且仅当栈为空才返回 true。
//
// 【图示推演】
//   code = 「<DIV>This is <![CDATA[<div>]]></DIV>」
//   <DIV> -> 合法, stk=[「DIV」];  普通文本跳过
//   <![CDATA[...]]> -> 查找 ]]> 并整体跳过内部 <div>
//   </DIV> -> 与栈顶「DIV」匹配弹栈 -> 结束时 stk=[] 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为代码片段字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean isValid(String code) {
        Deque<String> stk = new ArrayDeque<>();
        for (int i = 0; i < code.length(); ++i) {
            // 保证整段代码处于最外层标签内部，栈空后不能再出现字符
            if (i > 0 && stk.isEmpty()) {
                return false;
            }
            // 处理 CDATA 区块，查找配对的 ]]> 并直接跳过内部任意字符
            if (code.startsWith("<![CDATA[", i)) {
                i = code.indexOf("]]>", i + 9);
                if (i < 0) {
                    return false;
                }
                i += 2;
            // 处理闭合标签 </TAG>，校验格式并弹出栈顶对应起始标签
            } else if (code.startsWith("</", i)) {
                int j = i + 2;
                i = code.indexOf(">", j);
                if (i < 0) {
                    return false;
                }
                String t = code.substring(j, i);
                if (!check(t) || stk.isEmpty() || !stk.pop().equals(t)) {
                    return false;
                }
            } else if (code.startsWith("<", i)) {
                int j = i + 1;
                i = code.indexOf(">", j);
                if (i < 0) {
                    return false;
                }
                String t = code.substring(j, i);
                if (!check(t)) {
                    return false;
                }
                stk.push(t);
            }
        }
        return stk.isEmpty();
    }

    private boolean check(String tag) {
        int n = tag.length();
        if (n < 1 || n > 9) {
            return false;
        }
        for (char c : tag.toCharArray()) {
            if (!Character.isUpperCase(c)) {
                return false;
            }
        }
        return true;
    }
}