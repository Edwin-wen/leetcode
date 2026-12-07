// ============================================================================
// 698. 划分为k个相等的子集 - 方法二：状态压缩 + 记忆化搜索
//
// 【题目描述】
// 给定一个整数数组 nums 和一个正整数 k，找出是否有可能把这个数组分成 k 个非空子集，其总和都相等。
//
// 示例 1：
//
// 输入： nums = [4, 3, 2, 3, 5, 2, 1], k = 4
// 输出： True
// 说明： 有可能将其分成 4 个子集（5），（1,4），（2,3），（2,3）等于总和。
//
// 示例 2:
//
// 输入: nums = [1,2,3,4], k = 3
// 输出: false
//
// 提示：
//
// - 1 <= k <= len(nums) <= 16
//
// - 0 < nums[i] < 10000
//
// - 每个元素的频率在 [1,4] 范围内
//
// 【算法思路】
// 由于 n <= 16，可用一个 n 位二进制掩码 state 表示哪些元素已经被选入子集（第 i 位为 1 表示已选），并用 t 记录当前正在凑的子集已累积的和。
// 注意由于总和是 s 的整数倍，只要确定了已选集合 state，当前桶的已装余量 t 实际上也唯一确定（t = sum(state) % s），因此仅按 state 进行记忆化 f[state] 即可避免重复搜索同一已选集合。
// 先将 nums 升序排序，递归时遍历未选元素 nums[i]：一旦 t + nums[i] > s，因数组升序后续元素更大，直接 break 剪枝；当 t + nums[i] == s 时，利用 (t + nums[i]) % s 自动归零开启下一个子集。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 3, 3, 4, 5], k = 4, s = 5
// dfs(state=0000000, t=0):
//   选 nums[0]=1 -> dfs(0000001, t=1)
//     选 nums[5]=4 -> (1+4)%5=0 -> dfs(0100001, t=0)（第 1 桶凑齐）
//   ... 依次凑满所有 4 桶直达 state = 1111111，记忆化记录 f[state]=1 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，状态数最多 2^n，每个状态至多枚举 n 个元素转移。
// - 空间复杂度：O(2^n)，记忆化数组或缓存占用 2^n 空间，递归栈深 O(n)。
// ============================================================================

function canPartitionKSubsets(nums: number[], k: number): boolean {
    let s = nums.reduce((a, b) => a + b, 0);
    if (s % k !== 0) {
        return false;
    }
    s = Math.floor(s / k);
    nums.sort((a, b) => a - b);
    const n = nums.length;
    const mask = (1 << n) - 1;
    const f = Array(1 << n).fill(0);

    const dfs = (state: number, t: number): boolean => {
        if (state === mask) {
            return true;
        }
        // 查表 f[state] 避免重复计算相同子集状态
        if (f[state] !== 0) {
            return f[state] === 1;
        }
        for (let i = 0; i < n; ++i) {
            if ((state >> i) & 1) {
                continue;
            }
            // 升序条件下当前元素放不下则直接结束循环
            if (t + nums[i] > s) {
                break;
            }
            // 更新已选掩码并对目标和 s 取模，满桶时自动归零
            if (dfs(state | (1 << i), (t + nums[i]) % s)) {
                f[state] = 1;
                return true;
            }
        }
        // 记录当前状态不可达
        f[state] = -1;
        return false;
    };

    return dfs(0, 0);
}
