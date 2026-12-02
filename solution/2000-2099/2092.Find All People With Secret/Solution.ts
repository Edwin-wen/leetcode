// ============================================================================
// 2092. 找出知晓秘密的所有专家 - 方法一：按时间分组 + BFS 图遍历
//
// 【算法思路】
// 1. 秘密共享在同一时刻是瞬时且可传递的，但不同时刻之间不会逆向传播。因此先将所有会议按时间 time 升序排序。
// 2. 维护布尔数组 vis 表示每位专家是否已知晓秘密，初始 vis[0] = vis[firstPerson] = true。
// 3. 双指针 [i, j] 切分出同一时刻的所有会议，建立该时刻的临时无向图 g 并收集参与者集合 s；将 s 中所有已知情者入队，执行 BFS 将同一连通分量内的专家全部标记为知情，再推进到下一时刻。
//
// 【图示推演】
// n = 6, firstPerson = 1, 初始 vis = {0, 1}
// 按时间分组处理 meetings:
//   t = 5:  边 (1,2)   -> 1 已知情 -> BFS 传播至 2, vis = {0, 1, 2}
//   t = 8:  边 (2,3)   -> 2 已知情 -> BFS 传播至 3, vis = {0, 1, 2, 3}
//   t = 10: 边 (1,5)   -> 1 已知情 -> BFS 传播至 5, vis = {0, 1, 2, 3, 5}
//
// 【复杂度分析】
// 时间复杂度：O(m log m + n)，其中 m 为会议数、n 为专家数，排序耗时 O(m log m)，每条会议边建图与 BFS 仅处理常数次。
// 空间复杂度：O(m + n)，用于存储临时图、队列及访问数组。
// ============================================================================

function findAllPeople(n: number, meetings: number[][], firstPerson: number): number[] {
    const vis: boolean[] = Array(n).fill(false);
    vis[0] = true;
    vis[firstPerson] = true;

    // 按会议时间戳升序排序
    meetings.sort((x, y) => x[2] - y[2]);

    for (let i = 0, m = meetings.length; i < m;) {
        let j = i;
        // 双指针切分出同一时刻的所有会议 [i, j]
        while (j + 1 < m && meetings[j + 1][2] === meetings[i][2]) {
            ++j;
        }

        const g = new Map<number, number[]>();
        const s = new Set<number>();

        for (let k = i; k <= j; ++k) {
            const x = meetings[k][0];
            const y = meetings[k][1];

            if (!g.has(x)) g.set(x, []);
            if (!g.has(y)) g.set(y, []);

            // 构建本时刻的临时无向图并记录参与者集合
            g.get(x)!.push(y);
            g.get(y)!.push(x);

            s.add(x);
            s.add(y);
        }

        const q: number[] = [];
        for (const u of s) {
            if (vis[u]) {
                q.push(u);
            }
        }

        // BFS 遍历连通分量，将秘密传播给同组所有专家
        for (const u of q) {
            for (const v of g.get(u)!) {
                if (!vis[v]) {
                    vis[v] = true;
                    q.push(v);
                }
            }
        }

        i = j + 1;
    }

    const ans: number[] = [];
    for (let i = 0; i < n; ++i) {
        if (vis[i]) {
            ans.push(i);
        }
    }
    return ans;
}
