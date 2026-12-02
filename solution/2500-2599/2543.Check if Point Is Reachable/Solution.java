// clang-format off
// ============================================================================
// 2543. 判断一个点是否可以到达 - 方法一：数论（最大公约数）
// 【算法思路】
// 分析四种移动对 gcd(x, y) 的影响：(x, y - x) 和 (x - y, y) 不改变 gcd(x, y)；(2x, y) 和 (x, 2y) 至多使 gcd(x, y) 乘以 2。因为起点 (1, 1) 的 gcd 为 1，所以任何可达终点的 gcd(targetX, targetY) 必为 2 的幂。
// 反之，若 gcd(targetX, targetY) = 2^k，从终点逆向操作：不断将偶数坐标除以 2 直到两坐标均为奇数，若此时 x != y（不妨设 x > y），则 (x + y) / 2 < x，可通过逆操作 (x, y) -> (x + y, y) -> ((x + y) / 2, y) 严格缩小坐标，最终必收敛到 (1, 1)。因此只需用位运算 (x & (x - 1)) == 0 判断 gcd 是否为 2 的幂。
// 【图示推演】
// 示例 1：targetX=6, targetY=9 -> gcd(6, 9) = 3 -> 3 & 2 = 2 != 0 -> false。
// 示例 2：targetX=4, targetY=7 -> gcd(4, 7) = 1 -> 1 & 0 = 0      -> true。
// 逆向验证 (4,7): (4,7) -> (2,7) -> (1,7) -> (1,8) -> (1,4) -> (1,2) -> (1,1) 可达。
// 【复杂度分析】
// 时间复杂度：O(log(min(targetX, targetY)))，欧几里得算法求最大公约数；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isReachable(int targetX, int targetY) {
        // 求目标坐标的最大公约数
        int x = gcd(targetX, targetY);
        // 判断最大公约数是否为 2 的幂
        return (x & (x - 1)) == 0;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}