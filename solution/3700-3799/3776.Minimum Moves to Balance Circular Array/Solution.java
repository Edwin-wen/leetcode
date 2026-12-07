// clang-format off
// ============================================================================
// 3776. 使循环数组余额非负的最少移动次数 - 方法一：模拟
// 【算法思路】
// 先计算环形数组总和，若总和小于 0 则不可能使所有人余额非负，直接返回 -1；若最小值已非负，则无需移动，返回 0。
// 由于初始至多只有一个负余额位置 idx，将其缺口记为 need = -balance[idx]。
// 为使总移动次数最少，按环形距离 j = 1, 2, ... 由近及远依次从左右两侧对称位置取用正余额填补缺口，每次转移 c 单位的代价为 c * j。
// 【图示推演】
// 以 balance = [1, 2, -5, 2] 为例，总和 = 0 >= 0：
// 负余额下标 idx = 2，缺口 need = 5
// j = 1: 左邻 balance[1] = 2 -> 取 2，need = 3，ans += 2*1 = 2
//        右邻 balance[3] = 2 -> 取 2，need = 1，ans += 2*1 = 4
// j = 2: 左距2 balance[0] = 1 -> 取 1，need = 0，ans += 1*2 = 6
// 最终最少移动次数为 6
// 【复杂度分析】
// 时间复杂度：O(n)，遍历求和、找最小值及按距离扩展均只需线性时间。
// 空间复杂度：O(1)，仅使用常数个额外变量。
// ============================================================================
// clang-format on

class Solution {
    public long minMoves(int[] balance) {
        long sum = 0;
        for (int b : balance) {
            sum += b;
        }
        // 总余额小于 0 则无解，返回 -1
        if (sum < 0) {
            return -1;
        }

        int n = balance.length;
        int mn = balance[0];
        int idx = 0;
        // 查找最小余额及其所在下标 idx
        for (int i = 1; i < n; i++) {
            if (balance[i] < mn) {
                mn = balance[i];
                idx = i;
            }
        }

        if (mn >= 0) {
            return 0;
        }

        int need = -mn;
        long ans = 0;

        // 按距离 j 从近到远向两侧借调余额填补缺口
        for (int j = 1; j < n; j++) {
            int a = balance[(idx - j + n) % n];
            int b = balance[(idx + j) % n];

            // 从左侧取出不超过剩余缺口的余额并累加移动步数
            int c1 = Math.min(a, need);
            need -= c1;
            ans += (long) c1 * j;

            int c2 = Math.min(b, need);
            need -= c2;
            ans += (long) c2 * j;
        }

        return ans;
    }
}
