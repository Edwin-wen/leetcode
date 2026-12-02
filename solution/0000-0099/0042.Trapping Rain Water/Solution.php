// ============================================================================
// 42. 接雨水 - 方法二：双指针
//
// 【算法思路】
// 若使用前后缀数组需要 O(n) 额外空间；观察到位置 i 的接水量只取决于 min(leftMax, rightMax)，可用双指针从两端相向逼近。
// 当 height[left] < height[right] 时，右端已有高于左侧的柱子兜底，左侧实际的瓶颈必然是 leftMax（因真正的 rightMax >= height[right] > height[left]），因此可直接结算 left 并右移；反之亦然。
//
// 【图示推演】
// 以 height = [4, 2, 0, 3, 2, 5] 为例：
// 初始 left=0(4), right=5(5), leftMax=0, rightMax=0：
// h[0]=4 < h[5]=5 -> leftMax=4, ans+=0, left->1
// h[1]=2 < h[5]=5 -> ans+=4-2=2, left->2；h[2]=0 -> ans+=4-0=4, left->3
// h[3]=3 -> ans+=4-3=1, left->4；h[4]=2 -> ans+=4-2=2, left->5 结束，总和=9
//
// 【复杂度分析】
// 时间复杂度 O(n)：左右指针相向移动，每个位置最多访问一次。
// 空间复杂度 O(1)：仅使用常数个指针与最值变量。
// ============================================================================

class Solution {
    /**
     * @param integer[] $height
     * @return integer
     */

    function trap($height) {
        $n = count($height);

        if ($n == 0) {
            return 0;
        }

        $left = 0;
        $right = $n - 1;
        $leftMax = 0;
        $rightMax = 0;
        $ans = 0;

        // 双指针相向移动，每次优先结算柱高较小一侧以确保水位上界确定
        while ($left < $right) {
            // 左侧柱更矮时，右侧存在更高的 height[right]，故左侧短板必为 leftMax
            if ($height[$left] < $height[$right]) {
                if ($height[$left] > $leftMax) {
                    $leftMax = $height[$left];
                } else {
                    // 当前柱低于 leftMax，差值即为该位置可接的雨水量
                    $ans += $leftMax - $height[$left];
                }
                $left++;
            } else {
                if ($height[$right] > $rightMax) {
                    $rightMax = $height[$right];
                } else {
                    // 对称地，右侧更矮或相等时由 rightMax 决定当前右侧位置的水位上限
                    $ans += $rightMax - $height[$right];
                }
                $right--;
            }
        }
        return $ans;
    }
}
