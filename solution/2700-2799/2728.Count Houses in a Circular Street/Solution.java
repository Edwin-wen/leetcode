// clang-format off
// ============================================================================
// 2728. 计算一个环形街道上的房屋数量 - 方法一：全开标记 + 计数
//
// 【算法思路】
// 已知环形街道的房屋总数 n <= k，但各房屋初始门开闭状态未知，无法直接区分起点。
// 先朝同一方向（向左）连续走 k 步并将沿途每扇门打开，确保环上所有门都处于打开状态；再继续向左走，每遇到开着的门就关闭它并计数加一，直到再次遇到已关闭的门即走完一整圈。
//
// 【图示推演】
// 以 street = [0, 0, 0, 0] (n = 4), k = 10 为例：
//   阶段一（左移 k=10 步并开门）: 所有 4 扇门均变为 [1, 1, 1, 1]
//   阶段二（遇开门则关门并计数）:
//     第1..4步均见门开 -> 依次关门, ans = 1 -> 2 -> 3 -> 4
//     第5步回到起点见门已关 -> 循环结束，返回 ans = 4
//
// 【复杂度分析】
// 时间复杂度：O(k + n) = O(k)，其中 k 为房屋数量上界。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================
// clang-format on

/**
 * Definition for a street.
 * class Street {
 *     public Street(int[] doors);
 *     public void openDoor();
 *     public void closeDoor();
 *     public boolean isDoorOpen();
 *     public void moveRight();
 *     public void moveLeft();
 * }
 */
class Solution {
    public int houseCount(Street street, int k) {
        // 先连续左移 k 步并打开所有门，确保整圈门全开
        while (k-- > 0) {
            street.openDoor();
            street.moveLeft();
        }
        int ans = 0;
        // 再次左移，遇到开着的门就关闭并累加房屋数
        while (street.isDoorOpen()) {
            ++ans;
            street.closeDoor();
            street.moveLeft();
        }
        // 再次遇到已关闭的门说明刚好走完一圈，返回总数
        return ans;
    }
}