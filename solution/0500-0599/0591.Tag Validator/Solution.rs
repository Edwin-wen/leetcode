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
