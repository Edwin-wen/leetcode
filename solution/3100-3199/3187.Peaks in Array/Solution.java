// clang-format off
// ============================================================================
// 3187. 数组中的峰值 - 方法一：树状数组
//
// 【题目描述】
// 数组 arr 中 大于 前面和后面相邻元素的元素被称为 峰值 元素。
//
// 给你一个整数数组 nums 和一个二维整数数组 queries 。
//
// 你需要处理以下两种类型的操作：
//
// - queries[i] = [1, l_i, r_i] ，求出子数组 nums[l_i..r_i] 中 峰值 元素的数目。
//
// - queries[i] = [2, index_i, val_i] ，将 nums[index_i] 变为 val_i 。
//
// 请你返回一个数组 answer ，它依次包含每一个第一种操作的答案。
//
// 注意：
//
// - 子数组中 第一个 和 最后一个 元素都 不是 峰值元素。
//
// 示例 1：
//
// 输入：nums = [3,1,4,2,5], queries = [[2,3,4],[1,0,4]]
//
// 输出：[0]
//
// 解释：
//
// 第一个操作：我们将 nums[3] 变为 4 ，nums 变为 [3,1,4,4,5] 。
//
// 第二个操作：[3,1,4,4,5] 中峰值元素的数目为 0 。
//
// 示例 2：
//
// 输入：nums = [4,1,4,2,1,5], queries = [[2,2,4],[1,0,2],[1,0,4]]
//
// 输出：[0,1]
//
// 解释：
//
// 第一个操作：nums[2] 变为 4 ，它已经是 4 了，所以保持不变。
//
// 第二个操作：[4,1,4] 中峰值元素的数目为 0 。
//
// 第三个操作：第二个 4 是 [4,1,4,2,1] 中的峰值元素。
//
// 提示：
//
// - 3 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i][0] == 1 或者 queries[i][0] == 2
//
// - 对于所有的 i ，都有：
//
// - queries[i][0] == 1 ：0 <= queries[i][1] <= queries[i][2] <= nums.length - 1
//
// - queries[i][0] == 2 ：0 <= queries[i][1] <= nums.length - 1, 1 <= queries[i][2] <= 10^5
//
// 【算法思路】
// 将每个内部位置 i (0 < i < n - 1) 是否为峰值映射为 0/1 标记，使用树状数组维护前缀和，即可在 O(log n) 时间内完成单点修改与区间峰值计数。
// 对于查询 [1, l, r]：子数组首尾元素不能作为峰值，因此等价于查询树状数组区间 [l + 1, r - 1] 的和（若 l + 1 > r - 1 则为 0）。
// 对于修改 [2, idx, val]：修改 nums[idx] 只可能改变 idx - 1、idx、idx + 1 三个位置的峰值状态，因此先撤销这三处的旧峰值贡献，更新 nums[idx]，再重新加入这三处的新峰值贡献。
//
// 【图示推演】
// 以 nums = [4, 1, 4, 2, 1, 5] 为例：
//   初始峰值下标: i=2 (4 > 1 且 4 > 2) -> 树状数组 c 在位置 2 加 1
//   查询 [1, 0, 2]: 内部区间 [1, 1] -> query(1) - query(0) = 0
//   查询 [1, 0, 4]: 内部区间 [1, 3] -> query(3) - query(0) = 1
//   修改 nums[idx]: 先对 idx-1, idx, idx+1 撤销旧峰值，改值后再重算
//
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，空间复杂度：O(n)，其中 n 为数组长度，q 为查询次数。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int delta) {
        for (; x <= n; x += x & -x) {
            c[x] += delta;
        }
    }

    public int query(int x) {
        int s = 0;
        for (; x > 0; x -= x & -x) {
            s += c[x];
        }
        return s;
    }
}

class Solution {
    private BinaryIndexedTree tree;
    private int[] nums;

    public List<Integer> countOfPeaks(int[] nums, int[][] queries) {
        int n = nums.length;
        this.nums = nums;
        tree = new BinaryIndexedTree(n - 1);
        for (int i = 1; i < n - 1; ++i) {
            update(i, 1);
        }
        List<Integer> ans = new ArrayList<>();
        for (var q : queries) {
            if (q[0] == 1) {
                int l = q[1] + 1, r = q[2] - 1;
                // 查询内部区间 [l, r] 的峰值总数（首尾不计）
                ans.add(l > r ? 0 : tree.query(r) - tree.query(l - 1));
            } else {
                int idx = q[1], val = q[2];
                for (int i = idx - 1; i <= idx + 1; ++i) {
                    // 修改前撤销 idx-1、idx、idx+1 三处的旧峰值
                    update(i, -1);
                }
                nums[idx] = val;
                for (int i = idx - 1; i <= idx + 1; ++i) {
                    // 修改后重新统计这三处的新峰值
                    update(i, 1);
                }
            }
        }
        return ans;
    }

    private void update(int i, int val) {
        if (i <= 0 || i >= nums.length - 1) {
            return;
        }
        // 检查位置 i 是否为峰值并更新树状数组
        if (nums[i - 1] < nums[i] && nums[i] > nums[i + 1]) {
            tree.update(i, val);
        }
    }
}