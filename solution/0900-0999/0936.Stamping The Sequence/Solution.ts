// ============================================================================
// 936. 戳印序列 - 方法一：逆向思维 + 拓扑排序
//
// 【算法思路】
// 正向盖章时后盖的印章会覆盖先盖的字母，直接模拟极难确定顺序；改用逆向思维，从 target 出发每次寻找一个匹配窗口将其揭成通配符 「?」。
// 记印章长为 m、目标串长为 n，共有 n - m + 1 个合法窗口起点 i。维护每个窗口尚未与印章匹配（且尚未被揭成 「?」）的字符数作为入度 indeg[i]（初值为 m）。
// 同时建立邻接表 g[pos] 记录目标串下标 pos 上与对应印章字符不匹配的窗口编号。初始化时若窗口 i 入度为 0 则入队。
// 拓扑排序过程中，每次出队一个入度为 0 的窗口 i 并记录到答案 ans，将其覆盖的 m 个位置中尚未访问的位置全部标记为已覆盖（等价于变成 「?」），同时把这些位置在 g 中关联的所有窗口入度减 1；若减至 0 则入队。
// 最后检查是否全部 n 个位置都被标记覆盖：若全部覆盖则将逆向操作序列 ans 反转即为正向盖章顺序；否则无解返回空数组。
//
// 【图示推演】
// 以 stamp = 「abc」 (m=3), target = 「ababc」 (n=5) 为例：
// 窗口 0 (aba): 匹配 a,b，2不匹配 c ──> indeg[0]=1, g[2]=[0]
// 窗口 1 (bab): 全不匹配         ──> indeg[1]=3, g[1]+=[1], g[2]+=[1], g[3]+=[1]
// 窗口 2 (abc): 全匹配           ──> indeg[2]=0 ──> 队列 q=[2]
// 1. 出队窗口 2 (ans=[2])：覆盖位置 2,3,4（相当于变为 「ab???」）：
//    位置 2 通知 g[2]={0,1} ──> indeg[0] 减为 0 入队；位置 3 通知 g[3]={1} ──> indeg[1]=1
// 2. 出队窗口 0 (ans=[2,0])：覆盖未访问位置 0,1（变为 「?????」），通知位置 1 令 indeg[1]=0 入队
// 3. 出队窗口 1 (ans=[2,0,1])：位置均已覆盖。全部位置已标记，反转得正向顺序 [1, 0, 2]（或对应拓扑序）。
//
// 【复杂度分析】
// 时间复杂度：O(n * (n - m + 1))，最坏情况下建图与拓扑松弛的总边数为 O(m * (n - m + 1))；空间复杂度：O(m * (n - m + 1))，用于存储邻接表 g 与辅助数组。
// ============================================================================

function movesToStamp(stamp: string, target: string): number[] {
    const m: number = stamp.length;
    const n: number = target.length;
    const indeg: number[] = Array(n - m + 1).fill(m);
    const g: number[][] = Array.from({ length: n }, () => []);
    const q: number[] = [];
    // 初始化每个窗口的失配数 indeg，并把失配位置映射到窗口列表 g
    for (let i = 0; i < n - m + 1; ++i) {
        for (let j = 0; j < m; ++j) {
            if (target[i + j] === stamp[j]) {
                if (--indeg[i] === 0) {
                    q.push(i);
                }
            } else {
                g[i + j].push(i);
            }
        }
    }

    const ans: number[] = [];
    const vis: boolean[] = Array(n).fill(false);
    // 队列推进拓扑排序，逐个剥离可逆向还原为 「?」 的窗口
    while (q.length) {
        const i: number = q.shift()!;
        ans.push(i);
        for (let j = 0; j < m; ++j) {
            // 首次覆盖位置 i+j 时触发入度松弛，入度归零的窗口随即入队
            if (!vis[i + j]) {
                vis[i + j] = true;
                for (const k of g[i + j]) {
                    if (--indeg[k] === 0) {
                        q.push(k);
                    }
                }
            }
        }
    }
    // 检验 target 所有位置均已覆盖后反转序列返回
    if (!vis.every(v => v)) {
        return [];
    }
    ans.reverse();
    return ans;
}
