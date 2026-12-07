// ============================================================================
// 3003. 执行操作后的最大分割数量 - 方法二：可达状态预处理 + 逆向动态规划
// 【算法思路】
// 为避免 n <= 10^4 时深度递归引发栈溢出，将记忆化搜索改为迭代 DP：先从左到右前推每个下标 i 实际可达的压缩状态 key = (cur << 1) | t。
// 再按 i 从 n - 1 到 0 逆向计算每个可达状态的最大分割数 f[i][key]，边界 i = n 返回 1，最终答案为 f[0][(0 << 1) | 1]。
// 【图示推演】
// 两阶段迭代流程：
//   阶段 1（正向 0 -> n-1）：由 reach[0] = {(0, 1)} 逐层扩展不修改与修改 26 字母后的可达状态 reach[i+1]
//   阶段 2（逆向 n-1 -> 0）：对每个 key in reach[i]，查表 get(i+1, next_key) 转移最大段数
//   最终从 f[0] 读取初始状态 (cur=0, t=1) 的结果。
// 【复杂度分析】
// 时间复杂度 O(n * |Sigma| * k)；空间复杂度 O(n * |Sigma| * k)，消除递归调用栈开销。
// ============================================================================

function maxPartitionsAfterOperations(s: string, k: number): number {
    const n = s.length;
    const masks = new Array(n);
    for (let i = 0; i < n; ++i) {
        masks[i] = 1 << (s.charCodeAt(i) - 97);
    }
    const reach: Set<number>[] = Array.from({ length: n + 1 }, () => new Set());
    const f: Map<number, number>[] = Array.from({ length: n + 1 }, () => new Map());
    reach[0].add(1);
    // 阶段一：从左到右收集每个下标所有可达的 (cur, t) 状态
    for (let i = 0; i < n; ++i) {
        const v = masks[i];
        for (const key of reach[i]) {
            const cur = key >> 1;
            const t = key & 1;
            let nxt = cur | v;
            if (bitCount(nxt) > k) {
                reach[i + 1].add((v << 1) | t);
            } else {
                reach[i + 1].add((nxt << 1) | t);
            }
            if (t) {
                for (let j = 0; j < 26; ++j) {
                    const bit = 1 << j;
                    nxt = cur | bit;
                    if (bitCount(nxt) > k) {
                        reach[i + 1].add(bit << 1);
                    } else {
                        reach[i + 1].add(nxt << 1);
                    }
                }
            }
        }
    }
    const get = (i: number, key: number): number => {
        if (i === n) {
            return 1;
        }
        return f[i].get(key)!;
    };
    // 阶段二：从右到左基于可达状态逆向递推最大分割数
    for (let i = n - 1; i >= 0; --i) {
        const v = masks[i];
        for (const key of reach[i]) {
            const cur = key >> 1;
            const t = key & 1;
            let nxt = cur | v;
            let ans = 0;
            if (bitCount(nxt) > k) {
                ans = get(i + 1, (v << 1) | t) + 1;
            } else {
                ans = get(i + 1, (nxt << 1) | t);
            }
            // 若仍有修改额度，枚举替换 26 个字母并取最大段数
            if (t) {
                for (let j = 0; j < 26; ++j) {
                    const bit = 1 << j;
                    nxt = cur | bit;
                    if (bitCount(nxt) > k) {
                        ans = Math.max(ans, get(i + 1, bit << 1) + 1);
                    } else {
                        ans = Math.max(ans, get(i + 1, nxt << 1));
                    }
                }
            }
            f[i].set(key, ans);
        }
    }
    return f[0].get(1)!;
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
