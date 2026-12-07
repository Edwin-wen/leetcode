// clang-format off
// ============================================================================
// 2818. 操作使得分最大 - 方法一：单调栈 + 排序贪心
//
// 【题目描述】
// 给你一个长度为 n 的正整数数组 nums 和一个整数 k 。
//
// 一开始，你的分数为 1 。你可以进行以下操作至多 k 次，目标是使你的分数最大：
//
// - 选择一个之前没有选过的 非空 子数组 nums[l, ..., r] 。
//
// - 从 nums[l, ..., r] 里面选择一个 质数分数 最高的元素 x 。如果多个元素质数分数相同且最高，选择下标最小的一个。
//
// - 将你的分数乘以 x 。
//
// nums[l, ..., r] 表示 nums 中起始下标为 l ，结束下标为 r 的子数组，两个端点都包含。
//
// 一个整数的 质数分数 等于 x 不同质因子的数目。比方说， 300 的质数分数为 3 ，因为 300 = 2 * 2 * 3 * 5 * 5 。
//
// 请你返回进行至多 k 次操作后，可以得到的 最大分数 。
//
// 由于答案可能很大，请你将结果对 10^9 + 7 取余后返回。
//
// 示例 1：
//
// 输入：nums = [8,3,9,3,8], k = 2
// 输出：81
// 解释：进行以下操作可以得到分数 81 ：
// - 选择子数组 nums[2, ..., 2] 。nums[2] 是子数组中唯一的元素。所以我们将分数乘以 nums[2] ，分数变为 1 * 9 = 9 。
// - 选择子数组 nums[2, ..., 3] 。nums[2] 和 nums[3] 质数分数都为 1 ，但是 nums[2] 下标更小。所以我们将分数乘以 nums[2] ，分数变为 9 * 9 = 81 。
// 81 是可以得到的最高得分。
//
// 示例 2：
//
// 输入：nums = [19,12,14,6,10,18], k = 3
// 输出：4788
// 解释：进行以下操作可以得到分数 4788 ：
// - 选择子数组 nums[0, ..., 0] 。nums[0] 是子数组中唯一的元素。所以我们将分数乘以 nums[0] ，分数变为 1 * 19 = 19 。
// - 选择子数组 nums[5, ..., 5] 。nums[5] 是子数组中唯一的元素。所以我们将分数乘以 nums[5] ，分数变为 19 * 18 = 342 。
// - 选择子数组 nums[2, ..., 3] 。nums[2] 和 nums[3] 质数分数都为 2，但是 nums[2] 下标更小。所以我们将分数乘以 nums[2] ，分数变为 342 * 14 = 4788 。
// 4788 是可以得到的最高的分。
//
// 提示：
//
// - 1 <= nums.length == n <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 1 <= k <= min(n * (n + 1) / 2, 10^9)
//
// 【算法思路】
// 先通过试除法计算每个元素的质数分数（不同质因子的个数）。
// 使用单调栈求出每个位置 i 左侧第一个质数分数 >= f[i] 的位置 left[i]，以及右侧第一个质数分数 > f[i] 的位置 right[i]（保证质数分数相同时取最左下标）。
// 则 nums[i] 可作为最高质数分数被选中的子数组共有 cnt = (i - left[i]) * (right[i] - i) 个。将元素按数值降序排列，贪心地用快速幂累乘 nums[i]^min(cnt, k) 直至用完 k 次操作。
//
// 【图示推演】
// nums = [8, 3, 9, 3, 8], k = 2
// 质数分数均为 1 (8=2^3, 3=3, 9=3^2)
// 按数值降序首项为 nums[2] = 9: left[2]=1, right[2]=5 -> cnt = (2-1)*(5-2) = 3 >= k(2)
// 直接取 9^2 = 81 用尽 k=2 次操作，返回 81
//
// 【复杂度分析】
// 时间复杂度 O(n * sqrt(M) + n log n)，空间复杂度 O(n)，其中 n 为数组长度，M 为数组最大值。
// ============================================================================
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;

    public int maximumScore(List<Integer> nums, int k) {
        int n = nums.size();
        int[][] arr = new int[n][0];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {i, primeFactors(nums.get(i)), nums.get(i)};
        }
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int[] e : arr) {
            int i = e[0], f = e[1];
            // 单调栈寻找左侧第一个质数分数大于等于当前元素的位置
            while (!stk.isEmpty() && arr[stk.peek()][1] < f) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            int f = arr[i][1];
            // 单调栈寻找右侧第一个质数分数严格大于当前元素的位置
            while (!stk.isEmpty() && arr[stk.peek()][1] <= f) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                right[i] = stk.peek();
            }
            stk.push(i);
        }
        // 按元素数值降序排序，优先使用数值更大的元素贡献乘积
        Arrays.sort(arr, (a, b) -> b[2] - a[2]);
        long ans = 1;
        for (int[] e : arr) {
            int i = e[0], x = e[2];
            int l = left[i], r = right[i];
            // 计算 nums[i] 可主导的子数组总数 cnt，并用快速幂累乘
            long cnt = (long) (i - l) * (r - i);
            if (cnt <= k) {
                ans = ans * qpow(x, cnt) % mod;
                k -= cnt;
            } else {
                ans = ans * qpow(x, k) % mod;
                break;
            }
        }
        return (int) ans;
    }

    private int primeFactors(int n) {
        int i = 2;
        Set<Integer> ans = new HashSet<>();
        while (i <= n / i) {
            while (n % i == 0) {
                ans.add(i);
                n /= i;
            }
            ++i;
        }
        if (n > 1) {
            ans.add(n);
        }
        return ans.size();
    }

    private int qpow(long a, long n) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return (int) ans;
    }
}