// clang-format off
// ============================================================================
// 2753. 计算一个环形街道上的房屋数量 II - 方法一：脑筋急转弯
// 【算法思路】
// 1. 题目保证至少有一扇门开着，先向右移动直到停在一扇开着的门前，将其作为不关闭的起点标记。
// 2. 从起点出发向右走 k 步（k >= n）：每遇到一扇开着的门，记录当前步数 i 并将其关闭。
// 3. 走完一圈回到起点时起点仍开着，此时会被关闭并更新 ans = n；之后环上所有门均已关闭，因此最终 ans 即为房屋总数 n。
// 【图示推演】
// 例: street = [1, 0, 1, 1, 0] (n=5), k=5
// 起点在位置 0 (开着，保持开启)
// i=1 -> pos=1(关); i=2 -> pos=2(开->关, ans=2); i=3 -> pos=3(开->关, ans=3)
// i=4 -> pos=4(关); i=5 -> pos=0(开->关, ans=5) -> 最终返回 5
// 【复杂度分析】
// 时间复杂度：O(k)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

/**
 * Definition for a street.
 * class Street {
 *     public Street(int[] doors);
 *     public void closeDoor();
 *     public boolean isDoorOpen();
 *     public void moveRight();
 * }
 */
class Solution {
    public int houseCount(Street street, int k) {
        // 先向右找到一扇开着的门作为起点标记（暂不关闭）
        while (!street.isDoorOpen()) {
            street.moveRight();
        }
        int ans = 0;
        // 从起点向右走 k 步，确保至少完整绕环一圈
        for (int i = 1; i <= k; ++i) {
            street.moveRight();
            // 遇到开着的门则更新最新步数并关门，最后一次必是回到起点
            if (street.isDoorOpen()) {
                ans = i;
                street.closeDoor();
            }
        }
        return ans;
    }
}