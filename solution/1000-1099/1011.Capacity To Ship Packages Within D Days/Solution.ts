// ============================================================================
// 1011. 在 D 天内送达包裹的能力 - 方法一：二分查找
//
// 【算法思路】
// 船的最低运载能力至少要装下最重的单个包裹 max(weights)，至多一次装完所有包裹 sum(weights)。
// 运载能力越大，按顺序装运所需的天数越少，具备单调性，因此可在 [max(weights), sum(weights)] 区间内二分查找最小可行能力。
// 判定函数 check(mx) 贪心按顺序装船：累加当前船载重，若超过 mx 则开启新的一天并将当前包裹放至下一天，最终判断所需天数是否不超过 days。
//
// 【图示推演】
// 以 weights = [1,2,3,4,5,6,7,8,9,10], days = 5 为例：
// 下界 left = max = 10，上界 right = sum = 55
// mid = 32 -> 2 天 <= 5 -> 收缩右边界 right = 32
// mid = 21 -> 3 天 <= 5 -> 收缩右边界 right = 21
// mid = 15 -> [1..5][6,7][8][9][10] 共 5 天 <= 5 -> right = 15
// mid = 14 -> 需 6 天 > 5 -> left = 15，最终收敛于 15。
//
// 【复杂度分析】
// 时间复杂度：O(n log(sum(weights)))，每次二分判定需 O(n) 顺序扫描包裹。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================

function shipWithinDays(weights: number[], days: number): number {
    let left = 0;
    let right = 0;
    // 统计最重包裹作为二分下界 left，总重量作为上界 right
    for (const w of weights) {
        left = Math.max(left, w);
        right += w;
    }
    // 判定给定运力 mx 能否在 days 天内按序运完所有包裹
    const check = (mx: number) => {
        let ws = 0;
        let cnt = 1;
        for (const w of weights) {
            ws += w;
            // 当天装不下时换用下一天的船并增加天数计数
            if (ws > mx) {
                ws = w;
                ++cnt;
            }
        }
        return cnt <= days;
    };
    // 标准二分模板寻找最小可行运载能力
    while (left < right) {
        const mid = (left + right) >> 1;
        if (check(mid)) {
            right = mid;
        } else {
            left = mid + 1;
        }
    }
    return left;
}
