// clang-format off
// ============================================================================
// 1868. 两个行程编码数组的积 - 方法一：双指针分段对齐与合并
//
// 【题目描述】
// 行程编码（Run-length encoding）是一种压缩算法，能让一个含有许多段连续重复数字的整数类型数组 nums 以一个（通常更小的）二维数组 encoded 表示。每个 encoded[i] = [val_i, freq_i] 表示 nums 中第 i 段重复数字，其中 val_i 是该段重复数字，重复了 freq_i 次。
//
// - 例如， nums = [1,1,1,2,2,2,2,2] 可表示称行程编码数组 encoded = [[1,3],[2,5]] 。对此数组的另一种读法是“三个 1 ，后面有五个 2 ”。
//
// 两个行程编码数组 encoded1 和 encoded2 的积可以按下列步骤计算：
//
// - 将 encoded1 和 encoded2 分别扩展成完整数组 nums1 和 nums2 。
//
// - 创建一个新的数组 prodNums ，长度为 nums1.length 并设 prodNums[i] = nums1[i] * nums2[i] 。
//
// - 将 prodNums 压缩成一个行程编码数组并返回之。
//
// 给定两个行程编码数组 encoded1 和 encoded2 ，分别表示完整数组 nums1 和 nums2 。nums1 和 nums2 的长度相同。 每一个 encoded1[i] = [val_i, freq_i] 表示 nums1 中的第 i 段，每一个 encoded2[j] = [val_j, freq_j] 表示 nums2 中的第 j 段。
//
// 返回 encoded1 和 encoded2 的乘积。
//
// 注：行程编码数组需压缩成可能的最小长度。
//
// 示例 1:
//
// 输入: encoded1 = [[1,3],[2,3]], encoded2 = [[6,3],[3,3]]
// 输出: [[6,6]]
// 解释n: encoded1 扩展为 [1,1,1,2,2,2] ，encoded2 扩展为 [6,6,6,3,3,3]。
// prodNums = [6,6,6,6,6,6]，压缩成行程编码数组 [[6,6]]。
//
// 示例 2:
//
// 输入: encoded1 = [[1,3],[2,1],[3,2]], encoded2 = [[2,3],[3,3]]
// 输出: [[2,3],[6,1],[9,2]]
// 解释: encoded1 扩展为 [1,1,1,2,3,3] ，encoded2 扩展为 [2,2,2,3,3,3]。
// prodNums = [2,2,2,6,9,9]，压缩成行程编码数组 [[2,3],[6,1],[9,2]]。
//
// 提示：
//
// - 1 <= encoded1.length, encoded2.length <= 10^5
//
// - encoded1[i].length == 2
//
// - encoded2[j].length == 2
//
// - 对于每一个 encoded1[i]， 1 <= val_i, freq_i <= 10^4
//
// - 对于每一个 encoded2[j]， 1 <= val_j, freq_j <= 10^4
//
// - encoded1 和 encoded2 表示的完整数组长度相同。
//
// 【算法思路】
// 1. 直接展开行程编码数组会因总长度过大超时/超内存，因此使用双指针在压缩表示上直接对齐相乘。
// 2. 遍历 encoded1 的每一段 (vi, fi)，用指针 j 指向 encoded2 的当前段：每次取两段剩余频次的较小值 f = min(fi, encoded2[j][1])，产生乘积段 [v, f]（其中 v = vi * encoded2[j][0]）。
// 3. 若结果数组 ans 末尾的值恰好等于 v，则直接将频次 f 累加到末尾段实现最小压缩；否则追加新段 [v, f]。随后扣减两侧频次，若 encoded2[j] 耗尽则推进 j。
//
// 【图示推演】
// 以 encoded1 = [[1,3],[2,3]], encoded2 = [[6,3],[3,3]] 为例：
//   段1 [1,3] 对齐 [6,3]: f=3, v=6 -> ans=[[6,3]], j->1
//   段2 [2,3] 对齐 [3,3]: f=3, v=6 -> 与 ans 末尾值 6 相同，合并频次 -> ans=[[6,6]]
//   最终返回 [[6,6]]
//
// 【复杂度分析】
// - 时间复杂度：O(m + n)，每次循环至少耗尽 encoded1 或 encoded2 的一段，其中 m、n 为两编码数组长度。
// - 空间复杂度：O(1)，不计结果数组仅使用常数级指针变量。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> findRLEArray(int[][] encoded1, int[][] encoded2) {
        List<List<Integer>> ans = new ArrayList<>();
        int j = 0;
        for (var e : encoded1) {
            int vi = e[0], fi = e[1];
            while (fi > 0) {
                // 取两侧剩余频次的较小值对齐计算
                int f = Math.min(fi, encoded2[j][1]);
                int v = vi * encoded2[j][0];
                int m = ans.size();
                // 若乘积值与末段相同则累加频次合并
                if (m > 0 && ans.get(m - 1).get(0) == v) {
                    ans.get(m - 1).set(1, ans.get(m - 1).get(1) + f);
                } else {
                    ans.add(new ArrayList<>(List.of(v, f)));
                }
                fi -= f;
                encoded2[j][1] -= f;
                // encoded2 当前段频次归零时移动指针 j
                if (encoded2[j][1] == 0) {
                    ++j;
                }
            }
        }
        return ans;
    }
}