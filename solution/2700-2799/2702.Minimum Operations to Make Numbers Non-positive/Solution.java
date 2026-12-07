// clang-format off
// ============================================================================
// 2702. 使数字变为非正数的最小操作次数 - 方法一：二分答案 + 贪心校验
//
// 【算法思路】
// 操作次数 t 具有单调性：若 t 次操作能使所有元素变为非正数，则超过 t 次也必然可以，因此可在 [0, max(nums)] 上二分最小操作次数 t。
// 校验给定 t 是否可行时，可视为每个元素先统一减去 t*y，每次选定某下标 i 则使其额外再减去 (x - y)；因此对所有 v > t*y 的元素，至少需要 ceil((v - t*y) / (x - y)) 次额外打击，只需判断总额外打击次数 cnt <= t 即可。
//
// 【图示推演】
// 示例：nums = [3, 4, 1, 7, 6], x = 4, y = 2, x - y = 2
// 1. check(t=2): 全局减 t*y=4 后剩余正数为 7-4=3(需2次), 6-4=2(需1次) -> cnt = 3 > 2（不可行）
// 2. check(t=3): 全局减 t*y=6 后剩余正数为 7-6=1(需1次) -> cnt = 1 <= 3（可行）
// 3. 二分收敛到最小可行操作次数 l = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，n 为数组长度，M = max(nums) 为二分上界。
// - 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int x;
    private int y;

    public int minOperations(int[] nums, int x, int y) {
        this.nums = nums;
        this.x = x;
        this.y = y;
        int l = 0, r = 0;
        for (int v : nums) {
            r = Math.max(r, v);
        }
        while (l < r) {
            // 二分答案区间 [l, r]，使用无符号右移防溢出
            int mid = (l + r) >>> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(int t) {
        long cnt = 0;
        for (int v : nums) {
            if (v > (long) t * y) {
                // 用 long 防 t*y 溢出，累加每个超出 t*y 的元素所需的额外操作次数
                cnt += (v - (long) t * y + x - y - 1) / (x - y);
            }
        }
        // 总额外操作数不超过 t 则说明 t 次操作足够
        return cnt <= t;
    }
}