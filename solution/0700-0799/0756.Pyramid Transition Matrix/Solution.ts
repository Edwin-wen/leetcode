// ============================================================================
// 756. 金字塔转换矩阵 - 方法一：记忆化搜索
// 【算法思路】
// 将 allowed 中的所有三元组预处理为映射关系：任意相邻两块 (a, b) 对应其上方可放置的候选字符集合。从底层 bottom 开始自底向上递归构建上一层，当当前层长度缩减至 1 时说明成功到达金字塔顶，返回 true。
// 由于不同构建路径可能生成相同的中间层字符串或中间构造状态，使用记忆化哈希表缓存已搜索过的状态结果，避免重复递归同一子问题。
// 【图示推演】
// 以 bottom = 「BCD」, allowed = [「BCC」, 「CDE」, 「CEA」, 「FFF」] 为例：
//   底层 「BCD」：相邻对 (B,C)->{C}, (C,D)->{E}，生成下一层 「CE」
//   二层 「CE」 ：相邻对 (C,E)->{A}，生成顶层 「A」
//   顶层 「A」 长度为 1，递归返回 true。
// 【复杂度分析】
// 时间复杂度：O(A^n)，其中 A <= 7 为字符集大小，n 为 bottom 长度（n <= 6），记忆化剪枝后实际状态远少于上界。
// 空间复杂度：O(A^n)，用于存储记忆化缓存与递归调用栈。
//
// 【语言实现说明】
// 使用 7x7 位掩码数组 d[a][b] 存储候选字符，dfs 逐字符回溯构造上一层字符数组 t 并以 「s.t」 记忆化。
// ============================================================================

function pyramidTransition(bottom: string, allowed: string[]): boolean {
    const d: number[][] = Array.from({ length: 7 }, () => Array(7).fill(0));
    for (const s of allowed) {
        const a = s.charCodeAt(0) - 65;
        const b = s.charCodeAt(1) - 65;
        const c = s.charCodeAt(2) - 65;
        // 将合法顶部字符压缩到 7 位掩码中
        d[a][b] |= 1 << c;
    }

    const f = new Map<string, boolean>();

    const dfs = (s: string, t: string[]): boolean => {
        if (s.length === 1) return true;
        // 上一层字符凑齐后，拼接成新层继续递归
        if (t.length + 1 === s.length) {
            return dfs(t.join(''), []);
        }

        // 检查当前构造状态是否已缓存
        const key = s + '.' + t.join('');
        if (f.has(key)) return f.get(key)!;

        const i = t.length;
        const a = s.charCodeAt(i) - 65;
        const b = s.charCodeAt(i + 1) - 65;
        let cs = d[a][b];

        for (let c = 0; c < 7; c++) {
            // 枚举候选顶部字符并回溯搜索
            if ((cs >> c) & 1) {
                t.push(String.fromCharCode(65 + c));
                if (dfs(s, t)) {
                    f.set(key, true);
                    return true;
                }
                t.pop();
            }
        }

        f.set(key, false);
        return false;
    };

    return dfs(bottom, []);
}
