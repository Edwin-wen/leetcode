// clang-format off
// ============================================================================
// 3587. 最小相邻交换至奇偶交替 - 方法一：分类讨论 + 贪心
//
// 【算法思路】
// 合法的奇偶交替排列中，偶数与奇数的数量之差不能超过 1，否则直接返回 -1。
// 将原数组中偶数和奇数的下标分别按升序收集到 pos[0] 和 pos[1] 中。
// 若以奇偶性 k 开头，则 pos[k] 中的第 m 个元素贪心移动到目标偶数位置 2*m，同奇偶元素相对顺序不变，所需最少相邻交换次数等于各下标差的绝对值之和；若两类数量相等，则分别计算以 0、1 开头并取较小值。
//
// 【图示推演】
// 以 nums = [2, 4, 6, 5, 7] 为例：
// pos[0] = [0, 1, 2] (3 个偶数), pos[1] = [3, 4] (2 个奇数)
// 偶数更多，必须以偶数开头，目标偶数位为 [0, 2, 4]
// 交换次数 = |0-0| + |1-2| + |2-4| = 0 + 1 + 2 = 3
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] pos = new List[2];
    private int[] nums;

    public int minSwaps(int[] nums) {
        this.nums = nums;
        Arrays.setAll(pos, k -> new ArrayList<>());
        for (int i = 0; i < nums.length; ++i) {
            // 按元素奇偶性分别记录其原始下标
            pos[nums[i] & 1].add(i);
        }
        // 若偶数与奇数个数之差超过 1，则无法排成奇偶交替
        if (Math.abs(pos[0].size() - pos[1].size()) > 1) {
            return -1;
        }
        if (pos[0].size() > pos[1].size()) {
            return calc(0);
        }
        if (pos[0].size() < pos[1].size()) {
            return calc(1);
        }
        // 奇偶个数相等时，分别尝试以偶数或奇数开头并取较小值
        return Math.min(calc(0), calc(1));
    }

    private int calc(int k) {
        int res = 0;
        for (int i = 0; i < nums.length; i += 2) {
            // 将奇偶性为 k 的元素依次对齐到偶数位 0, 2, 4, ...，累加移动步数
            res += Math.abs(pos[k].get(i / 2) - i);
        }
        return res;
    }
}