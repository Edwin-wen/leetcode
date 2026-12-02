// ============================================================================
// 1240. 铺瓷砖 - 方法一：递归回溯 + 状态压缩
//
// 【算法思路】
// 由于矩形尺寸 n, m <= 13，可用长度为 n 的整数数组 filled 进行状态压缩，filled[i] 的第 j 位为 1 表示 (i, j) 已被覆盖。
// 按行优先顺序搜索第一个未覆盖的格子 (i, j)：若当前已用块数 t + 1 >= ans 则直接剪枝；否则计算从 (i, j) 出发向下、向右可延伸的最大连续空位长度 mx = min(r, c)。
// 从小到大枚举正方形边长 w = 1..mx，增量将新边框置 1 后递归 (i, j + w, t + 1)；全部尝试完毕后将 mx x mx 区域异或清零回溯。
//
// 【图示推演】
// n = 2, m = 3, 初始 filled = [000, 000], ans = 6
// (0,0) 处 mx = 2:
//   w=1: 铺 [0,0], 递归 (0,1,t=1) -> 后续至少需 5 块或 3 块
//   w=2: 铺 [0..1, 0..1], 递归 (0,2,t=1) -> 铺 2 个 1x1 共 t=3, 更新 ans=3
//
// 【复杂度分析】
// 时间复杂度：最坏指数级，但在 n, m <= 13 与最优性剪枝 t + 1 < ans 下运行极快。
// 空间复杂度：O(n + m)，用于存储行掩码数组 filled 及递归调用栈。
// ============================================================================

function tilingRectangle(n: number, m: number): number {
    let ans = n * m;
    const filled: number[] = new Array(n).fill(0);
    const dfs = (i: number, j: number, t: number) => {
        if (j === m) {
            ++i;
            j = 0;
        }
        if (i === n) {
            ans = t;
            return;
        }
        if ((filled[i] >> j) & 1) {
            dfs(i, j + 1, t);
        // 最优性剪枝：仅当 t + 1 < ans 时继续尝试放置
        } else if (t + 1 < ans) {
            let [r, c] = [0, 0];
            for (let k = i; k < n; ++k) {
                if ((filled[k] >> j) & 1) {
                    break;
                }
                ++r;
            }
            for (let k = j; k < m; ++k) {
                if ((filled[i] >> k) & 1) {
                    break;
                }
                ++c;
            }
            const mx = Math.min(r, c);
            // 增量铺设边长为 w 的正方形并递归搜索
            for (let w = 1; w <= mx; ++w) {
                for (let k = 0; k < w; ++k) {
                    filled[i + w - 1] |= 1 << (j + k);
                    filled[i + k] |= 1 << (j + w - 1);
                }
                dfs(i, j + w, t + 1);
            }
            for (let x = i; x < i + mx; ++x) {
                for (let y = j; y < j + mx; ++y) {
                    // 异或还原 mx x mx 区域以完成回溯
                    filled[x] ^= 1 << y;
                }
            }
        }
    };
    dfs(0, 0, 0);
    return ans;
}
