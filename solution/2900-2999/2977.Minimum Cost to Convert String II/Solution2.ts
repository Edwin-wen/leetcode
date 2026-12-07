// ============================================================================
// 2977. 转换字符串的最小成本 II - 方法二：字典树 + Floyd 算法 + 动态规划
//
// 【算法思路】
// 预处理阶段与方法一相同：用字典树为 original 和 changed 中的所有子串编号，再用 Floyd 算法计算任意两个编号之间的最小转换代价 g。
// 将自顶向下的记忆化搜索改写为自底向上的迭代动态规划，避免长串递归栈开销：令 f[i] 表示转换后缀 source[i..] 到 target[i..] 的最小成本，初始化 f[n] = 0。
// 倒序枚举 i = n - 1..0：若 source[i] == target[i] 先取 f[i + 1]，再同步沿字典树匹配 source[i..j] 与 target[i..j]，用 g[p.v][q.v] + f[j + 1] 更新 f[i]。
//
// 【图示推演】
// 倒序 DP 状态转移方向：
//   f[n] = 0
//   对 i = n - 1 递减到 0：
//     若 source[i] == target[i] -> f[i] = min(f[i], f[i + 1])
//     沿字典树同步匹配 j >= i   -> f[i] = min(f[i], g[id(s[i..j])][id(t[i..j])] + f[j + 1])
//   最终若 f[0] >= inf 返回 -1，否则返回 f[0]
//
// 【复杂度分析】
// 时间复杂度：O(m^3 + n^2 + m * L)，Floyd 耗时 O(m^3)，迭代 DP 耗时 O(n^2)。
// 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树与 DP 数组 f。
// ============================================================================

class Node {
    children: (Node | null)[] = Array(26).fill(null);
    v: number = -1;
}

function minimumCost(
    source: string,
    target: string,
    original: string[],
    changed: string[],
    cost: number[],
): number {
    const m = cost.length;
    const n = source.length;
    const g: number[][] = Array.from({ length: m << 1 }, () => Array(m << 1).fill(Infinity));
    const root: Node = new Node();
    let idx: number = 0;
    const insert = (w: string): number => {
        let node: Node = root;
        for (const c of w) {
            const i: number = c.charCodeAt(0) - 'a'.charCodeAt(0);
            if (node.children[i] === null) {
                node.children[i] = new Node();
            }
            node = node.children[i] as Node;
        }
        if (node.v < 0) {
            node.v = idx++;
        }
        return node.v;
    };
    for (let i = 0; i < m; ++i) {
        const x: number = insert(original[i]);
        const y: number = insert(changed[i]);
        g[x][y] = Math.min(g[x][y], cost[i]);
    }
    for (let k = 0; k < idx; ++k) {
        for (let i = 0; i < idx; ++i) {
            if (g[i][k] >= Infinity) {
                continue;
            }
            for (let j = 0; j < idx; ++j) {
                // Floyd 算法求任意两编号子串间的最小转换代价
                g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
            }
        }
    }
    const f: number[] = Array(n + 1).fill(Infinity);
    f[n] = 0;
    // 倒序迭代计算后缀最小转换代价 f[i]
    for (let i = n - 1; i >= 0; --i) {
        let res: number = source[i] === target[i] ? f[i + 1] : Infinity;
        let p: Node | null = root;
        let q: Node | null = root;
        // 双指针同步沿字典树匹配 source[i..j] 与 target[i..j]
        for (let j = i; j < n; ++j) {
            p = p.children[source.charCodeAt(j) - 97];
            q = q.children[target.charCodeAt(j) - 97];
            if (p === null || q === null) {
                break;
            }
            if (p.v < 0 || q.v < 0) {
                continue;
            }
            // 用子串转换代价加 f[j + 1] 更新最小值
            res = Math.min(res, g[p.v][q.v] + f[j + 1]);
        }
        f[i] = res;
    }
    return f[0] >= Infinity ? -1 : f[0];
}
