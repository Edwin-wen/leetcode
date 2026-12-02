// clang-format off
// ============================================================================
// 456. 132 模式 - 方法二：离散化 + 树状数组
//
// 【算法思路】
// 预处理前缀最小值数组 left，其中 left[j] 表示 nums[0..j-1] 中的最小值，即以 nums[j] 作为「3」时最优的左侧「1」。
// 对 nums 所有数值排序去重进行离散化映射，使用树状数组动态维护在位置 j 右侧出现过的元素频次。
// 从右向左枚举中间位置 j：将 nums[j] 与 left[j] 分别离散化为 x 与 y；若 x > y 且树状数组中区间 (y, x - 1] 的元素个数大于 0（即 query(x - 1) > query(y)），说明右侧存在满足 left[j] < nums[k] < nums[j] 的元素，返回 true；否则将 x 加入树状数组。
//
// 【图示推演】
// 以 nums = [3, 1, 4, 2] 为例，离散化映射 {1->1, 2->2, 3->3, 4->4}：
// left = [inf, 3, 1, 1, 1]（left[j] 为下标 j 左侧最小值）
// j=3(val=2): left[3]=1, x=2, y=1 -> query(1)-query(1)=0 -> 更新 tree(2, +1)
// j=2(val=4): left[2]=1, x=4, y=1 -> query(3)-query(1)=1 > 0 -> 命中 2！返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序离散化与 n 次树状数组单点更新、前缀查询均耗时 O(log n)。
// 空间复杂度：O(n)，用于存储离散化数组、前缀最小值及树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
public:
    BinaryIndexedTree(int n) {
        this->n = n;
        this->c = vector<int>(n + 1, 0);
    }

    void update(int x, int val) {
        while (x <= n) {
            c[x] += val;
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

private:
    int n;
    vector<int> c;
};

class Solution {
public:
    bool find132pattern(vector<int>& nums) {
        vector<int> s = nums;
        // 排序并去重，完成数值到 [1, m] 离散下标的映射准备
        sort(s.begin(), s.end());
        s.erase(unique(s.begin(), s.end()), s.end());
        BinaryIndexedTree tree(s.size());
        int n = nums.size();
        int left[n + 1];
        memset(left, 63, sizeof(left));
        // 预处理前缀最小值数组 left，left[i] 为下标 i 左侧的最小元素
        for (int i = 0; i < n; ++i) {
            left[i + 1] = min(left[i], nums[i]);
        }
        for (int i = nums.size() - 1; ~i; --i) {
            int x = lower_bound(s.begin(), s.end(), nums[i]) - s.begin() + 1;
            int y = lower_bound(s.begin(), s.end(), left[i]) - s.begin() + 1;
            // 查询右侧已出现元素中严格落在 (left[i], nums[i]) 区间内的个数是否大于 0
            if (x > y && tree.query(x - 1) > tree.query(y)) {
                return true;
            }
            tree.update(x, 1);
        }
        return false;
    }
};