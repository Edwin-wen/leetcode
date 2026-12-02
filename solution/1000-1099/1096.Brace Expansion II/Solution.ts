// ============================================================================
// 1096. 花括号展开 II - 方法一：递归
//
// 【算法思路】
// 表达式由小写字母、逗号（并集）和嵌套花括号（分组与连接）构成。由于表达式长度不超过 60，可通过递归逐层消去最内层花括号。
// 每次寻找第一个右花括号 '}' 及其向左匹配的左花括号 '{'，将括号内按逗号拆分成若干选项 b_i，分别与前缀 a、后缀 c 拼接成 a + b_i + c 后继续递归；当不再含花括号时加入集合去重，最后按字典序排序返回。
//
// 【图示推演】
// expression = 「{a,b}{c,{d,e}}」
//   1) 首个 '}' 对应 「{a,b}」 -> 拆成 「a{c,{d,e}}」 与 「b{c,{d,e}}」
//   2) 「a{c,{d,e}}」 首个 '}' 对应 「{d,e}」 -> 拆成 「a{c,d}」 与 「a{c,e}」
//   3) 继续展开 「{c,d}」、「{c,e}」 得 ac, ad, ae；同理另一支得 bc, bd, be
// 去重排序结果：[「ac」, 「ad」, 「ae」, 「bc」, 「bd」, 「be」]
//
// 【复杂度分析】
// 时间复杂度 O(3^(n/6))，空间复杂度 O(n * 3^(n/7))，其中 n 为表达式长度。
// ============================================================================

function braceExpansionII(expression: string): string[] {
    const dfs = (exp: string) => {
        // 查找首个 '}'，若不存在则说明表达式已展开为单一字符串
        const j = exp.indexOf('}');
        if (j === -1) {
            s.add(exp);
            return;
        }
        // 反向查找配对 '{' 并拆出前缀 a 与后缀 c
        const i = exp.lastIndexOf('{', j);
        const a = exp.substring(0, i);
        const c = exp.substring(j + 1);
        // 按逗号拆分子表达式，逐个拼接并递归展开
        for (const b of exp.substring(i + 1, j).split(',')) {
            dfs(a + b + c);
        }
    };
    const s: Set<string> = new Set();
    dfs(expression);
    return Array.from(s).sort();
}
