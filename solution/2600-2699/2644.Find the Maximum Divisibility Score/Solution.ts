// ============================================================================
// 2644. 找出可整除性得分最大的整数 - 方法一：枚举
// 【算法思路】
// 遍历 divisors 中的每个除数 div，扫描 nums 统计能被 div 整除的元素个数 cnt。
// 维护全局最大得分 mx 与对应除数 ans：若 cnt > mx 则同时更新 mx 和 ans；若 cnt == mx 则取较小的除数 ans = min(ans, div)。
// 【图示推演】
// nums = [2, 9, 15, 50], divisors = [5, 3, 7, 2]：
//   div=5 -> 15,50 可整除 -> cnt=2 -> mx=2, ans=5
//   div=3 -> 9,15  可整除 -> cnt=2 == mx -> ans=min(5,3)=3
//   div=7 -> 0 个  可整除 -> cnt=0 < mx  -> 不变
//   div=2 -> 2,50  可整除 -> cnt=2 == mx -> ans=min(3,2)=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m、n 分别为 nums 和 divisors 的长度。
// 空间复杂度：O(1)。
// ============================================================================

function maxDivScore(nums: number[], divisors: number[]): number {
    let ans: number = divisors[0];
    let mx: number = 0;
    for (const div of divisors) {
        // 统计当前除数 div 能整除的 nums 元素个数
        const cnt = nums.reduce((a, b) => a + (b % div == 0 ? 1 : 0), 0);
        if (mx < cnt) {
            mx = cnt;
            ans = div;
        } else if (mx === cnt && ans > div) {
            // 得分相同时取更小的除数
            ans = div;
        }
    }
    return ans;
}
