// clang-format off
// ============================================================================
// 1998. 数组的最大公因数排序 - 方法一：埃氏筛质因数分解 + 并查集
// 【题目描述】
// 给你一个整数数组 nums ，你可以在 nums 上执行下述操作 任意次 ：
//
// - 如果 gcd(nums[i], nums[j]) > 1 ，交换 nums[i] 和 nums[j] 的位置。其中 gcd(nums[i], nums[j]) 是 nums[i] 和 nums[j] 的最大公因数。
//
// 如果能使用上述交换方式将 nums 按 非递减顺序 排列，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：nums = [7,21,3]
// 输出：true
// 解释：可以执行下述操作完成对 [7,21,3] 的排序：
// - 交换 7 和 21 因为 gcd(7,21) = 7 。nums = [21,7,3]
// - 交换 21 和 3 因为 gcd(21,3) = 3 。nums = [3,7,21]
//
// 示例 2：
//
// 输入：nums = [5,2,6,2]
// 输出：false
// 解释：无法完成排序，因为 5 不能与其他元素交换。
//
// 示例 3：
//
// 输入：nums = [10,5,9,3,15]
// 输出：true
// 解释：
// 可以执行下述操作完成对 [10,5,9,3,15] 的排序：
// - 交换 10 和 15 因为 gcd(10,15) = 5 。nums = [15,5,9,3,10]
// - 交换 15 和 3 因为 gcd(15,3) = 3 。nums = [3,5,9,15,10]
// - 交换 10 和 15 因为 gcd(10,15) = 5 。nums = [3,5,9,10,15]
//
// 提示：
//
// - 1 <= nums.length <= 3 * 10^4
//
// - 2 <= nums[i] <= 10^5
//
// 【算法思路】
// 若两个数最大公因数大于 1，则它们共享至少一个质因子，可通过交换连通；由传递性，所有共享质因子链条的数同属一个可任意重排的连通块。
// 先用埃氏筛预处理 2..max(nums) 中每个数的所有质因子，再使用并查集将数组中的每个数与其各个质因子合并。
// 最后将原数组排序得到目标数组 s，逐位检查：若 s[i] != nums[i] 且两者不在同一连通块，则无法排序，返回 false。
// 【图示推演】
// 以 nums = [7, 21, 3] 为例，排序目标 s = [3, 7, 21]：
//   质因子：f[7]=[7], f[21]=[3,7], f[3]=[3]
//   并查集合并：7─7, 21─3, 21─7, 3─3  ==>  连通块 {3, 7, 21}
//   逐位校验：i=0(7↔3 同块), i=1(21↔7 同块), i=2(3↔21 同块) ==> true
// 【复杂度分析】
// 时间复杂度：O(M log log M + n log n + n log M * α(M))，其中 M = max(nums)，n = nums.length。
// 空间复杂度：O(M log log M + n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean gcdSort(int[] nums) {
        int n = 100010;
        p = new int[n];
        Map<Integer, List<Integer>> f = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            // 初始化并查集父节点数组
            p[i] = i;
        }
        int mx = 0;
        for (int num : nums) {
            mx = Math.max(mx, num);
        }
        for (int i = 2; i <= mx; ++i) {
            if (f.containsKey(i)) {
                continue;
            }
            for (int j = i; j <= mx; j += i) {
                // 埃氏筛：将质数 i 记录到其所有倍数 j 的质因子列表中
                f.computeIfAbsent(j, k -> new ArrayList<>()).add(i);
            }
        }
        for (int i : nums) {
            for (int j : f.get(i)) {
                // 将 nums 中的每个数与其所有质因子合并到同一连通块
                p[find(i)] = find(j);
            }
        }
        int[] s = new int[nums.length];
        System.arraycopy(nums, 0, s, 0, nums.length);
        Arrays.sort(s);
        for (int i = 0; i < nums.length; ++i) {
            // 检查原值与排序后目标值是否处于同一连通块
            if (s[i] != nums[i] && find(nums[i]) != find(s[i])) {
                return false;
            }
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            // 路径压缩查找根节点
            p[x] = find(p[x]);
        }
        return p[x];
    }
}