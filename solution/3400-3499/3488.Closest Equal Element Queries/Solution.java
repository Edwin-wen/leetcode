// clang-format off
// ============================================================================
// 3488. 距离最小相等元素查询 - 方法一：环形数组 + 哈希表
// 【算法思路】
// 为了处理环形数组首尾相连的距离，将原数组逻辑上复制一份拼成长度为 m = 2n 的线性数组（通过 i % n 取值），并用 d[i] 记录位置 i 到最近相等元素的距离（初始化为 m）。
// 从左到右扫描一遍，用哈希表 left 记录每个值上一次出现的下标，更新 d[i] = min(d[i], i - left[x])；再从右到左扫描一遍，用哈希表 right 记录下一次出现的下标，更新 d[i] = min(d[i], right[x] - i)。
// 将两份拷贝的结果合并到前 n 位：d[i] = min(d[i], d[i + n])。回答查询时，若 d[query] >= n 说明该值在原数组中仅出现一次（最近相等元素是复制后的自己），返回 -1，否则返回 d[query]。
// 【图示推演】
// 以 nums = [1, 3, 1, 4, 1, 3, 2] (n=7), queries = [0, 3, 5] 为例：
//   展开为 2n=14：[1, 3, 1, 4, 1, 3, 2 | 1, 3, 1, 4, 1, 3, 2]
//   下标 5 (值 3)：左侧最近在下标 1 (距离 4)，右侧最近在下标 8 (距离 3) -> d[5] = 3
//   下标 3 (值 4)：最近同值在下标 10 (距离 7 >= n) -> 仅出现一次 -> 返回 -1
//   下标 0 (值 1)：右侧最近在下标 2 (距离 2) -> d[0] = 2
//   最终输出 [2, -1, 3]。
// 【复杂度分析】
// 时间复杂度：O(n + q)，其中 n 为数组长度，q 为查询次数，两次线性扫描预处理后每次查询 O(1)。
// 空间复杂度：O(n)，用于存储长度为 2n 的距离数组 d 以及哈希表 left、right。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        int m = n * 2;
        int[] d = new int[m];
        Arrays.fill(d, m);

        Map<Integer, Integer> left = new HashMap<>();
        // 展开为 2n 长度后正向扫描，计算每个位置与左侧最近相同值的距离
        for (int i = 0; i < m; i++) {
            int x = nums[i % n];
            if (left.containsKey(x)) {
                d[i] = Math.min(d[i], i - left.get(x));
            }
            left.put(x, i);
        }

        Map<Integer, Integer> right = new HashMap<>();
        // 反向扫描，计算每个位置与右侧最近相同值的距离
        for (int i = m - 1; i >= 0; i--) {
            int x = nums[i % n];
            if (right.containsKey(x)) {
                d[i] = Math.min(d[i], right.get(x) - i);
            }
            right.put(x, i);
        }

        for (int i = 0; i < n; i++) {
            // 取两份拷贝中的较小距离，若 >= n 说明仅自身出现返回 -1
            d[i] = Math.min(d[i], d[i + n]);
        }

        List<Integer> ans = new ArrayList<>();
        for (int query : queries) {
            ans.add(d[query] >= n ? -1 : d[query]);
        }
        return ans;
    }
}
