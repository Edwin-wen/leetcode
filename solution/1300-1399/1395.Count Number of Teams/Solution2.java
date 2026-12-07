// clang-format off
// ============================================================================
// 1395. 统计作战单位数 - 方法二：树状数组
// 【题目描述】
// n 名士兵站成一排。每个士兵都有一个 独一无二 的评分 rating 。
//
// 从中选出 3 个士兵组成一个作战单位，规则如下：
//
// - 从队伍中选出下标分别为 i、j、k 的 3 名士兵，他们的评分分别为 rating[i]、rating[j]、rating[k]
//
// - 作战单位需满足： rating[i] < rating[j] < rating[k] 或者 rating[i] > rating[j] > rating[k] ，其中 0 <= i < j < k < n
//
// 请你返回按上述条件组建的作战单位的方案数。
//
// 示例 1：
//
// 输入：rating = [2,5,3,4,1]
// 输出：3
// 解释：我们可以组建三个作战单位 (2,3,4)、(5,4,1)、(5,3,1) 。
//
// 示例 2：
//
// 输入：rating = [2,1,3]
// 输出：0
// 解释：根据题目条件，我们无法组建作战单位。
//
// 示例 3：
//
// 输入：rating = [1,2,3,4]
// 输出：4
//
// 提示：
//
// - n == rating.length
//
// - 3 <= n <= 1000
//
// - 1 <= rating[i] <= 10^5
//
// - rating 中的元素都是唯一的
//
// 【算法思路】
// 在方法一枚举中间元素的基础上，先对 rating 排序去重完成离散化，并用两棵树状数组 tree1、tree2 分别维护当前位置左侧与右侧元素的频次分布。
// 初始时将所有元素加入 tree2；从左到右遍历 i 时，将当前元素离散值 x 从 tree2 移入 tree1，即可在 O(log n) 内查得左侧更小个数 l = tree1.query(x - 1) 与右侧更大个数 r = (n - i - 1) - tree2.query(x)。
// 【图示推演】
// 以 rating = [2, 5, 3, 4, 1] 离散化为 [2, 5, 3, 4, 1] 为例：
// 初始：tree1 = {}, tree2 = {1,2,3,4,5}
// 扫到 i=2 (x=3)：tree1={2,5,3}, tree2={4,1}
// l = tree1.query(2) = 1；r = (5-2-1) - tree2.query(3) = 2 - 1 = 1
// 累加 l*r + (i-l)*(n-i-1-r) = 1*1 + 1*1 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序离散化与 n 次树状数组操作；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int v) {
        while (x <= n) {
            c[x] += v;
            // 按 lowbit 向上更新树状数组节点
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            // 按 lowbit 向下累加前缀和
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int numTeams(int[] rating) {
        int n = rating.length;
        int[] nums = rating.clone();
        Arrays.sort(nums);
        int m = 0;
        for (int i = 0; i < n; ++i) {
            if (i == 0 || nums[i] != nums[i - 1]) {
                nums[m++] = nums[i];
            }
        }
        BinaryIndexedTree tree1 = new BinaryIndexedTree(m);
        BinaryIndexedTree tree2 = new BinaryIndexedTree(m);
        for (int v : rating) {
            int x = search(nums, v);
            tree2.update(x, 1);
        }

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int x = search(nums, rating[i]);
            // 将当前元素从右侧树 tree2 移入左侧树 tree1
            tree1.update(x, 1);
            tree2.update(x, -1);
            // 查询左侧严格小于当前值的个数 l 与右侧严格大于的个数 r
            int l = tree1.query(x - 1);
            int r = n - i - 1 - tree2.query(x);
            ans += l * r;
            ans += (i - l) * (n - i - 1 - r);
        }
        return ans;
    }

    private int search(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l + 1;
    }
}