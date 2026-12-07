// ============================================================================
// 3003. 执行操作后的最大分割数量 - 方法一：记忆化搜索 + 状态压缩
// 【算法思路】
// 定义 dfs(i, cur, t) 表示处理到下标 i、当前段已含字符位掩码为 cur、剩余可修改次数为 t（0 或 1）时能得到的最大分割数。
// 不修改时将 s[i] 并入 cur，若不同字符数超过 k 则新开一段（分割数 +1，掩码重置为 s[i]）；若 t = 1，再枚举将 s[i] 改为 26 个字母之一并置 t = 0，取所有转移的最大值并记忆化。
// 【图示推演】
// 以 s = 「accca」, k = 2 为例，从 dfs(0, 0, 1) 出发：
//   i=0('a'): 不改 -> cur={a}
//   i=1('c'): 不改 -> cur={a,c}
//   i=2('c'): 改 'c' 为 'b' (t: 1->0) -> {a,c,b} 超过 k=2，新开一段 (+1)，cur={b}
//   i=3('c'): cur={b,c}；i=4('a'): {b,c,a} 超过 k=2，新开一段 (+1)，cur={a}
//   i=5 结束返回 1，总分割数 = 1 + 1 + 1 = 3。
// 【复杂度分析】
// 时间复杂度 O(n * |Sigma| * k)，实际可达状态稀疏；空间复杂度 O(n * |Sigma| * k)。
// ============================================================================

function maxPartitionsAfterOperations(s: string, k: number): number {
    const n = s.length;
    const f: Map<bigint, number> = new Map();
    const dfs = (i: number, cur: number, t: number): number => {
        if (i >= n) {
            return 1;
        }
        // 将三元组 (i, cur, t) 压缩为 BigInt 作为缓存键
        const key = (BigInt(i) << 27n) | (BigInt(cur) << 1n) | BigInt(t);
        if (f.has(key)) {
            return f.get(key)!;
        }
        const v = 1 << (s.charCodeAt(i) - 97);
        let nxt = cur | v;
        let ans = 0;
        // 不修改 s[i]：若加入后不同字符数超过 k 则新开一段
        if (bitCount(nxt) > k) {
            ans = dfs(i + 1, v, t) + 1;
        } else {
            ans = dfs(i + 1, nxt, t);
        }
        // 若仍有修改机会，枚举将 s[i] 替换为 26 个字母之一
        if (t) {
            for (let j = 0; j < 26; ++j) {
                nxt = cur | (1 << j);
                if (bitCount(nxt) > k) {
                    ans = Math.max(ans, dfs(i + 1, 1 << j, 0) + 1);
                } else {
                    ans = Math.max(ans, dfs(i + 1, nxt, 0));
                }
            }
        }
        f.set(key, ans);
        return ans;
    };
    return dfs(0, 0, 1);
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
