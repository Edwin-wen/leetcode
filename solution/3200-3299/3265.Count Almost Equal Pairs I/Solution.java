// clang-format off
// ============================================================================
// 3265. 统计近似相等数对 I - 方法一：排序 + 枚举
// 【算法思路】
// 先将 nums 升序排序，确保位数更少（或数值更小）的数先被遍历并计入哈希表 cnt；这样较大的数通过交换数位产生前导零后就能匹配到前面已出现的较小数（例如 30 交换为 03=3）。
// 遍历到 x 时，枚举其十进制串中任意两位交换得到的所有可能整数（含自身）存入去重集合 vis，累加 vis 中每个值在 cnt 中的出现次数，再将 cnt[x] 加一。
// 【图示推演】
// 以 nums = [3, 12, 30, 17, 21] 排序后 [3, 12, 17, 21, 30] 为例：
// x=3 -> cnt={3:1}；x=12 -> vis={12,21}, ans+=0, cnt={3:1,12:1}
// x=21 -> vis={21,12} 命中 12 -> ans += 1
// x=30 -> vis={30,3} 命中 3 -> ans += 1，最终共 2 对。
// 【复杂度分析】
// 时间复杂度 O(n (log n + log^3 M))，空间复杂度 O(n + log^2 M)，其中 M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
    public int countPairs(int[] nums) {
        // 升序排序使较小数先入表，大数交换产生前导零时可命中
        Arrays.sort(nums);
        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            Set<Integer> vis = new HashSet<>();
            vis.add(x);
            char[] s = String.valueOf(x).toCharArray();
            for (int j = 0; j < s.length; ++j) {
                for (int i = 0; i < j; ++i) {
                    swap(s, i, j);
                    // 枚举交换两位数字并记录所有可达整数
                    vis.add(Integer.parseInt(String.valueOf(s)));
                    swap(s, i, j);
                }
            }
            for (int y : vis) {
                // 累加已遍历元素中与 x 近似相等的数量
                ans += cnt.getOrDefault(y, 0);
            }
            cnt.merge(x, 1, Integer::sum);
        }
        return ans;
    }

    private void swap(char[] s, int i, int j) {
        char t = s[i];
        s[i] = s[j];
        s[j] = t;
    }
}
