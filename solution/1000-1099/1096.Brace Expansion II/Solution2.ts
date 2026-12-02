// ============================================================================
// 1096. 花括号展开 II - 方法二：语法分析
//
// 【算法思路】
// 为避免方法一重复拼接并扫描后缀的开销，采用递归下降语法分析直接按文法从左到右一次求值：
// expr() 解析由逗号分隔的若干 term 并取并集；term() 解析连续小写字母或花括号子表达式 '{' expr '}' 构成的因子，并与当前集合做笛卡尔积连接。最后将顶层结果排序即可。
//
// 【图示推演】
// expression = 「a{b,c}{d,e}」
//   term() 从左到右读取因子并做笛卡尔积：
//   初始 res = {「」}
//   × 因子「a」      -> {「a」}
//   × 因子「{b,c}」  -> {「ab」, 「ac」}
//   × 因子「{d,e}」  -> {「abd」, 「abe」, 「acd」, 「ace」}
// 排序后返回有序列表。
//
// 【复杂度分析】
// 时间复杂度 O(n^2 * 3^(n/7))，空间复杂度 O(n * 3^(n/7))，其中 n 为表达式长度。
// ============================================================================

function braceExpansionII(expression: string): string[] {
    let i = 0;
    // 解析 expr：收集并合并所有由逗号隔开的 term 结果
    const expr = (): Set<string> => {
        const res = term();
        while (i < expression.length && expression[i] === ',') {
            ++i;
            for (const w of term()) {
                res.add(w);
            }
        }
        return res;
    };
    // 解析 term：在分隔符外持续连接相邻的括号子式或字母因子
    const term = (): Set<string> => {
        let res = new Set<string>(['']);
        while (i < expression.length && expression[i] !== ',' && expression[i] !== '}') {
            let cur: Set<string>;
            if (expression[i] === '{') {
                ++i;
                cur = expr();
                ++i;
            } else {
                let j = i + 1;
                while (j < expression.length && expression[j] >= 'a' && expression[j] <= 'z') {
                    ++j;
                }
                cur = new Set([expression.slice(i, j)]);
                i = j;
            }
            const nxt = new Set<string>();
            // 对已有结果与当前因子集合执行笛卡尔积连接
            for (const a of res) {
                for (const b of cur) {
                    nxt.add(a + b);
                }
            }
            res = nxt;
        }
        return res;
    };
    return Array.from(expr()).sort();
}
