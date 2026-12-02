// clang-format off
// ============================================================================
// 1982. 从子集的和还原数组 - 方法一：平移 + 有序多重集
//
// 【算法思路】
// 1. 设原数组中所有负数之和的相反数为 m = -min(sums)，将所有子集和加上 m 后，等价于把原数组所有负数取反为正数（此时空集和为 0，所有元素均非负）。
// 2. 将平移后的子集和放入有序多重集，删去 0 后，当前最小元素必为原数组取绝对值后的一个元素 ans[i]。
// 3. 每确定一个 ans[i]，就从多重集中删去「已确定元素子集和 + ans[i]」的所有新子集和，重复 n 次还原出全部绝对值。
// 4. 最后在 2^n 个子集中找到和恰好等于 m 的子集，将该子集对应元素取负即可还原原数组。
//
// 【图示推演】
// 示例：n = 3, sums = [-3,-2,-1,0,0,1,2,3], m = 3
//   平移 +3 后：[0,1,2,3,3,4,5,6] -> 删 0 得最小 1 (ans=[1])
//   删 1 得最小 2 (ans=[1,2]) -> 删 2, 3 得最小 3 (ans=[1,2,3])
//   子集 {3} 的和等于 m=3 -> 取反得 [1, 2, -3]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，共处理 2^n 个子集和，有序集合操作与枚举子集总耗时 O(n * 2^n)。
// 空间复杂度：O(2^n)，用于存储所有子集和。
// ============================================================================
// clang-format on

class Solution {
    public int[] recoverArray(int n, int[] sums) {
        int m = 1 << 30;
        for (int x : sums) {
            m = Math.min(m, x);
        }
        m = -m;
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int x : sums) {
            // 整体平移 +m 并放入 TreeMap 维护有序多重集
            tm.merge(x + m, 1, Integer::sum);
        }
        int[] ans = new int[n];
        if (tm.merge(0, -1, Integer::sum) == 0) {
            tm.remove(0);
        }
        ans[0] = tm.firstKey();
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < 1 << i; ++j) {
                if ((j >> (i - 1) & 1) == 1) {
                    int s = 0;
                    for (int k = 0; k < i; ++k) {
                        if (((j >> k) & 1) == 1) {
                            s += ans[k];
                        }
                    }
                    // 删除包含新确定元素 ans[i-1] 的所有子集和
                    if (tm.merge(s, -1, Integer::sum) == 0) {
                        tm.remove(s);
                    }
                }
            }
            ans[i] = tm.firstKey();
        }
        for (int i = 0; i < 1 << n; ++i) {
            int s = 0;
            for (int j = 0; j < n; ++j) {
                if (((i >> j) & 1) == 1) {
                    s += ans[j];
                }
            }
            // 找到和为平移量 m 的子集，将其对应元素取负还原原数组
            if (s == m) {
                for (int j = 0; j < n; ++j) {
                    if (((i >> j) & 1) == 1) {
                        ans[j] *= -1;
                    }
                }
                break;
            }
        }
        return ans;
    }
}