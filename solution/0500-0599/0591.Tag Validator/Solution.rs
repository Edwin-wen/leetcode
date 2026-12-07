// ============================================================================
// 591. 标签验证器 - 方法一：栈模拟
//
// 【题目描述】
// 给定一个表示代码片段的字符串，你需要实现一个验证器来解析这段代码，并返回它是否合法。合法的代码片段需要遵守以下的所有规则：
//
// - 代码必须被合法的闭合标签包围。否则，代码是无效的。
//
// - 闭合标签（不一定合法）要严格符合格式：<TAG_NAME>TAG_CONTENT</TAG_NAME>。其中，<TAG_NAME>是起始标签，</TAG_NAME>是结束标签。起始和结束标签中的 TAG_NAME 应当相同。当且仅当 TAG_NAME 和 TAG_CONTENT 都是合法的，闭合标签才是合法的。
//
// - 合法的 TAG_NAME 仅含有大写字母，长度在范围 [1,9] 之间。否则，该 TAG_NAME 是不合法的。
//
// - 合法的 TAG_CONTENT 可以包含其他合法的闭合标签，cdata （请参考规则7）和任意字符（注意参考规则1）除了不匹配的<、不匹配的起始和结束标签、不匹配的或带有不合法 TAG_NAME 的闭合标签。否则，TAG_CONTENT 是不合法的。
//
// - 一个起始标签，如果没有具有相同 TAG_NAME 的结束标签与之匹配，是不合法的。反之亦然。不过，你也需要考虑标签嵌套的问题。
//
// - 一个<，如果你找不到一个后续的>与之匹配，是不合法的。并且当你找到一个<或</时，所有直到下一个>的前的字符，都应当被解析为 TAG_NAME（不一定合法）。
//
// - cdata 有如下格式：<![CDATA[CDATA_CONTENT]]>。CDATA_CONTENT 的范围被定义成 <![CDATA[ 和后续的第一个 ]]>之间的字符。
//
// - CDATA_CONTENT 可以包含任意字符。cdata 的功能是阻止验证器解析CDATA_CONTENT，所以即使其中有一些字符可以被解析为标签（无论合法还是不合法），也应该将它们视为常规字符。
//
// 示例 1：
//
// 输入：code = "<DIV>This is the first line <![CDATA[<div>]]></DIV>"
// 输出：true
// 解释：
// 代码被闭合的标签包围：<DIV> 和 </DIV>。
// TAG_NAME 是合法的，TAG_CONTENT 只包含一些字母和 cdata。
// 尽管 CDATA_CONTENT 有一个非法 TAG_NAME 的未匹配开始标签，它可以被认为是普通文本，不被解析为一个标签。
// 所以 TAG_CONTENT 是合法的，并且代码是合法的。因此返回 true。
//
// 示例 2：
//
// 输入：code = "<DIV>>> ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>"
// 输出：true
// 解释：
// 我们首先将代码分割为：start_tag|tag_content|end_tag。
// start_tag -> "<DIV>"
// end_tag -> "</DIV>"
// tag_content 也可以被分割为：text1|cdata|text2。
// text1 -> ">> ![cdata[]] "
// cdata -> "<![CDATA[<div>]>]]>"，其中 CDATA_CONTENT 是 "<div>]>"
// text2 -> "]]>>]"
// start_tag 不是 "<DIV>>>" 的原因是规则 6。
// cdata 不是 "<![CDATA[<div>]>]]>]]>" 的原因是规则 7。
//
// 示例 3：
//
// 输入：code = "<A> <B> </A> </B>"
// 输出：false
// 解释：不平衡。如果 "<A>" 是闭合的，那么 "<B>" 一定没有匹配，反之亦然。
//
// 提示：
//
// - 1 <= code.length <= 500
//
// - code 只包含英文字母，数字，'<'，'>'，'/'，'!'，'['，']'，'.' 和 ' '。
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

impl Solution {
    pub fn is_valid(code: String) -> bool {
        fn check(tag: &str) -> bool {
            let n = tag.len();
            n >= 1 && n <= 9 && tag.as_bytes().iter().all(|b| b.is_ascii_uppercase())
        }

        let mut stk = Vec::new();
        let mut i = 0;
        while i < code.len() {
            // 根标签已经关闭后若仍有剩余字符则非法
            if i > 0 && stk.is_empty() {
                return false;
            }
            // 检测到 CDATA 片段，定位后续首个 ]]> 并跳过整个区块
            if code[i..].starts_with("<![CDATA[") {
                match code[i + 9..].find("]]>") {
                    Some(n) => {
                        i += n + 11;
                    }
                    None => {
                        return false;
                    }
                };
            // 解析结束标签，校验长度和大写字母规则并与栈顶弹栈比对
            } else if code[i..].starts_with("</") {
                let j = i + 2;
                match code[j..].find('>') {
                    Some(n) => {
                        let t = &code[j..j + n];
                        if !check(t) || stk.is_empty() || stk.pop().unwrap() != t {
                            return false;
                        }
                        i += n + 2;
                    }
                    None => {
                        return false;
                    }
                };
            } else if code[i..].starts_with("<") {
                let j = i + 1;
                match code[j..].find('>') {
                    Some(n) => {
                        let t = &code[j..j + n];
                        if !check(t) {
                            return false;
                        }
                        stk.push(t);
                    }
                    None => {
                        return false;
                    }
                };
            }
            i += 1;
        }
        stk.is_empty()
    }
}
