// clang-format off
// ============================================================================
// 3072. 将元素分配到两个数组中 II - 方法一：离散化 + 树状数组
//
// 【题目描述】
// 给你一个下标从 1 开始、长度为 n 的整数数组 nums 。
//
// 现定义函数 greaterCount ，使得 greaterCount(arr, val) 返回数组 arr 中 严格大于 val 的元素数量。
//
// 你需要使用 n 次操作，将 nums 的所有元素分配到两个数组 arr1 和 arr2 中。在第一次操作中，将 nums[1] 追加到 arr1 。在第二次操作中，将 nums[2] 追加到 arr2 。之后，在第 i 次操作中：
//
// - 如果 greaterCount(arr1, nums[i]) > greaterCount(arr2, nums[i]) ，将 nums[i] 追加到 arr1 。
//
// - 如果 greaterCount(arr1, nums[i]) < greaterCount(arr2, nums[i]) ，将 nums[i] 追加到 arr2 。
//
// - 如果 greaterCount(arr1, nums[i]) == greaterCount(arr2, nums[i]) ，将 nums[i] 追加到元素数量较少的数组中。
//
// - 如果仍然相等，那么将 nums[i] 追加到 arr1 。
//
// 连接数组 arr1 和 arr2 形成数组 result 。例如，如果 arr1 == [1,2,3] 且 arr2 == [4,5,6] ，那么 result = [1,2,3,4,5,6] 。
//
// 返回整数数组 result 。
//
// 示例 1：
//
// 输入：nums = [2,1,3,3]
// 输出：[2,3,1,3]
// 解释：在前两次操作后，arr1 = [2] ，arr2 = [1] 。
// 在第 3 次操作中，两个数组中大于 3 的元素数量都是零，并且长度相等，因此，将 nums[3] 追加到 arr1 。
// 在第 4 次操作中，两个数组中大于 3 的元素数量都是零，但 arr2 的长度较小，因此，将 nums[4] 追加到 arr2 。
// 在 4 次操作后，arr1 = [2,3] ，arr2 = [1,3] 。
// 因此，连接形成的数组 result 是 [2,3,1,3] 。
//
// 示例 2：
//
// 输入：nums = [5,14,3,1,2]
// 输出：[5,3,1,2,14]
// 解释：在前两次操作后，arr1 = [5] ，arr2 = [14] 。
// 在第 3 次操作中，两个数组中大于 3 的元素数量都是一，并且长度相等，因此，将 nums[3] 追加到 arr1 。
// 在第 4 次操作中，arr1 中大于 1 的元素数量大于 arr2 中的数量（2 > 1），因此，将 nums[4] 追加到 arr1 。
// 在第 5 次操作中，arr1 中大于 2 的元素数量大于 arr2 中的数量（2 > 1），因此，将 nums[5] 追加到 arr1 。
// 在 5 次操作后，arr1 = [5,3,1,2] ，arr2 = [14] 。
// 因此，连接形成的数组 result 是 [5,3,1,2,14] 。
//
// 示例 3：
//
// 输入：nums = [3,3,3,3]
// 输出：[3,3,3,3]
// 解释：在 4 次操作后，arr1 = [3,3] ，arr2 = [3,3] 。
// 因此，连接形成的数组 result 是 [3,3,3,3] 。
//
// 提示：
//
// - 3 <= n <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// 【算法思路】
// 1. 需要动态查询 arr1 和 arr2 中严格大于 x 的元素个数，等价于「数组当前长度 - 小于等于 x 的元素个数」。
// 2. 由于 nums[i] 数值范围大，先排序离散化，将每个元素映射到 1..n 的下标；再用两棵树状数组 tree1、tree2 分别维护 arr1、arr2 中各离散值的频次前缀和。
// 3. 遍历 nums[2..n-1]，二分求离散下标，查出两数组严格大于当前值的个数 a 和 b，按规则（比 a/b，平局比长度，再平局放 arr1）追加并更新对应树状数组，最后拼接返回。
//
// 【图示推演】
// 以 nums = [2, 1, 3, 3] 为例，排序后 st = [1, 2, 3, 3]：
// 初始：arr1 = [2] (tree1 含 2), arr2 = [1] (tree2 含 1)
// x = 3：a = 1 - query1(3) = 0, b = 1 - query2(3) = 0，长度相等 -> 入 arr1 = [2, 3]
// x = 3：a = 2 - query1(3) = 0, b = 1 - query2(3) = 0，len(arr1) > len(arr2) -> 入 arr2 = [1, 3]
// 拼接 arr1 + arr2 = [2, 3, 1, 3]。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度，排序、二分及树状数组单次操作均为 O(log n)。
// 空间复杂度：O(n)，用于存储离散化数组、两棵树状数组及结果数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
private:
    int n;
    vector<int> c;

public:
    BinaryIndexedTree(int n)
        : n(n)
        , c(n + 1) {}

    void update(int x, int delta) {
        // 单点更新：沿 lowbit 向上累加增量
        for (; x <= n; x += x & -x) {
            c[x] += delta;
        }
    }

    int query(int x) {
        int s = 0;
        // 前缀查询：沿 lowbit 向下累加区间和
        for (; x > 0; x -= x & -x) {
            s += c[x];
        }
        return s;
    }
};

class Solution {
public:
    vector<int> resultArray(vector<int>& nums) {
        vector<int> st = nums;
        sort(st.begin(), st.end());
        int n = st.size();
        BinaryIndexedTree tree1(n + 1);
        BinaryIndexedTree tree2(n + 1);
        tree1.update(distance(st.begin(), lower_bound(st.begin(), st.end(), nums[0])) + 1, 1);
        tree2.update(distance(st.begin(), lower_bound(st.begin(), st.end(), nums[1])) + 1, 1);
        vector<int> arr1 = {nums[0]};
        vector<int> arr2 = {nums[1]};
        for (int k = 2; k < n; ++k) {
            // 二分查找当前值在有序数组中的 1-based 离散下标
            int x = distance(st.begin(), lower_bound(st.begin(), st.end(), nums[k])) + 1;
            // 严格大于 nums[k] 的个数 = 当前长度 - 小于等于它的个数
            int a = arr1.size() - tree1.query(x);
            int b = arr2.size() - tree2.query(x);
            if (a > b) {
                arr1.push_back(nums[k]);
                tree1.update(x, 1);
            } else if (a < b) {
                arr2.push_back(nums[k]);
                tree2.update(x, 1);
            } else if (arr1.size() <= arr2.size()) {
                arr1.push_back(nums[k]);
                tree1.update(x, 1);
            } else {
                arr2.push_back(nums[k]);
                tree2.update(x, 1);
            }
        }
        arr1.insert(arr1.end(), arr2.begin(), arr2.end());
        return arr1;
    }
};