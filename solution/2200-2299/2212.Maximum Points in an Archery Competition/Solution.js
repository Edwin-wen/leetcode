// ============================================================================
// 2212. 射箭比赛中的最大得分 - 方法一：二进制枚举
// 【算法思路】
// 计分区域只有 m = 12 个（0 到 11 环）。Bob 要赢下第 i 环，最少只需射出 aliceArrows[i] + 1 支箭即可获得 i 分，多射没有额外收益。
// 用 12 位二进制掩码 mask 枚举 Bob 赢下的区域子集（共 2^12 = 4096 种）：累加该子集所需的总箭数 cnt 与总得分 s，若 cnt <= numArrows 且 s > mx 则更新最优掩码 st。最后按 st 还原各环箭数，并将剩余未用完的箭全部放入 0 环即可。
// 【图示推演】
// 以 numArrows = 9, aliceArrows = [1,1,0,1,0,0,2,1,0,1,2,0] 为例：
// 枚举 mask，当选中 {4, 5, 7, 8, 9, 11} 等子集时，计算所需箭数 cnt = sum(alice[i]+1)
// 在满足 cnt <= 9 的所有掩码中找到最大得分 s = 47 对应的最优掩码 st
// 按 st 分配 alice[i]+1 支箭，剩余箭数加到 ans[0]
// 【复杂度分析】
// 时间复杂度：O(m * 2^m)，其中 m = 12，总计算量约 12 * 4096。
// 空间复杂度：O(1)（不计返回结果数组空间）。
// ============================================================================

/**
 * @param {number} numArrows
 * @param {number[]} aliceArrows
 * @return {number[]}
 */
var maximumBobPoints = function (numArrows, aliceArrows) {
    let [st, mx] = [0, 0];
    const m = aliceArrows.length;
    // 二进制枚举 Bob 获胜的区域集合 mask
    for (let mask = 1; mask < 1 << m; mask++) {
        let [cnt, s] = [0, 0];
        for (let i = 0; i < m; i++) {
            if ((mask >> i) & 1) {
                // 累加赢下第 i 环所需的最少箭数与得分
                cnt += aliceArrows[i] + 1;
                s += i;
            }
        }
        if (cnt <= numArrows && s > mx) {
            mx = s;
            st = mask;
        }
    }
    const ans = Array(m).fill(0);
    for (let i = 0; i < m; i++) {
        if ((st >> i) & 1) {
            ans[i] = aliceArrows[i] + 1;
            numArrows -= ans[i];
        }
    }
    // 将剩余的箭全部放入 0 环
    ans[0] += numArrows;
    return ans;
};
