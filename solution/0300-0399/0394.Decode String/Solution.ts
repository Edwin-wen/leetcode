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
//
// 【语言实现说明】
// TS 版本使用单一栈存储二元组 [ans, count]，并利用 String.prototype.repeat 完成重复拼接。
// ============================================================================

function decodeString(s: string): string {
    let ans = '';
    let stack = [];
    let count = 0; // repeatCount
    for (let cur of s) {
        if (/[0-9]/.test(cur)) {
            // 遇数字时累积多位数重复次数 count
            count = count * 10 + Number(cur);
        } else if (/[a-z]/.test(cur)) {
            ans += cur;
        } else if ('[' == cur) {
            // 遇 '[' 将外层已构造串与倍数打包压栈，重置当前层状态
            stack.push([ans, count]);
            // reset
            ans = '';
            count = 0;
        } else {
            // match ']'
            // 遇 ']' 弹出外层状态，将当前层字符串重复 count 次后接回前缀 pre
            let [pre, count] = stack.pop();
            ans = pre + ans.repeat(count);
        }
    }
    return ans;
}
