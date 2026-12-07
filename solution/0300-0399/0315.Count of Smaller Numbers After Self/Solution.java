// clang-format off
// ============================================================================
// 315. 计算右侧小于当前元素的个数 - 方法一：离散化 + 树状数组
//
// 【题目描述】
// 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
//
// 示例 1：
//
// 输入：nums = [5,2,6,1]
// 输出：[2,1,1,0]
// 解释：
// 5 的右侧有 2 个更小的元素 (2 和 1)
// 2 的右侧仅有 1 个更小的元素 (1)
// 6 的右侧有 1 个更小的元素 (1)
// 1 的右侧有 0 个更小的元素
//
// 示例 2：
//
// 输入：nums = [-1]
// 输出：[0]
//
// 示例 3：
//
// 输入：nums = [-1,-1]
// 输出：[0,0]
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 【算法思路】
// 对于每个元素 nums[i]，需要统计其右侧严格小于它的元素数量。
// 由于元素值域可能包含负数或跨度较大，先将 nums 去重排序，映射为 1..n 的离散化排名 m[v]。
// 接着从右向左逆序遍历原数组 nums：对于当前值离散排名 x = m[nums[i]]，先执行 tree.update(x, 1) 将当前出现次数记入树状数组，再调用 tree.query(x - 1) 查询排名在 [1, x - 1]（即右侧所有已遍历元素中严格小于 nums[i]）的总个数，存入 ans[i]。
//
// 【图示推演】
// 示例：nums = [5, 2, 6, 1]
// 离散化排名：1->1, 2->2, 5->3, 6->4
// 逆序遍历：
//   i=3 (1, 排名1): update(1, 1) -> query(0) = 0 -> ans[3]=0
//   i=2 (6, 排名4): update(4, 1) -> query(3) = 1 -> ans[2]=1
//   i=1 (2, 排名2): update(2, 1) -> query(1) = 1 -> ans[1]=1
//   i=0 (5, 排名3): update(3, 1) -> query(2) = 2 -> ans[0]=2 -> 返回 [2, 1, 1, 0]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，排序离散化 O(n log n)，每个元素查询与单点更新树状数组各 O(log n)。
// - 空间复杂度：O(n)，离散化映射表与树状数组均占线性空间。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> countSmaller(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int v : nums) {
            s.add(v);
        }
        List<Integer> alls = new ArrayList<>(s);
        // 对去重后的所有值排序，为离散化提供 1..n 排名
        alls.sort(Comparator.comparingInt(a -> a));
        int n = alls.size();
        Map<Integer, Integer> m = new HashMap<>(n);
        for (int i = 0; i < n; ++i) {
            m.put(alls.get(i), i + 1);
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        LinkedList<Integer> ans = new LinkedList<>();
        for (int i = nums.length - 1; i >= 0; --i) {
            // 从右向左遍历原数组：插入当前排名并在树状数组中查询小于 x 的频次和
            int x = m.get(nums[i]);
            tree.update(x, 1);
            ans.addFirst(tree.query(x - 1));
        }
        return ans;
    }
}

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int delta) {
        // 沿 lowbit 向上更新树状数组节点计数
        while (x <= n) {
            c[x] += delta;
            x += lowbit(x);
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= lowbit(x);
        }
        return s;
    }

    public static int lowbit(int x) {
        return x & -x;
    }
}