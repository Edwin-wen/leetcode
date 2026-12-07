// clang-format off
// ============================================================================
// 1570. 两个稀疏向量的点积 - 方法一：哈希表
// 【题目描述】
// 给定两个稀疏向量，计算它们的点积（数量积）。
//
// 实现类 SparseVector：
//
// - SparseVector(nums) 以向量 nums 初始化对象。
//
// - dotProduct(vec) 计算此向量与 vec 的点积。
//
// 稀疏向量 是指绝大多数分量为 0 的向量。你需要 高效 地存储这个向量，并计算两个稀疏向量的点积。
//
// 进阶：当其中只有一个向量是稀疏向量时，你该如何解决此问题？
//
// 示例 1：
//
// 输入：nums1 = [1,0,0,2,3], nums2 = [0,3,0,4,0]
// 输出：8
// 解释：v1 = SparseVector(nums1) , v2 = SparseVector(nums2)
// v1.dotProduct(v2) = 1*0 + 0*3 + 0*0 + 2*4 + 3*0 = 8
//
// 示例 2：
//
// 输入：nums1 = [0,1,0,0,0], nums2 = [0,0,0,0,2]
// 输出：0
// 解释：v1 = SparseVector(nums1) , v2 = SparseVector(nums2)
// v1.dotProduct(v2) = 0*0 + 1*0 + 0*0 + 0*0 + 0*2 = 0
//
// 示例 3：
//
// 输入：nums1 = [0,1,0,0,2,0,0], nums2 = [1,0,0,0,3,0,4]
// 输出：6
//
// 提示：
//
// - n == nums1.length == nums2.length
//
// - 1
//
// - 0
//
// 【算法思路】
// 1. 稀疏向量中绝大多数元素为 0，构造时仅将非零元素以「下标 -> 值」存入哈希表 d。
// 2. 计算点积时，比较两个哈希表的大小，总是遍历非零项更少的表 a，查询表 b 中是否存在相同下标。
// 3. 若存在则将两值乘积累加到结果中，跳过所有至少一侧为 0 的位置。
// 【图示推演】
// 以 nums1 = [1, 0, 0, 2, 3], nums2 = [0, 3, 0, 4, 0] 为例：
//   v1.d = {0:1, 3:2, 4:3} (len=3), v2.d = {1:3, 3:4} (len=2)
//   遍历较短的 v2.d：下标 1 不在 v1.d；下标 3 命中 -> ans += 4 * 2 = 8
//   返回点积 8
// 【复杂度分析】
// 时间复杂度：构造 O(n)，点积 O(min(L1, L2))；空间复杂度：O(L)，其中 L 为非零元素个数。
// ============================================================================
// clang-format on

class SparseVector {
    public Map<Integer, Integer> d = new HashMap<>(128);

    SparseVector(int[] nums) {
        for (int i = 0; i < nums.length; ++i) {
            // 仅记录非零分量的下标与数值
            if (nums[i] != 0) {
                d.put(i, nums[i]);
            }
        }
    }

    // Return the dotProduct of two sparse vectors
    public int dotProduct(SparseVector vec) {
        var a = d;
        var b = vec.d;
        // 优先遍历非零项更少的哈希表
        if (b.size() < a.size()) {
            var t = a;
            a = b;
            b = t;
        }
        int ans = 0;
        for (var e : a.entrySet()) {
            int i = e.getKey(), v = e.getValue();
            // 查找另一向量对应下标的值并累加乘积
            ans += v * b.getOrDefault(i, 0);
        }
        return ans;
    }
}

// Your SparseVector object will be instantiated and called as such:
// SparseVector v1 = new SparseVector(nums1);
// SparseVector v2 = new SparseVector(nums2);
// int ans = v1.dotProduct(v2);