// ============================================================================
// 4. 寻找两个正序数组的中位数 - 方法一：分治
//
// 【算法思路】
// 将求两个有序数组的中位数转化为求两数组合并后的第 k 小元素（1-based）：总长度为 m + n 时，中位数即为第 floor((m+n+1)/2) 小与第 floor((m+n+2)/2) 小元素的平均值，奇偶长度可统一处理。
// 定义递归函数 f(i, j, k) 在 nums1[i..] 与 nums2[j..] 中找第 k 小元素。每次取步长 p = floor(k/2)，比较 nums1[i+p-1] 与 nums2[j+p-1]（若某侧长度不足则视作正无穷大）。
// 较小一侧的前 p 个元素最多只有 (p-1)+(p-1) < k-1 个比它更小的数，绝不可能是第 k 小，因此可安全舍弃该侧前 p 个元素并递归求解 k - p 小，直至某一侧耗尽或 k == 1。
//
// 【图示推演】
// 示例：nums1 = [1, 3], nums2 = [2], m=2, n=1 -> 找第 (3+1)/2 = 2 小与第 (3+2)/2 = 2 小
// f(0, 0, 2): p=1, x = nums1[0]=1, y = nums2[0]=2
// x < y -> 排除 nums1[0]=1 -> 递归 f(1, 0, 1)
// f(1, 0, 1): k==1 -> min(nums1[1]=3, nums2[0]=2) = 2 -> 中位数 = 2.0
//
// 【复杂度分析】
// - 时间复杂度：O(log(m + n))，每次递归都将 k 折半排除，递归深度为 O(log(m + n))。
// - 空间复杂度：O(log(m + n))，由递归调用栈深度决定。
// ============================================================================

class Solution {
    /**
     * @param int[] $nums1
     * @param int[] $nums2
     * @return float
     */

    function findMedianSortedArrays($nums1, $nums2) {
        $m = count($nums1);
        $n = count($nums2);
        // 分别求第 floor((m+n+1)/2) 与 floor((m+n+2)/2) 小并取均值
        $a = $this->f($nums1, $nums2, $m, $n, 0, 0, intdiv($m + $n + 1, 2));
        $b = $this->f($nums1, $nums2, $m, $n, 0, 0, intdiv($m + $n + 2, 2));
        return ($a + $b) / 2;
    }

    private function f($nums1, $nums2, $m, $n, $i, $j, $k) {
        // 递归基：任一区间耗尽或 k == 1 时直接返回目标值
        if ($i >= $m) {
            return $nums2[$j + $k - 1];
        }
        if ($j >= $n) {
            return $nums1[$i + $k - 1];
        }
        if ($k == 1) {
            return min($nums1[$i], $nums2[$j]);
        }
        // 每轮尝试排除 p = intdiv(k, 2) 个元素，越界侧赋哨兵大值
        $p = intdiv($k, 2);
        $x = $i + $p - 1 < $m ? $nums1[$i + $p - 1] : 1 << 30;
        $y = $j + $p - 1 < $n ? $nums2[$j + $p - 1] : 1 << 30;
        // 比较第 p 个元素，丢弃较小侧前缀并查找第 k - p 小
        return $x < $y
            ? $this->f($nums1, $nums2, $m, $n, $i + $p, $j, $k - $p)
            : $this->f($nums1, $nums2, $m, $n, $i, $j + $p, $k - $p);
    }
}
