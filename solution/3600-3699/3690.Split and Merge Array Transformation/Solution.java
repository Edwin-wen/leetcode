// clang-format off
// ============================================================================
// 3690. 拆分合并数组 - 方法一：BFS
//
// 【算法思路】
// 1. 数组长度 n <= 6，所有可能的状态数至多为 n! <= 720，适合以数组状态为节点、一次拆分合并操作为无权边进行广度优先搜索（BFS）。
// 2. 维护队列 q 和已访问集合 vis；按层扩展时，对当前状态 cur 枚举所有子数组 [l, r]，将其切出后插入剩余数组 remain 的任意位置，生成新状态 nxt。
// 3. 首次从队列中取出等于 nums2 的状态时，当前 BFS 层数 ans 即为最少操作次数。
//
// 【图示推演】
// 示例: nums1 = [3, 1, 2], nums2 = [1, 2, 3]
//   第 0 层: [3, 1, 2] (不等于目标)
//     切出 sub=[3] (l=0,r=0), remain=[1, 2]
//     插入位置 2 -> nxt = [1, 2, 3] (入队)
//   第 1 层: 取出 [1, 2, 3] == target -> 返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n! * n^4)，至多访问 n! 个状态，每个状态枚举 O(n^2) 个子数组和 O(n) 个插入位置，构造新状态耗时 O(n)。
// 空间复杂度：O(n! * n)，用于存储队列和已访问集合中的状态。
// ============================================================================
// clang-format on

class Solution {
    public int minSplitMerge(int[] nums1, int[] nums2) {
        int n = nums1.length;
        List<Integer> target = toList(nums2);
        List<Integer> start = toList(nums1);
        List<List<Integer>> q = List.of(start);
        // 用哈希集合记录已访问的状态列表
        Set<List<Integer>> vis = new HashSet<>();
        vis.add(start);
        for (int ans = 0;; ++ans) {
            var t = q;
            q = new ArrayList<>();
            for (var cur : t) {
                if (cur.equals(target)) {
                    return ans;
                }
                // 枚举所有可拆分的子数组区间 [l, r]
                for (int l = 0; l < n; ++l) {
                    for (int r = l; r < n; ++r) {
                        List<Integer> remain = new ArrayList<>();
                        for (int i = 0; i < l; ++i) {
                            remain.add(cur.get(i));
                        }
                        for (int i = r + 1; i < n; ++i) {
                            remain.add(cur.get(i));
                        }
                        List<Integer> sub = cur.subList(l, r + 1);
                        // 枚举将子数组插入剩余数组的所有位置
                        for (int i = 0; i <= remain.size(); ++i) {
                            List<Integer> nxt = new ArrayList<>();
                            for (int j = 0; j < i; ++j) {
                                nxt.add(remain.get(j));
                            }
                            for (int x : sub) {
                                nxt.add(x);
                            }
                            for (int j = i; j < remain.size(); ++j) {
                                nxt.add(remain.get(j));
                            }
                            // 若新状态未被访问则加入下一层队列
                            if (vis.add(nxt)) {
                                q.add(nxt);
                            }
                        }
                    }
                }
            }
        }
    }

    private List<Integer> toList(int[] arr) {
        List<Integer> res = new ArrayList<>(arr.length);
        for (int x : arr) {
            res.add(x);
        }
        return res;
    }
}
