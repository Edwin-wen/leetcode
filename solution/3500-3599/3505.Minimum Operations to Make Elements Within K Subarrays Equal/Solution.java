// clang-format off
// ============================================================================
// 3505. 使 K 个子数组内元素相等的最少操作数 - 方法一：有序集合（对顶结构） + 动态规划
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 x 和 k。你可以执行以下操作任意次（包括零次）：
//
// - 将 nums 中的任意一个元素加 1 或减 1。
//
// 返回为了使 nums 中 至少 包含 k 个长度 恰好 为 x 的不重叠子数组（每个子数组中的所有元素都相等）所需要的 最少 操作数。
//
// 子数组 是数组中连续、非空的一段元素。
//
// 示例 1：
//
// 输入： nums = [5,-2,1,3,7,3,6,4,-1], x = 3, k = 2
//
// 输出： 8
//
// 解释：
//
// - 进行 3 次操作，将 nums[1] 加 3；进行 2 次操作，将 nums[3] 减 2。得到的数组为 [5, 1, 1, 1, 7, 3, 6, 4, -1]。
//
// - 进行 1 次操作，将 nums[5] 加 1；进行 2 次操作，将 nums[6] 减 2。得到的数组为 [5, 1, 1, 1, 7, 4, 4, 4, -1]。
//
// - 现在，子数组 [1, 1, 1]（下标 1 到 3）和 [4, 4, 4]（下标 5 到 7）中的所有元素都相等。总共进行了 8 次操作，因此输出为 8。
//
// 示例 2：
//
// 输入： nums = [9,-2,-2,-2,1,5], x = 2, k = 2
//
// 输出： 3
//
// 解释：
//
// - 进行 3 次操作，将 nums[4] 减 3。得到的数组为 [9, -2, -2, -2, -2, 5]。
//
// - 现在，子数组 [-2, -2]（下标 1 到 2）和 [-2, -2]（下标 3 到 4）中的所有元素都相等。总共进行了 3 次操作，因此输出为 3。
//
// 提示：
//
// - 2 <= nums.length <= 10^5
//
// - -10^6 <= nums[i] <= 10^6
//
// - 2 <= x <= nums.length
//
// - 1 <= k <= 15
//
// - 2 <= k * x <= nums.length
//
// 【算法思路】
// 将长度为 x 的子数组变为所有元素相等，最少操作数是将所有元素变为该子数组的中位数 mid，代价为 |l| * mid - s1 + s2 - |r| * mid。
// 设计 MedianCost 数据结构，用两个有序多重集合 l（较小一半，元素和 s1）与 r（较大一半，元素和 s2）维护大小为 x 的滑动窗口，始终保持 0 <= |l| - |r| <= 1，使 l 的最大值即为中位数，从而 O(log x) 增删元素、O(1) 查询当前窗口代价 w。
// 随后用动态规划求解选 k 个不重叠长度为 x 子数组的最小总代价：f[i][j] 表示前 i 个元素选出 j 个子数组的最小操作数，转移为 f[i][j] = min(f[i-1][j], f[i-x][j-1] + w)，最终返回 f[n][k]。
// 【图示推演】
// 以 nums = [5, -2, 1, 3, 7, 3, 6, 4, -1], x = 3, k = 2 为例：
//   滑动窗口求各长度为 3 子数组变为中位数的最小代价 w：
//     [5,-2,1]  mid=1 -> w=7;   [-2,1,3] mid=1 -> w=5
//     [1,3,7]   mid=3 -> w=6;   [3,7,3]  mid=3 -> w=4
//     [7,3,6]   mid=6 -> w=4;   [3,6,4]  mid=4 -> w=3
//   DP 选 2 个不重叠窗口：选 [-2,1,3](w=5) 与 [3,6,4](w=3) -> 总代价 5 + 3 = 8。
// 【复杂度分析】
// 时间复杂度：O(n * (log x + k))，其中 n 为数组长度，滑动窗口维护耗时 O(n log x)，DP 转移耗时 O(n * k)。
// 空间复杂度：O(n * k + x)，用于存储 DP 表 f 与滑动窗口有序集合。
// ============================================================================
// clang-format on

class MedianCost {
    TreeMap<Integer, Integer> l = new TreeMap<>();
    TreeMap<Integer, Integer> r = new TreeMap<>();
    int n1 = 0, n2 = 0;
    long s1 = 0, s2 = 0;

    void addTo(TreeMap<Integer, Integer> tree, int x) {
        tree.merge(x, 1, Integer::sum);
    }

    void removeFrom(TreeMap<Integer, Integer> tree, int x) {
        int cnt = tree.get(x);
        if (cnt == 1) {
            tree.remove(x);
        } else {
            tree.put(x, cnt - 1);
        }
    }

    // 利用两个 TreeMap 维护窗口较小半与较大半并平衡大小
    void adjust() {
        while (n1 - n2 > 1) {
            int x = l.lastKey();
            removeFrom(l, x);
            n1--;
            s1 -= x;
            addTo(r, x);
            n2++;
            s2 += x;
        }
        while (n2 > n1) {
            int x = r.firstKey();
            removeFrom(r, x);
            n2--;
            s2 -= x;
            addTo(l, x);
            n1++;
            s1 += x;
        }
    }

    void add(int x) {
        addTo(r, x);
        n2++;
        s2 += x;

        int y = r.firstKey();
        removeFrom(r, y);
        n2--;
        s2 -= y;
        addTo(l, y);
        n1++;
        s1 += y;

        adjust();
    }

    void remove(int x) {
        if (l.containsKey(x)) {
            removeFrom(l, x);
            n1--;
            s1 -= x;
        } else {
            removeFrom(r, x);
            n2--;
            s2 -= x;
        }
        adjust();
    }

    long query() {
        long mid = l.lastKey();
        // 根据中位数 mid 与左右元素和 s1、s2 O(1) 求出窗口最小代价
        return n1 * mid - s1 + s2 - n2 * mid;
    }
}

class Solution {
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        long INF = Long.MAX_VALUE / 4;
        long[][] f = new long[n + 1][k + 1];
        for (long[] row : f) {
            Arrays.fill(row, INF);
        }
        f[0][0] = 0;

        MedianCost mc = new MedianCost();
        for (int i = 1; i <= n; i++) {
            mc.add(nums[i - 1]);
            long w = mc.query();

            for (int j = 0; j <= k; j++) {
                f[i][j] = f[i - 1][j];
                if (j > 0 && i >= x) {
                    // 动态规划选择第 j 个不重叠的长度为 x 的子数组
                    f[i][j] = Math.min(f[i][j], f[i - x][j - 1] + w);
                }
            }

            if (i >= x) {
                mc.remove(nums[i - x]);
            }
        }
        return f[n][k];
    }
}