// ============================================================================
// 3591. 检查元素频次是否为质数 - 方法一：计数 + 判断质数
//
// 【算法思路】
// 使用哈希表统计数组 nums 中每个不同元素的出现频次。
// 遍历所有频次值 x，利用试除法（枚举 2 到 sqrt(x) 的因子）判断其是否为质数；只要存在任意一个质数频次即返回 true，否则返回 false。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 4, 5, 4] 为例：
// 频次统计：cnt = {1:1, 2:1, 3:1, 4:2, 5:1}
// 逐个判质：isPrime(1)=false, ..., isPrime(2)=true
// 存在质数频次 2，返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(M))，空间复杂度 O(n)，其中 n 为数组长度，M 为最大频次。
// ============================================================================

function checkPrimeFrequency(nums: number[]): boolean {
    const cnt: Record<number, number> = {};
    for (const x of nums) {
        // 统计数组中每个元素的出现频次
        cnt[x] = (cnt[x] || 0) + 1;
    }
    for (const x of Object.values(cnt)) {
        // 检查当前频次是否为质数，存在一个即可返回 true
        if (isPrime(x)) {
            return true;
        }
    }
    return false;
}

function isPrime(x: number): boolean {
    if (x < 2) {
        return false;
    }
    // 试除法判断 x 是否为质数，枚举到 sqrt(x) 即可
    for (let i = 2; i * i <= x; i++) {
        if (x % i === 0) {
            return false;
        }
    }
    return true;
}
