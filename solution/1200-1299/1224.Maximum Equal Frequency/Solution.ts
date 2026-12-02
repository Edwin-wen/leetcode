// ============================================================================
// 1224. 最大相等频率 - 方法一：逆序枚举前缀 + 哈希表试删校验
// 【算法思路】
// 1. 先用哈希表 map 统计整个数组的频次，再从长到短逆序枚举前缀右端点 i。
// 2. 对当前前缀，枚举尝试将 map 中某个键 k 的频次减 1，检查剩余所有非零频次是否全部相等；首个满足条件的前缀长度即为最大长度，否则从 map 中移除 nums[i] 继续缩短前缀。
// 【图示推演】
// nums = [2, 2, 1, 1, 5, 3, 3, 5]
// i=7(全长 8): 试删任意键均无法使剩余非零频次全相等 -> 扣减 nums[7]=5
// i=6(前缀长 7): 试删键 5 后剩余 {2:2, 1:2, 3:2} 全部相等 -> 返回 7
// 【复杂度分析】
// 时间复杂度：O(n * U^2)（最坏情况下 U 为不同元素个数）；空间复杂度：O(U)。
// ============================================================================

function maxEqualFreq(nums: number[]): number {
    const n = nums.length;
    const map = new Map();
    for (const num of nums) {
        map.set(num, (map.get(num) ?? 0) + 1);
    }

    // 从最长前缀开始逆序枚举，首个合法前缀即为最优解
    for (let i = n - 1; i > 0; i--) {
        for (const k of map.keys()) {
            // 尝试删除一个键 k，校验剩余非零频次是否完全一致
            map.set(k, map.get(k) - 1);
            let num = 0;
            for (const v of map.values()) {
                if (v !== 0) {
                    num = v;
                    break;
                }
            }
            let isOk = true;
            let sum = 1;
            for (const v of map.values()) {
                if (v !== 0 && v !== num) {
                    isOk = false;
                    break;
                }
                sum += v;
            }
            if (isOk) {
                return sum;
            }
            map.set(k, map.get(k) + 1);
        }
        // 当前前缀不合法，移除末尾元素 nums[i] 缩短前缀
        map.set(nums[i], map.get(nums[i]) - 1);
    }
    return 1;
}
