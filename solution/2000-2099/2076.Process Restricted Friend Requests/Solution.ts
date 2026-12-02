// ============================================================================
// 2076. 处理含限制条件的好友请求 - 方法一：并查集
// 【算法思路】
// 使用带路径压缩的并查集维护当前的好友连通分量。按顺序处理每个好友请求 [u, v]：
// 先找到两人的根节点 pu = find(u) 与 pv = find(v)。若 pu == pv，两人已在同一朋友圈，请求直接成功。
// 否则遍历所有限制条件 [x, y]，若其根节点 (px, py) 恰好分别等于 (pu, pv) 或 (pv, pu)，说明合并 u、v 会导致 x、y 间接成为朋友，必须拒绝；
// 若所有限制均未冲突，则接受请求并将 pu 与 pv 合并。
// 【图示推演】
// 示例: n = 3, restrictions = [[0, 1]], requests = [[0, 2], [2, 1]]
// 初始并查集: {0}, {1}, {2}
// 请求 [0, 2]: find(0)=0, find(2)=2，限制 [0,1] 根为 (0,1) 不冲突 -> 合并 {0,2}，ans=[true]
// 请求 [2, 1]: find(2)=2(与0同组), find(1)=1，限制 [0,1] 根为 (2,1) 冲突 -> 拒绝，ans=[true, false]
// 【复杂度分析】
// 时间复杂度：O(q * m * α(n))，其中 q 为请求数，m 为限制数，α 为反阿克曼函数。
// 空间复杂度：O(n)，用于存储并查集父节点数组。
// ============================================================================

function friendRequests(n: number, restrictions: number[][], requests: number[][]): boolean[] {
    const p: number[] = Array.from({ length: n }, (_, i) => i);
    // 带路径压缩的并查集查找函数
    const find = (x: number): number => {
        if (p[x] !== x) {
            p[x] = find(p[x]);
        }
        return p[x];
    };
    const ans: boolean[] = [];
    for (const [u, v] of requests) {
        const pu = find(u);
        const pv = find(v);
        // 已在同一连通分量中则直接成功
        if (pu === pv) {
            ans.push(true);
        } else {
            let ok = true;
            for (const [x, y] of restrictions) {
                const px = find(x);
                const py = find(y);
                // 逐一检查限制条件，防止受限双方因本次合并而连通
                if ((px === pu && py === pv) || (px === pv && py === pu)) {
                    ok = false;
                    break;
                }
            }
            ans.push(ok);
            if (ok) {
                // 校验通过后合并两个集合
                p[pu] = pv;
            }
        }
    }
    return ans;
}
