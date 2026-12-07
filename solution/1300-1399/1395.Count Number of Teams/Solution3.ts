// ============================================================================
// 1395. 统计作战单位数 - 方法三：记忆化搜索
// 【题目描述】
// n 名士兵站成一排。每个士兵都有一个 独一无二 的评分 rating 。
//
// 从中选出 3 个士兵组成一个作战单位，规则如下：
//
// - 从队伍中选出下标分别为 i、j、k 的 3 名士兵，他们的评分分别为 rating[i]、rating[j]、rating[k]
//
// - 作战单位需满足： rating[i] < rating[j] < rating[k] 或者 rating[i] > rating[j] > rating[k] ，其中 0 <= i < j < k < n
//
// 请你返回按上述条件组建的作战单位的方案数。
//
// 示例 1：
//
// 输入：rating = [2,5,3,4,1]
// 输出：3
// 解释：我们可以组建三个作战单位 (2,3,4)、(5,4,1)、(5,3,1) 。
//
// 示例 2：
//
// 输入：rating = [2,1,3]
// 输出：0
// 解释：根据题目条件，我们无法组建作战单位。
//
// 示例 3：
//
// 输入：rating = [1,2,3,4]
// 输出：4
//
// 提示：
//
// - n == rating.length
//
// - 3 <= n <= 1000
//
// - 1 <= rating[i] <= 10^5
//
// - rating 中的元素都是唯一的
//
// 【算法思路】
// 定义状态 fn(i, available, type) 表示当前位于下标 i、还需再选 available 名士兵、且保持严格递增（asc）或严格递减（desc）时的合法方案数。
// 当 available == 0 时返回 1；否则枚举所有 j > i，若 rating[j] 与 rating[i] 满足对应单调性则累加 fn(j, available - 1, type)，并用记忆化数组 f 缓存结果。最终对所有起点 i 累加 fn(i, 2, 'asc') + fn(i, 2, 'desc')。
// 【图示推演】
// 以 rating = [2, 5, 3, 4, 1] 为例：
// 起点 i=0 (值=2), asc, 还需 2 人 -> 转移到 j=2 (值=3), 还需 1 人 -> 转移到 j=3 (值=4), 还需 0 人 -> 返回 1
// 起点 i=1 (值=5), desc, 还需 2 人 -> 转移到 j=2 (值=3) 或 j=3 (值=4) -> 均转移到 j=4 (值=1) -> 返回 2
// 总方案数 = 1 + 2 = 3
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态数 O(n)，每次转移最多枚举 O(n) 个后继；空间复杂度：O(n)。
// ============================================================================

function numTeams(rating: number[]): number {
    const n = rating.length;
    const f: Record<Type, number[][]> = {
        asc: Array.from({ length: n }, () => Array(3).fill(-1)),
        desc: Array.from({ length: n }, () => Array(3).fill(-1)),
    };

    const fn = (i: number, available: number, type: Type) => {
        // 已选满 3 人，找到 1 种合法作战单位
        if (!available) {
            return 1;
        }
        // 命中记忆化缓存直接返回
        if (f[type][i][available] !== -1) {
            return f[type][i][available];
        }

        let ans = 0;
        for (let j = i + 1; j < n; j++) {
            if (rating[j] > rating[i]) {
                if (type === 'asc') {
                    // 严格递增方向递归选择下一个士兵
                    ans += fn(j, available - 1, 'asc');
                }
            } else {
                if (type === 'desc') {
                    ans += fn(j, available - 1, 'desc');
                }
            }
        }
        f[type][i][available] = ans;

        return ans;
    };

    let ans = 0;
    for (let i = 0; i < n; i++) {
        // 枚举起点 i，分别统计递增与递减方案
        ans += fn(i, 2, 'asc') + fn(i, 2, 'desc');
    }

    return ans;
}

type Type = 'asc' | 'desc';
