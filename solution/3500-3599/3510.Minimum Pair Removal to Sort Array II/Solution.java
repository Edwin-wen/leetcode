// clang-format off
// ============================================================================
// 3510. 移除最小数对使数组有序 II - 方法一：有序集合
// 【算法思路】
// 当 n <= 10^5 时不能每轮线性扫描。维护两个有序集合和一个逆序计数器：sl 按 (相邻和 s, 左下标 i) 排序以 O(log n) 取出最小且最左的相邻对；idx 维护当前所有存活下标以 O(log n) 定位前驱 h 与后继 j、k；inv 统计当前相邻逆序对（arr[u] > arr[v]）的数量，inv == 0 即有序。
// 每次弹出 sl 最小元素 (s, i) 并定位其存活右邻居 j：先扣除 (i, j) 原本可能贡献的逆序数；若 i 有左邻居 h，则先从 sl 移除旧对 (arr[h]+arr[i], h) 并更新逆序变化，再插入新对 (arr[h]+s, h)。
// 同理，若 j 有右邻居 k，则从 sl 移除旧对 (arr[j]+arr[k], j) 并更新逆序变化，再插入新对 (s+arr[k], i)；最后令 arr[i] = s 并从 idx 中删除 j，重复直到 inv == 0。
// 【图示推演】
// 以 nums = [5, 2, 3, 1] 为例：
//   初始：idx={0,1,2,3}, inv=2 (5>2, 3>1), sl={(4,2), (5,1), (7,0)}
//   第 1 轮：弹出 (4,2)，j=3 -> 3>1 故 inv=1；左邻 h=1(值2)：删 (5,1) 插 (6,1)；
//            arr[2]=4, 删 idx 中 3 -> idx={0,1,2}, sl={(6,1), (7,0)}, inv=1
//   第 2 轮：弹出 (6,1)，j=2 -> 2<4 inv 不变；左邻 h=0(值5)：5>2 减 inv=0，5<6 不加；
//            inv == 0 停止，返回 2。
// 【复杂度分析】
// 时间复杂度：O(n log n)，最多合并 n - 1 次，每次在有序集合中进行常数次增删与前驱后继查询。
// 空间复杂度：O(n)，用于存储两个有序集合 sl、idx 及数组 arr。
// ============================================================================
// clang-format on

class Solution {
    record Pair(long s, int i) implements Comparable<Pair> {
        @Override
        public int compareTo(Pair other) {
            int compareS = Long.compare(this.s, other.s);
            return compareS != 0 ? compareS : Integer.compare(this.i, other.i);
        }
    }

    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        int inv = 0;
        // TreeSet sl 按 (和, 左下标) 排序，idx 维护当前存活下标集合
        TreeSet<Pair> sl = new TreeSet<>();
        for (int i = 0; i < n - 1; ++i) {
            if (nums[i] > nums[i + 1]) {
                ++inv;
            }
            sl.add(new Pair(nums[i] + nums[i + 1], i));
        }
        TreeSet<Integer> idx = new TreeSet<>();
        long[] arr = new long[n];
        for (int i = 0; i < n; ++i) {
            idx.add(i);
            arr[i] = nums[i];
        }

        int ans = 0;
        while (inv > 0) {
            ++ans;
            // 弹出最小相邻对 (s, i) 并找到存活右邻居 j，扣减 (i, j) 逆序贡献
            var p = sl.pollFirst();
            long s = p.s;
            int i = p.i;
            int j = idx.higher(i);
            if (arr[i] > arr[j]) {
                --inv;
            }
            Integer h = idx.lower(i);
            // 更新前驱 h 与后继 k 相关的相邻对及逆序计数器 inv，再删除下标 j
            if (h != null) {
                if (arr[h] > arr[i]) {
                    --inv;
                }
                sl.remove(new Pair(arr[h] + arr[i], h));
                if (arr[h] > s) {
                    ++inv;
                }
                sl.add(new Pair(arr[h] + s, h));
            }
            Integer k = idx.higher(j);
            if (k != null) {
                if (arr[j] > arr[k]) {
                    --inv;
                }
                sl.remove(new Pair(arr[j] + arr[k], j));
                if (s > arr[k]) {
                    ++inv;
                }
                sl.add(new Pair(s + arr[k], i));
            }
            arr[i] = s;
            idx.remove(j);
        }
        return ans;
    }
}
