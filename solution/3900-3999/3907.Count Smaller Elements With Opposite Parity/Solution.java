// clang-format off
// ============================================================================
// 3907. 统计具有相反奇偶性的较小元素 - 方法一：有序列表或树状数组
// 【题目描述】
// 给定一个长度为 n 的整数数组 nums。
//
// 下标 i 的得分定义为满足以下条件的索引 j 的数量：
//
// - i < j < n
//
// - nums[j] < nums[i]
//
// - nums[i] 和 nums[j] 有不同的奇偶性（一个是偶数，另一个是奇数）。
//
// 返回一个长度为 n 的整数数组 answer，其中 answer[i] 是下标 i 的得分。
//
// 示例 1：
//
// 输入：nums = [5,2,4,1,3]
//
// 输出：[2,1,2,0,0]
//
// 解释：
//
// - 对于 i = 0，元素 nums[1] = 2 和 nums[2] = 4 更小且奇偶性不同。
//
// - 对于 i = 1，元素 nums[3] = 1 更小且奇偶性不同。
//
// - 对于 i = 2，元素 nums[3] = 1 和 nums[4] = 3 更小且奇偶性不同。
//
// - 剩余下标无有效元素。
//
// 因此，answer = [2, 1, 2, 0, 0]。
//
// 示例 2：
//
// 输入：nums = [4,4,1]
//
// 输出：[1,1,0]
//
// 解释：
//
// 对于 i = 0 和 i = 1，元素 nums[2] = 1 更小且奇偶性不同。因此，answer = [1, 1, 0]。
//
// 示例 3：
//
// 输入：nums = [7]
//
// 输出：[0]
//
// 解释：
//
// 没有元素在下标 0 右侧，因此其得分为 0。因此，answer = [0]。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 【算法思路】
// 从右向左遍历数组 nums，使已处理元素恰好为当前下标 i 右侧的所有元素。
// 按奇偶性分别维护两个数据结构（有序列表或离散化后的树状数组）：对当前元素 nums[i]，在相反奇偶性集合中统计严格小于 nums[i] 的元素个数，再将 nums[i] 加入自身奇偶性集合。
// 【图示推演】
// 以 nums = [5, 2, 4, 1, 3] 为例，从右向左扫描：
// i=4(3,奇): 偶集合={}      -> ans[4]=0, 奇集合={3}
// i=3(1,奇): 偶集合={}      -> ans[3]=0, 奇集合={1,3}
// i=2(4,偶): 奇集合={1,3}   -> 小于4有2个 -> ans[2]=2, 偶集合={4}
// i=1(2,偶): 奇集合={1,3}   -> 小于2有1个 -> ans[1]=1, 偶集合={2,4}
// i=0(5,奇): 偶集合={2,4}   -> 小于5有2个 -> ans[0]=2
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个元素执行一次查询与一次更新。
// 空间复杂度：O(n)，用于存储离散化数组与树状数组（或有序列表）。
//
// 【语言实现说明】
// 本实现采用排序去重离散化 + 两棵树状数组（BinaryIndexedTree）分别维护偶数和奇数的频次前缀和。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    int n;
    int[] c;

    BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int[] countSmallerOppositeParity(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        // 排序并原地去重以完成值域离散化
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        // 两棵树状数组分别维护偶数(0)和奇数(1)的频次
        BinaryIndexedTree[] bit = {new BinaryIndexedTree(m), new BinaryIndexedTree(m)};
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            int x = Arrays.binarySearch(sorted, 0, m, nums[i]) + 1;
            // 查询相反奇偶性树状数组中严格小于当前值的个数
            ans[i] = bit[nums[i] & 1 ^ 1].query(x - 1);
            // 将当前值的离散化排名加入对应奇偶性的树状数组
            bit[nums[i] & 1].update(x, 1);
        }
        return ans;
    }
}
