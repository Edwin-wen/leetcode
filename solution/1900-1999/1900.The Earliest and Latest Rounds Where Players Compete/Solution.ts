// ============================================================================
// 1900. 最佳运动员的比拼回合 - 方法一：记忆化搜索 + 二进制枚举
//
// 【题目描述】
// n 名运动员参与一场锦标赛，所有运动员站成一排，并根据 最开始的 站位从 1 到 n 编号（运动员 1 是这一排中的第一个运动员，运动员 2 是第二个运动员，依此类推）。
//
// 锦标赛由多个回合组成（从回合 1 开始）。每一回合中，这一排从前往后数的第 i 名运动员需要与从后往前数的第 i 名运动员比拼，获胜者将会进入下一回合。如果当前回合中运动员数目为奇数，那么中间那位运动员将轮空晋级下一回合。
//
// - 例如，当前回合中，运动员 1, 2, 4, 6, 7 站成一排
//
// - 运动员 1 需要和运动员 7 比拼
//
// - 运动员 2 需要和运动员 6 比拼
//
// - 运动员 4 轮空晋级下一回合
//
// 每回合结束后，获胜者将会基于最开始分配给他们的原始顺序（升序）重新排成一排。
//
// 编号为 firstPlayer 和 secondPlayer 的运动员是本场锦标赛中的最佳运动员。在他们开始比拼之前，完全可以战胜任何其他运动员。而任意两个其他运动员进行比拼时，其中任意一个都有获胜的可能，因此你可以 裁定 谁是这一回合的获胜者。
//
// 给你三个整数 n、firstPlayer 和 secondPlayer 。返回一个由两个值组成的整数数组，分别表示两位最佳运动员在本场锦标赛中比拼的 最早 回合数和 最晚 回合数。
//
// 示例 1：
//
// 输入：n = 11, firstPlayer = 2, secondPlayer = 4
// 输出：[3,4]
// 解释：
// 一种能够产生最早回合数的情景是：
// 回合 1：1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
// 回合 2：2, 3, 4, 5, 6, 11
// 回合 3：2, 3, 4
// 一种能够产生最晚回合数的情景是：
// 回合 1：1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
// 回合 2：1, 2, 3, 4, 5, 6
// 回合 3：1, 2, 4
// 回合 4：2, 4
//
// 示例 2：
//
// 输入：n = 5, firstPlayer = 1, secondPlayer = 5
// 输出：[1,1]
// 解释：两名最佳运动员 1 和 5 将会在回合 1 进行比拼。
// 不存在使他们在其他回合进行比拼的可能。
//
// 提示：
//
// - 2 <= n <= 28
//
// - 1 <= firstPlayer < secondPlayer <= n
//
// 【算法思路】
// 定义状态 dfs(l, r, n) 表示当前共有 n 名运动员、两位最佳运动员位于 0-indexed 下标 l 和 r 时，两人相遇的最早和最晚回合数。若 l + r == n - 1，说明本回合两人直接对决，返回 [1, 1]。
// 否则，令 m = n / 2，用 m 位二进制掩码枚举前 m 场对决的胜负（若 n 为奇数则中间位 m 自动轮空晋级），并强制将 l、r 设为胜者、其对手设为败者。
// 按原顺序重新统计晋级人数 c 以及 l、r 在下一轮的新下标 a、b，递归求解 dfs(a, b, c) 并更新最早/最晚回合数；用三维数组 f[l][r][n]（或 @cache）记忆化结果避免重复搜索。
//
// 【图示推演】
// 示例: n = 5, firstPlayer = 1(l=0), secondPlayer = 3(r=2)
// l+r = 2 != 4 -> m=2, 枚举前2场胜负并强制 l=0, r=2 胜, 对手 4 败, 中间位 2 轮空:
//   第2场 (1 vs 3): 若 1 胜 -> 晋级 [0,1,2], 新状态 (0,2,3), 0+2==2 -> 第2回合相遇
//   第2场 (1 vs 3): 若 3 胜 -> 晋级 [0,2,3], 新状态 (0,1,3) -> 需第3回合相遇 -> 返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：状态数受限于 O(n^3)（n <= 28），每层枚举 2^(n/2) 种胜负组合，配合记忆化在约束范围内高效完成。
// - 空间复杂度：O(n^3)，用于三维记忆化数组 f[30][30][31]。
// ============================================================================

function earliestAndLatest(n: number, firstPlayer: number, secondPlayer: number): number[] {
    return dfs(firstPlayer - 1, secondPlayer - 1, n);
}

const f: number[][][] = Array.from({ length: 30 }, () =>
    Array.from({ length: 30 }, () => Array(31).fill(0)),
);

function dfs(l: number, r: number, n: number): number[] {
    if (f[l][r][n] !== 0) {
        return decode(f[l][r][n]);
    }
    // 两人位于对称位置，本回合直接相遇返回 [1, 1]
    if (l + r === n - 1) {
        f[l][r][n] = encode(1, 1);
        return [1, 1];
    }

    let min = Number.MAX_SAFE_INTEGER;
    let max = Number.MIN_SAFE_INTEGER;
    const m = n >> 1;

    // 二进制枚举本回合胜负组合，并强制设定 l、r 晋级
    for (let i = 0; i < 1 << m; i++) {
        const win: boolean[] = Array(n).fill(false);
        for (let j = 0; j < m; j++) {
            if ((i >> j) & 1) {
                win[j] = true;
            } else {
                win[n - 1 - j] = true;
            }
        }

        if (n & 1) {
            win[m] = true;
        }

        win[n - 1 - l] = false;
        win[n - 1 - r] = false;
        win[l] = true;
        win[r] = true;

        let a = 0,
            b = 0,
            c = 0;
        // 计算晋级后 l、r 的新位置 a、b 与剩余总人数 c
        for (let j = 0; j < n; j++) {
            if (j === l) a = c;
            if (j === r) b = c;
            if (win[j]) c++;
        }

        const t = dfs(a, b, c);
        min = Math.min(min, t[0] + 1);
        max = Math.max(max, t[1] + 1);
    }

    f[l][r][n] = encode(min, max);
    return [min, max];
}

function encode(x: number, y: number): number {
    return (x << 8) | y;
}

function decode(val: number): number[] {
    return [val >> 8, val & 255];
}
