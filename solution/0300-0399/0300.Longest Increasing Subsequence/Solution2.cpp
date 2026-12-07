// clang-format off
// ============================================================================
// 300. 最长递增子序列 - 方法二：离散化 + 树状数组维护前缀最大值
//
// 【题目描述】
// 给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。
//
// 子序列 是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子序列。
//
// 示例 1：
//
// 输入：nums = [10,9,2,5,3,7,101,18]
// 输出：4
// 解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
//
// 示例 2：
//
// 输入：nums = [0,1,0,3,2,3]
// 输出：4
//
// 示例 3：
//
// 输入：nums = [7,7,7,7,7,7,7]
// 输出：1
//
// 提示：
//
// - 1 <= nums.length <= 2500
//
// - -10^4 <= nums[i] <= 10^4
//
// 进阶：
//
// - 你能将算法的时间复杂度降低到 O(n log(n)) 吗?
//
// 【算法思路】
// 方法一的瓶颈在于每次需要 O(n) 扫描左侧所有小于 nums[i] 的元素。如果把数组元素排序去重后离散化为 1..m 的整数秩，则「查询左侧所有比 x 小的元素的最大 DP 值」等价于查询树状数组上的前缀最大值 query(rank(x) - 1)。
// 树状数组（Binary Indexed Tree）每个节点维护区间最大值：update(x, v) 沿 x += lowbit(x) 向上更新最大值；query(x) 沿 x -= lowbit(x) 向前合并最大值。
// 按原数组顺序遍历每个 x：先查询 t = tree.query(rank - 1) + 1，再执行 tree.update(rank, t) 写入当前值，最终 tree.query(m) 即为全局最长递增子序列长度。
//
// 【图示推演】
// 示例：nums = [10, 9, 2, 5, 3, 7]
// 排序去重 s = [2, 3, 5, 7, 9, 10] -> 离散化秩依次为 1..6
// 遍历 nums：
//   10(秩6) -> query(5)+1=1 -> update(6, 1)
//    9(秩5) -> query(4)+1=1 -> update(5, 1)
//    2(秩1) -> query(0)+1=1 -> update(1, 1)
//    5(秩3) -> query(2)+1=2 -> update(3, 2)
//    3(秩2) -> query(1)+1=2 -> update(2, 2)
//    7(秩4) -> query(3)+1=3 -> update(4, 3) -> query(6)=3
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，离散化排序 O(n log n)，每个元素执行一次二分与树状数组查询更新各 O(log n)。
// - 空间复杂度：O(n)，离散化数组 s 与树状数组 c 均为线性空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int v) {
        while (x <= n) {
            // 树状数组向上传播维护区间前缀最大值
            c[x] = max(c[x], v);
            x += x & -x;
        }
    }

    int query(int x) {
        int mx = 0;
        while (x) {
            // 沿 lowbit 向前汇总 [1, x] 内的最大 DP 值
            mx = max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    int lengthOfLIS(vector<int>& nums) {
        vector<int> s = nums;
        // 排序并去重生成值域映射表 s，用于离散化
        sort(s.begin(), s.end());
        s.erase(unique(s.begin(), s.end()), s.end());
        BinaryIndexedTree tree(s.size());
        for (int x : nums) {
            // 二分查找当前值 x 的 1-based 离散化排名并查询前驱最大长度
            x = lower_bound(s.begin(), s.end(), x) - s.begin() + 1;
            int t = tree.query(x - 1) + 1;
            tree.update(x, t);
        }
        return tree.query(s.size());
    }
};