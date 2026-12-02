// ============================================================================
// 2014. 重复 K 次的最长子序列 - 方法一：BFS + 贪心校验
//
// 【算法思路】
// 因为 n < 8k，重复 k 次的子序列长度至多为 7，且每个组成字符在 s 中至少出现 k 次；先筛选出频次 >= k 的字符按字典序升序存入 cs。
// 从空串出发进行 BFS：每次从队首取出合法前缀 cur，依次按升序尝试在末尾追加 cs 中的字符得到 nxt，并用双指针 check(nxt, k) 判断 nxt*k 是否为 s 的子序列。
// 由于 BFS 按长度从小到大、同长度按字典序从小到大扩展，最后一个通过校验的 nxt 必然是最长且字典序最大的答案。
//
// 【图示推演】
// 以 s = 「letsleetcode」, k = 2 为例，频次 >= 2 的字符 cs = ['e', 'l', 't']：
//   长度 1 合法：e, l, t
//   长度 2 合法：et, le, lt, te
//   长度 3 合法：ete, let（最后入队，字典序更大） ==> 返回 「let」
//
// 【复杂度分析】
// 时间复杂度：O(n * Σ 合法候选串数)，其中长度不超过 7 且候选字符数不超过 7，合法状态数极少。
// 空间复杂度：O(合法候选串数)。
// ============================================================================

function longestSubsequenceRepeatedK(s: string, k: number): string {
    // 双指针校验 t 重复 k 次后是否为 s 的子序列
    const check = (t: string, k: number): boolean => {
        let i = 0;
        for (const c of s) {
            if (c === t[i]) {
                i++;
                if (i === t.length) {
                    k--;
                    if (k === 0) {
                        return true;
                    }
                    i = 0;
                }
            }
        }
        return false;
    };

    const cnt = new Array(26).fill(0);
    for (const c of s) {
        cnt[c.charCodeAt(0) - 97]++;
    }

    const cs: string[] = [];
    for (let i = 0; i < 26; ++i) {
        if (cnt[i] >= k) {
            // 按字典序收集出现次数不少于 k 的候选字符
            cs.push(String.fromCharCode(97 + i));
        }
    }

    const q: string[] = [''];
    let ans = '';
    while (q.length > 0) {
        const cur = q.shift()!;
        for (const c of cs) {
            const nxt = cur + c;
            if (check(nxt, k)) {
                // 若扩展后的 nxt 合法，则覆盖更新答案并入队继续扩展
                ans = nxt;
                q.push(nxt);
            }
        }
    }

    return ans;
}
