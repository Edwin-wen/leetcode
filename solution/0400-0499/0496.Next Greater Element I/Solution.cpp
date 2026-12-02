// clang-format off
// ============================================================================
// 496. 下一个更大元素 I - 方法一：单调栈 + 哈希表
//
// 【算法思路】
// nums1 是 nums2 的子集且元素互不相同，先从右向左遍历 nums2，维护一个从栈顶到栈底严格递增的单调栈 stk。
// 对于当前元素 x，弹出栈中所有小于 x 的元素后，若栈非空则栈顶即为 x 右侧首个更大元素，存入哈希表 d；随后将 x 压栈，最后遍历 nums1 查表作答。
//
// 【图示推演】
// 以 nums2 = [1, 3, 4, 2] 从右向左扫描：
// x=2：栈空 -> d[2]=-1，入栈 [2]
// x=4：弹出 2，栈空 -> d[4]=-1，入栈 [4]
// x=3：栈顶 4 > 3 -> d[3]=4，入栈 [4, 3]
// x=1：栈顶 3 > 1 -> d[1]=3，入栈 [4, 3, 1] -> 按 nums1=[4,1,2] 查表得 [-1,3,-1]
//
// 【复杂度分析】
// 时间复杂度 O(m + n)，空间复杂度 O(n)，其中 m 和 n 分别为 nums1 和 nums2 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> nextGreaterElement(vector<int>& nums1, vector<int>& nums2) {
        stack<int> stk;
        unordered_map<int, int> d;
        // 反转 nums2 以实现从右向左遍历（也可直接逆序下标遍历）
        ranges::reverse(nums2);
        for (int x : nums2) {
            // 弹出栈顶所有小于 x 的元素，保持栈内从顶到底单调递增
            while (!stk.empty() && stk.top() < x) {
                stk.pop();
            }
            // 栈非空时栈顶元素即 x 右侧最近的更大元素
            if (!stk.empty()) {
                d[x] = stk.top();
            }
            stk.push(x);
        }
        vector<int> ans;
        for (int x : nums1) {
            // 根据预处理哈希表 d 映射 nums1 中每个元素的答案
            ans.push_back(d.contains(x) ? d[x] : -1);
        }
        return ans;
    }
};
