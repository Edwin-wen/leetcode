// ============================================================================
// 3477. 水果成篮 II - 方法一：模拟
// 【算法思路】
// 题目数据规模较小（n <= 100），可直接按题意顺序模拟：用布尔数组 vis 记录每个篮子是否已被占用，初始未放置水果数 ans = n。
// 从左到右遍历每种水果数量 x，在内层从左到右扫描篮子数组，找到第一个满足容量 >= x 且未被占用的篮子 i。
// 若找到则标记 vis[i] = true 并将 ans 减 1 后立即跳出内层循环；全部遍历结束后返回剩余未放置的水果种类数 ans。
// 【图示推演】
// 以 fruits = [4, 2, 5], baskets = [3, 5, 4] 为例（初始 ans = 3, vis = [F, F, F]）：
//   x = 4: 扫描 baskets -> i=0(3<4), i=1(5>=4, 未用) -> 占用 i=1, vis=[F,T,F], ans=2
//   x = 2: 扫描 baskets -> i=0(3>=2, 未用)           -> 占用 i=0, vis=[T,T,F], ans=1
//   x = 5: 扫描 baskets -> i=0(已用), i=1(已用), i=2(4<5) -> 无法放置, ans=1
//   最终返回 1。
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为数组长度，外层遍历水果、内层最坏扫描全部篮子。
// 空间复杂度：O(n)，用于存储篮子占用标记数组 vis。
// ============================================================================

function numOfUnplacedFruits(fruits: number[], baskets: number[]): number {
    const n = fruits.length;
    // 初始化篮子占用标记数组 vis 与未放置计数 ans
    const vis: boolean[] = Array(n).fill(false);
    let ans = n;
    for (const x of fruits) {
        for (let i = 0; i < n; ++i) {
            // 从左向右找到第一个容量 >= x 且空闲的篮子并占用
            if (baskets[i] >= x && !vis[i]) {
                vis[i] = true;
                --ans;
                break;
            }
        }
    }
    return ans;
}
