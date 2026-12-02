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
public:
    bool isValid(string code) {
        stack<string> stk;
        for (int i = 0; i < code.size(); ++i) {
            // 根标签已闭合后若还有后续字符，说明整段未被单一合法标签包裹
            if (i && stk.empty()) return false;
            // 遇到 CDATA 块时查找最近的结束标记 ]]> 并整体跳过
            if (code.substr(i, 9) == "<![CDATA[") {
                i = code.find("]]>", i + 9);
                if (i < 0) return false;
                i += 2;
            // 遇到结束标签，校验标签名并检查是否与栈顶起始标签配对
            } else if (code.substr(i, 2) == "</") {
                int j = i + 2;
                i = code.find('>', j);
                if (i < 0) return false;
                string t = code.substr(j, i - j);
                if (!check(t) || stk.empty() || stk.top() != t) return false;
                stk.pop();
            } else if (code.substr(i, 1) == "<") {
                int j = i + 1;
                i = code.find('>', j);
                if (i < 0) return false;
                string t = code.substr(j, i - j);
                if (!check(t)) return false;
                stk.push(t);
            }
        }
        return stk.empty();
    }

    bool check(string tag) {
        int n = tag.size();
        if (n < 1 || n > 9) return false;
        for (char& c : tag)
            if (!isupper(c))
                return false;
        return true;
    }
};