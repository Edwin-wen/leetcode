// ============================================================================
// 1202. 交换字符串中的元素 - 方法一：并查集 + 分组排序
// 【算法思路】
// 1. 可交换关系具有传递性：用并查集将 pairs 中所有可互换的下标合并到同一连通分量，同一分量内的字符可以任意重排。
// 2. 按连通分量的根节点收集对应字符并逆序排序（便于 O(1) 从尾部弹出最小字符），再按原下标顺序从各自分量末尾弹出最小字符拼成字典序最小的字符串。
// 【图示推演】
// s = 「dcab」, pairs = [[0,3], [1,2]]
// 并查集连通分量: {0, 3} 字符 ['d','b'], {1, 2} 字符 ['c','a']
// 各自逆序排序: {0,3}->['d','b'], {1,2}->['c','a']
// 按 i=0..3 依次从尾弹出: 'b', 'a', 'c', 'd' -> 「bacd」
// 【复杂度分析】
// 时间复杂度：O(n log n + m * alpha(n))，n 为串长，m 为 pairs 长度；空间复杂度：O(n)。
// ============================================================================

function smallestStringWithSwaps(s: string, pairs: number[][]): string {
    const n = s.length;
    const p = new Array(n).fill(0).map((_, i) => i);
    const find = (x: number): number => {
        if (p[x] !== x) {
            p[x] = find(p[x]);
        }
        return p[x];
    };
    const d: string[][] = new Array(n).fill(0).map(() => []);
    for (const [a, b] of pairs) {
        // 并查集合并可交换的下标对
        p[find(a)] = find(b);
    }
    for (let i = 0; i < n; ++i) {
        d[find(i)].push(s[i]);
    }
    for (const e of d) {
        // 各分量内字符按降序排列，便于 pop() 取出最小字符
        e.sort((a, b) => b.charCodeAt(0) - a.charCodeAt(0));
    }
    const ans: string[] = [];
    for (let i = 0; i < n; ++i) {
        // 按原位置依次弹出所属分量的最小字符
        ans.push(d[find(i)].pop()!);
    }
    return ans.join('');
}
