// ============================================================================
// 4032. 至多 K 个不同质因数集合的最长子数组 - 方法一：预处理 + 滑动窗口
// 【算法思路】
// 利用埃氏筛思想预先求出 [2, 10^5] 内每个数的不同质因数列表 primes[x]：若 primes[i] 为空则 i 为质数，将 i 加入其所有倍数的列表。
// 使用滑动窗口维护子数组 [l, r]，哈希表 cnt 记录窗口内各质因数的出现次数；右端点扩展时加入 nums[r] 的质因数。
// 当窗口内不同质因数个数 len(cnt) > k 时收缩左端点 l 并移除 nums[l] 的质因数，每次合法时用 r - l + 1 更新最长长度。
// 【图示推演】
// 示例 nums = [7, 6, 10, 12, 11], k = 3：
//   r=0 (7:{7})  -> cnt={7:1}, 合法 len=1
//   r=1 (6:{2,3}) -> cnt={7:1,2:1,3:1}, 合法 len=2
//   r=2 (10:{2,5}) -> 不同质因数 4 > 3，收缩 l=0 移除 7 -> cnt={2:2,3:1,5:1}, len=2
//   r=3 (12:{2,3}) -> cnt={2:3,3:2,5:1}, 合法 len=3 (子数组 [6,10,12])
//   r=4 (11:{11}) -> 收缩至 [12,11] len=2，最终答案 3
// 【复杂度分析】
// 时间复杂度：O(M log log M + n log M)，其中 M = 10^5 为值域上限，每个数至多有 O(log M) 个不同质因数。
// 空间复杂度：O(M log log M)，用于存储预处理质因数表。
// ============================================================================

const MX = 100001;

const primes: number[][] = Array.from({ length: MX }, () => []);

// 模块加载时筛法预处理 [2, MX) 内各数的质因数列表
for (let i = 2; i < MX; i++) {
    if (primes[i].length === 0) {
        for (let j = i; j < MX; j += i) {
            primes[j].push(i);
        }
    }
}

function longestSubarray(nums: number[], k: number): number {
    const cnt = new Map<number, number>();

    let ans = 0;
    let l = 0;

    for (let r = 0; r < nums.length; r++) {
        for (const p of primes[nums[r]]) {
            cnt.set(p, (cnt.get(p) ?? 0) + 1);
        }

        // 窗口内不同质因数个数超过 k 时右移左指针收缩
        while (cnt.size > k) {
            for (const p of primes[nums[l]]) {
                cnt.set(p, cnt.get(p)! - 1);

                if (cnt.get(p) === 0) {
                    cnt.delete(p);
                }
            }
            l++;
        }

        // 更新满足条件的最长子数组长度
        ans = Math.max(ans, r - l + 1);
    }

    return ans;
}
