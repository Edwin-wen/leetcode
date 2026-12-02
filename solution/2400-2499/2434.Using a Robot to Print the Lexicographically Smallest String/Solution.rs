// ============================================================================
// 2434. 使用机器人打印字典序最小的字符串 - 方法一：贪心 + 栈
//
// 【算法思路】
// 机器人手中的字符串 t 相当于一个辅助栈：字符必须从 s 依次入栈，再从栈顶弹出写入纸上。
// 先统计 s 中每个小写字母的剩余频次 cnt，并用指针 mi 维护尚未遍历部分中字典序最小的字符。
// 遍历 s 的每个字符 c：先将其剩余频次减 1 并推进 mi，再将 c 入栈；只要栈非空且栈顶字符 <= mi，说明后续不会出现更小字符，贪心地立刻出栈写入答案。
//
// 【图示推演】
// 示例：s = 「bac」, 初始 cnt={a:1, b:1, c:1}, mi='a'
// 读 'b': cnt['b']=0, mi='a', stk=「b」, 栈顶 'b' > 'a' 不出栈
// 读 'a': cnt['a']=0 -> mi 推进为 'c', stk=「ba」
//         栈顶 'a' <= 'c' 出栈 -> ans=「a」
//         栈顶 'b' <= 'c' 出栈 -> ans=「ab」
// 读 'c': cnt['c']=0, stk=「c」, 栈顶 'c' <= 'c' 出栈 -> ans=「abc」
//
// 【复杂度分析】
// - 时间复杂度：O(n + |Σ|)，每个字符至多入栈出栈各一次，mi 最多移动 26 次，n 为 s 长度，|Σ|=26。
// - 空间复杂度：O(n + |Σ|)，辅助栈最多存储 n 个字符。
// ============================================================================

impl Solution {
    pub fn robot_with_string(s: String) -> String {
        let mut cnt = [0; 26];
        for &c in s.as_bytes() {
            cnt[(c - b'a') as usize] += 1;
        }

        let mut ans = Vec::with_capacity(s.len());
        let mut stk = Vec::new();
        let mut mi = 0;

        for &c in s.as_bytes() {
            cnt[(c - b'a') as usize] -= 1;
            // 推进最小字符索引 mi 指向剩余后缀的最小字母
            while mi < 26 && cnt[mi] == 0 {
                mi += 1;
            }
            // 当前字符入栈
            stk.push(c);
            while let Some(&top) = stk.last() {
                // 栈顶不大于后续最小字符时贪心出栈
                if (top - b'a') as usize <= mi {
                    ans.push(stk.pop().unwrap());
                } else {
                    break;
                }
            }
        }

        String::from_utf8(ans).unwrap()
    }
}
