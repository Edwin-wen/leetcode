// clang-format off
// ============================================================================
// 3267. 统计近似相等数对 II - 方法一：排序 + 枚举
// 【算法思路】
// 与 I 相同，先将 nums 升序排序以保证大数交换产生前导零后能匹配到已遍历的较小数。
// 由于允许至多两次交换，对当前元素 x 的十进制串：先枚举第一对数位 (i, j) 交换并记录可达整数，再在其基础上枚举第二对数位 (p, q)（从 i+1 起避免重复枚举）交换并记录，全部存入去重集合 vis，最后累加 vis 中各值在计数表 cnt 中的频次。
// 【图示推演】
// 以 nums = [213, 1023, 2130, 2310]（已排序）为例：
// x=213 -> cnt={213:1}
// x=1023 -> 两次交换可得 0213=213，命中 cnt[213] -> ans += 1
// x=2310 -> 一次交换得 2130，两次交换得 1023 与 213 -> 命中 3 个，总计 4 对。
// 【复杂度分析】
// 时间复杂度 O(n (log n + log^5 M))，空间复杂度 O(n + log^4 M)，其中 M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
    public int countPairs(int[] nums) {
        // 升序排序使位数较少的小数先进入计数表
        Arrays.sort(nums);
        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            Set<Integer> vis = new HashSet<>();
            vis.add(x);
            char[] s = String.valueOf(x).toCharArray();
            for (int j = 0; j < s.length; ++j) {
                for (int i = 0; i < j; ++i) {
                    // 枚举第一次数位交换 (i, j)
                    swap(s, i, j);
                    vis.add(Integer.parseInt(String.valueOf(s)));
                    for (int q = i; q < s.length; ++q) {
                        for (int p = i; p < q; ++p) {
                            // 在其基础上枚举第二次数位交换 (p, q) 并去重记录
                            swap(s, p, q);
                            vis.add(Integer.parseInt(String.valueOf(s)));
                            swap(s, p, q);
                        }
                    }
                    swap(s, i, j);
                }
            }
            for (int y : vis) {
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
