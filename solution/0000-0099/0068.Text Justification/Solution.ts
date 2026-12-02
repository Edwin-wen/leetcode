// ============================================================================
// 68. 文本左右对齐 - 方法一：模拟
//
// 【算法思路】
// 按贪心策略从左向右逐行收集单词：先放入当前行首词，再只要「当前总长 + 1个空格 + 下一单词长度 <= maxWidth」就继续加入。
// 成行后分两类排版：若已是最后一行或本行仅有一个单词，则左对齐，单词间仅放 1 个空格并在末尾补足空格；
// 否则计算本行需填充的总空格数 spaceWidth，将其均分给 t.size() - 1 个间隙，余数 m 个额外空格按从左到右顺序各多分配 1 个。
//
// 【图示推演】
// 以 words = [「This」, 「is」, 「an」, 「example」, 「of」, 「text」, 「justification.」], maxWidth = 16 为例：
// 第 1 行：装入 [「This」,「is」,「an」]（词长共 8，空格共 8，2 个间隙）-> 每隙 4 空格 -> 「This    is    an」
// 第 2 行：装入 [「example」,「of」,「text」]（词长共 13，空格共 3，2 个间隙）-> 商 1 余 1 -> 「example  of text」
// 第 3 行：末行只含 [「justification.」] -> 左对齐右侧补 2 空格 -> 「justification.  」
//
// 【复杂度分析】
// 时间复杂度：O(L)，L 为所有单词总长度，每个单词仅入行并拼接一次；空间复杂度：O(L)（或计入输出行所需空间）。
// ============================================================================

function fullJustify(words: string[], maxWidth: number): string[] {
    const ans: string[] = [];
    for (let i = 0, n = words.length; i < n;) {
        const t: string[] = [words[i]];
        let cnt = words[i++].length;
        // 尽可能多地将单词填入当前行，词间至少间隔 1 个空格
        while (i < n && cnt + 1 + words[i].length <= maxWidth) {
            t.push(words[i]);
            cnt += 1 + words[i++].length;
        }
        // 最后一行或单单词行左对齐，右侧用空格填满 maxWidth
        if (i === n || t.length === 1) {
            const left: string = t.join(' ');
            const right: string = ' '.repeat(maxWidth - left.length);
            ans.push(left + right);
            continue;
        }
        // 计算本行总空格数，w 为均分空格，m 为余数
        const spaceWidth: number = maxWidth - (cnt - t.length + 1);
        const w: number = Math.floor(spaceWidth / (t.length - 1));
        const m: number = spaceWidth % (t.length - 1);
        const row: string[] = [];
        // 逐个拼接单词，前 m 个间隙多放 1 个空格保证左重右轻
        for (let j = 0; j < t.length - 1; ++j) {
            row.push(t[j]);
            row.push(' '.repeat(w + (j < m ? 1 : 0)));
        }
        row.push(t[t.length - 1]);
        ans.push(row.join(''));
    }
    return ans;
}
