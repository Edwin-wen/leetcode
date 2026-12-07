// clang-format off
// ============================================================================
// 2519. 统计 K-Big 索引的数量 - 方法一：双树状数组
// 【题目描述】
// 给定一个 下标从0开始 的整数数组 nums 和一个正整数 k 。
//
// 如果满足以下条件，我们称下标 i 为 k-big ：
//
// - 存在至少 k 个不同的索引 idx1 ，满足 idx1 < i 且 nums[idx1] < nums[i] 。
//
// - 存在至少 k 个不同的索引 idx2 ，满足 idx2 > i 且 nums[idx2] < nums[i] 。
//
// 返回 k-big 索引的数量。
//
// 示例 1 ：
//
// 输入：nums = [2,3,6,5,2,3], k = 2
// 输出：2
// 解释：在nums中只有两个 2-big 的索引:
// - i = 2 --> 有两个有效的 idx1: 0 和 1。有三个有效的 idx2: 2、3 和 4。
// - i = 3 --> 有两个有效的 idx1: 0 和 1。有两个有效的 idx2: 3 和 4。
//
// 示例 2 ：
//
// 输入：nums = [1,1,1], k = 3
// 输出：0
// 解释：在 nums 中没有 3-big 的索引
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i], k <= nums.length
//
// 【算法思路】
// 下标 i 是 k-big 当且仅当其左侧和右侧都存在至少 k 个严格小于 nums[i] 的元素。由于 1 <= nums[i] <= n，可以直接以元素值为下标建立两个树状数组 tree1（维护左侧元素频次）和 tree2（维护右侧元素频次）。
// 先将所有元素加入 tree2；随后从左到右遍历每个元素 v：先从 tree2 中删去 v，查询 tree1.query(v - 1) 和 tree2.query(v - 1) 是否均 >= k，若满足则答案加 1，最后将 v 加入 tree1。
// 【图示推演】
// 以 nums = [2, 3, 6, 5, 2, 3], k = 2 为例：
//   初始 tree1={}, tree2={2:2, 3:2, 5:1, 6:1}
//   i=2 (v=6): 移出 tree2 后，左侧 <6 有 {2,3}(2个>=2)，右侧 <6 有 {5,2,3}(3个>=2) -> ans=1
//   i=3 (v=5): 移出 tree2 后，左侧 <5 有 {2,3}(2个>=2)，右侧 <5 有 {2,3}(2个>=2) -> ans=2
//   最终返回 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(n log n)，每次单点更新与前缀查询均为 O(log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int kBigIndices(int[] nums, int k) {
        int n = nums.length;
        BinaryIndexedTree tree1 = new BinaryIndexedTree(n);
        BinaryIndexedTree tree2 = new BinaryIndexedTree(n);
        for (int v : nums) {
            // 先将所有元素插入右侧树状数组 tree2
            tree2.update(v, 1);
        }
        int ans = 0;
        for (int v : nums) {
            // 将当前元素从右侧集合移除
            tree2.update(v, -1);
            // 分别查询左侧和右侧严格小于 v 的元素个数是否均 >= k
            if (tree1.query(v - 1) >= k && tree2.query(v - 1) >= k) {
                ++ans;
            }
            // 将当前元素加入左侧树状数组 tree1
            tree1.update(v, 1);
        }
        return ans;
    }
}