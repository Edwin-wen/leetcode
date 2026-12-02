// clang-format off
// ============================================================================
// 1868. 两个行程编码数组的积 - 方法一：双指针分段对齐与合并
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