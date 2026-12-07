// ============================================================================
// 3213. 最小代价构造字符串 - 方法一：字符串哈希 + 动态规划 + 枚举长度
// 【题目描述】
// 给你一个字符串 target、一个字符串数组 words 以及一个整数数组 costs，这两个数组长度相同。
//
// 设想一个空字符串 s。
//
// 你可以执行以下操作任意次数（包括 零 次）：
//
// - 选择一个在范围 [0, words.length - 1] 的索引 i。
//
// - 将 words[i] 追加到 s。
//
// - 该操作的成本是 costs[i]。
//
// 返回使 s 等于 target 的 最小 成本。如果不可能，返回 -1。
//
// 示例 1：
//
// 输入： target = "abcdef", words = ["abdef","abc","d","def","ef"], costs = [100,1,1,10,5]
//
// 输出： 7
//
// 解释：
//
// - 选择索引 1 并以成本 1 将 "abc" 追加到 s，得到 s = "abc"。
//
// - 选择索引 2 并以成本 1 将 "d" 追加到 s，得到 s = "abcd"。
//
// - 选择索引 4 并以成本 5 将 "ef" 追加到 s，得到 s = "abcdef"。
//
// 示例 2：
//
// 输入： target = "aaaa", words = ["z","zz","zzz"], costs = [1,10,100]
//
// 输出： -1
//
// 解释：
//
// 无法使 s 等于 target，因此返回 -1。
//
// 提示：
//
// - 1 <= target.length <= 5 * 10^4
//
// - 1 <= words.length == costs.length <= 5 * 10^4
//
// - 1 <= words[i].length <= target.length
//
// - 所有 words[i].length 的总和小于或等于 5 * 10^4
//
// - target 和 words[i] 仅由小写英文字母组成。
//
// - 1 <= costs[i] <= 10^4
//
// 【算法思路】
// 设 f[i] 表示构造 target 前 i 个字符的最小代价，初始 f[0] = 0，其余为无穷大。
// 由于所有单词长度总和 L <= 5*10^4，不同的单词长度种类至多 O(sqrt(L)) 种。
// 预处理 target 的多项式前缀哈希以及「单词哈希值 -> 最小代价」映射表，DP 时对每个位置 i 仅枚举有序去重后的单词长度 j，O(1) 查询 target[i-j+1..i] 的哈希值并执行转移 f[i] = min(f[i], f[i-j] + d[hash])。
// 【图示推演】
// 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
// 去重长度集合 ss = {1, 2, 3}，初始 f[0] = 0
// i=3: 枚举 j=3, 「abc」命中 -> f[3] = f[0] + 1 = 1
// i=4: 枚举 j=1, 「d」命中 -> f[4] = f[3] + 1 = 2
// i=6: 枚举 j=2, 「ef」命中 -> f[6] = f[4] + 5 = 7
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(L))，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
// ============================================================================

class Hashing {
    private p: bigint[];
    private h: bigint[];
    private mod: bigint;

    constructor(word: string, base: number, mod: number) {
        const n = word.length;
        this.mod = BigInt(mod);
        const b = BigInt(base);
        this.p = new Array(n + 1);
        this.h = new Array(n + 1);
        this.p[0] = 1n;
        this.h[0] = 0n;
        for (let i = 1; i <= n; i++) {
            this.p[i] = (this.p[i - 1] * b) % this.mod;
            this.h[i] = (this.h[i - 1] * b + BigInt(word.charCodeAt(i - 1))) % this.mod;
        }
    }

    public query(l: number, r: number): number {
        const res =
            // 使用 BigInt 防止乘法溢出，O(1) 查询子串哈希
            (this.h[r] - ((this.h[l - 1] * this.p[r - l + 1]) % this.mod) + this.mod) % this.mod;
        return Number(res);
    }
}

function minimumCost(target: string, words: string[], costs: number[]): number {
    const base = 13331;
    const mod = 998244353;
    const inf = 1e9;
    const n = target.length;
    const hashing = new Hashing(target, base, mod);
    const f = new Array(n + 1).fill(inf);
    f[0] = 0;

    // 去重并升序排列所有单词长度，便于内层循环剪枝
    const ss = Array.from(new Set(words.map(w => w.length))).sort((a, b) => a - b);
    const d = new Map<number, number>();

    for (let i = 0; i < words.length; i++) {
        let x = 0n;
        const b = BigInt(base);
        const m = BigInt(mod);
        const word = words[i];
        for (let j = 0; j < word.length; j++) {
            x = (x * b + BigInt(word.charCodeAt(j))) % m;
        }
        const hashVal = Number(x);
        d.set(hashVal, Math.min(d.get(hashVal) ?? inf, costs[i]));
    }

    for (let i = 1; i <= n; i++) {
        for (const j of ss) {
            if (j > i) break;
            const x = hashing.query(i - j + 1, i);
            if (d.has(x)) {
                // 后缀哈希命中时更新构造前 i 个字符的最小代价
                f[i] = Math.min(f[i], f[i - j] + d.get(x)!);
            }
        }
    }

    return f[n] >= inf ? -1 : f[n];
}
