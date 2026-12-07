// clang-format off
// ============================================================================
// 2035. 将数组分成两个数组并最小化数组和的差 - 方法一：折半搜索 + 排序二分
//
// 【题目描述】
// 给你一个长度为 2 * n 的整数数组。你需要将 nums 分成 两个 长度为 n 的数组，分别求出两个数组的和，并 最小化 两个数组和之 差的绝对值 。nums 中每个元素都需要放入两个数组之一。
//
// 请你返回 最小 的数组和之差。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [3,9,7,3]
// 输出：2
// 解释：最优分组方案是分成 [3,9] 和 [7,3] 。
// 数组和之差的绝对值为 abs((3 + 9) - (7 + 3)) = 2 。
//
// 示例 2：
//
// 输入：nums = [-36,36]
// 输出：72
// 解释：最优分组方案是分成 [-36] 和 [36] 。
// 数组和之差的绝对值为 abs((-36) - (36)) = 72 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：nums = [2,-1,0,4,-2,-9]
// 输出：0
// 解释：最优分组方案是分成 [2,4,-9] 和 [-1,0,-2] 。
// 数组和之差的绝对值为 abs((2 + 4 + -9) - (-1 + 0 + -2)) = 0 。
//
// 提示：
//
// - 1 <= n <= 15
//
// - nums.length == 2 * n
//
// - -10^7 <= nums[i] <= 10^7
//
// 【算法思路】
// 数组长度 2n <= 30，直接枚举 C(30, 15) 过高；将其均分为左右两半，每半长度 n <= 15，可分别用 2^n 二进制枚举所有子集。
// 对每一半，按选入第一个数组的元素个数 cnt 分组，记录「选入第一个数组的和 减去 选入第二个数组的和」的差值 s，分别存入 f[cnt] 与 g[cnt]。
// 若左半选 i 个，则右半必须选 n - i 个，总差值为 a + b；将 g[n - i] 排序后，对每个 a in f[i] 二分查找最接近 -a 的元素，用 |a + b| 更新最小绝对差。
//
// 【图示推演】
// 以 nums = [3, 9, 7, 3] (n = 2) 为例，左半 [3, 9]，右半 [7, 3]：
//   f[1] = {-6, 6} (选3减9=-6, 选9减3=6)
//   g[1] = {-4, 4} (选3减7=-4, 选7减3=4)
//   对 a=6 in f[1] 二分找 -6，最近为 -4 -> |6 + (-4)| = 2 ==> 最小差为 2
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，其中 2n 为数组长度，折半枚举与排序二分均为 O(n * 2^n)。
// 空间复杂度：O(2^n)。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDifference(int[] nums) {
        int n = nums.length >> 1;
        Map<Integer, Set<Integer>> f = new HashMap<>();
        Map<Integer, Set<Integer>> g = new HashMap<>();
        // 折半枚举左右两半子集，按选入个数用 Set 去重记录差值
        for (int i = 0; i < (1 << n); ++i) {
            int s = 0, cnt = 0;
            int s1 = 0, cnt1 = 0;
            for (int j = 0; j < n; ++j) {
                if ((i & (1 << j)) != 0) {
                    s += nums[j];
                    ++cnt;
                    s1 += nums[n + j];
                    ++cnt1;
                } else {
                    s -= nums[j];
                    s1 -= nums[n + j];
                }
            }
            f.computeIfAbsent(cnt, k -> new HashSet<>()).add(s);
            g.computeIfAbsent(cnt1, k -> new HashSet<>()).add(s1);
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i <= n; ++i) {
            List<Integer> fi = new ArrayList<>(f.get(i));
            List<Integer> gi = new ArrayList<>(g.get(n - i));
            Collections.sort(fi);
            // 将左右对应分组排序，左半选 i 个则右半必须选 n - i 个
            Collections.sort(gi);
            for (int a : fi) {
                int left = 0, right = gi.size() - 1;
                int b = -a;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    // 二分查找最接近 -a 的右半差值，并比较 left 与 left - 1 两处
                    if (gi.get(mid) >= b) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                ans = Math.min(ans, Math.abs(a + gi.get(left)));
                if (left > 0) {
                    ans = Math.min(ans, Math.abs(a + gi.get(left - 1)));
                }
            }
        }
        return ans;
    }
}